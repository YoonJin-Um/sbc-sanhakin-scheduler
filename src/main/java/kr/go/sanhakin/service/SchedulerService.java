package kr.go.sanhakin.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import kr.go.sanhakin.domain.CompanyStatus;
import kr.go.sanhakin.repository.CompanyStatusRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SchedulerService {

    private final ApiClient apiClient;
    private final CompanyStatusRepository repository;
    private final ObjectMapper objectMapper;
    private final String sbc01Url;

    public SchedulerService(ApiClient apiClient,
                            CompanyStatusRepository repository,
                            ObjectMapper objectMapper,
                            @Value("${sanhakin.api.sbc01}") String sbc01Url) {

        this.apiClient = apiClient;
        this.repository = repository;
        this.objectMapper = objectMapper;
        this.sbc01Url = sbc01Url;
    }

    @Scheduled(cron = "${sanhakin.scheduler.cron:0 0 * * * *}")
    public void runJob() {
        try {
            String json = apiClient.fetchSbc01(sbc01Url);
            saveParsedData(json);
        } catch (Exception e) {
            System.err.println("SBC01 처리 실패 : " + e.getMessage());
        }
    }

    private void saveParsedData(String json) throws Exception {

        JsonNode root = objectMapper.readTree(json);
        JsonNode records = root.get("RECORD");

        if (records == null || !records.isArray()) {
            System.out.println("RECORD 배열 없음 → JSON RAW 저장만 처리");
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        for (JsonNode n : records) {
            CompanyStatus c = new CompanyStatus();

            c.setEntNm(txt(n, "ENT_NM"));
            c.setBizrNo(txt(n, "BIZR_NO"));

            c.setSpclhsRcrutAcmlNope(intVal(n, "SPCLHS_RCRUT_ACML_NOPE"));
            c.setPlanIntrNocs(intVal(n, "PLAN_INTR_NOCS"));
            c.setTechRcrutAcmlNope(intVal(n, "TECH_RCRUT_ACML_NOPE"));
            c.setTechRcrutNope(intVal(n, "TECH_RCRUT_NOPE"));
            c.setCndeptTrn04Nope(intVal(n, "CNDEPT_TRN04_NOPE"));
            c.setCndeptTrn04AcmlNope(intVal(n, "CNDEPT_TRN04_ACML_NOPE"));
            c.setCndeptTrn01Nope(intVal(n, "CNDEPT_TRN01_NOPE"));
            c.setBsciExpryNocs(intVal(n, "BSCI_EXPRY_NOCS"));
            c.setBsciVldNocs(intVal(n, "BSCI_VLD_NOCS"));
            c.setBsciIntrNocs(intVal(n, "BSCI_INTR_NOCS"));
            c.setCndeptTrn03Nope(intVal(n, "CNDEPT_TRN03_NOPE"));
            c.setPlanVldNocs(intVal(n, "PLAN_VLD_NOCS"));
            c.setCndeptTrn01AcmlNope(intVal(n, "CNDEPT_TRN01_ACML_NOPE"));
            c.setCndeptTrn03AcmlNope(intVal(n, "CNDEPT_TRN03_ACML_NOPE"));
            c.setSpclhsRcrutNope(intVal(n, "SPCLHS_RCRUT_NOPE"));
            c.setPlanExpryNocs(intVal(n, "PLAN_EXPRY_NOCS"));
            c.setCndeptTrn02Nope(intVal(n, "CNDEPT_TRN02_NOPE"));
            c.setCndeptTrn02AcmlNope(intVal(n, "CNDEPT_TRN02_ACML_NOPE"));

            c.setRawJson(n.toString());
            c.setReceivedAt(now);

            repository.save(c);
        }
    }

    private String txt(JsonNode node, String field) {
        return node.path(field).isMissingNode() ? null : node.path(field).asText(null);
    }

    private Integer intVal(JsonNode node, String field) {
        return node.path(field).isNull() ? null : node.path(field).asInt();
    }
}
