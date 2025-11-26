package kr.go.sanhakin.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "COMPANY_STATUS")
public class CompanyStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 기업명
    @Column(name = "ENT_NM", length = 200)
    private String entNm;

    // 사업자등록번호
    @Column(name = "BIZR_NO", length = 20)
    private String bizrNo;

    @Column(name = "SPCLHS_RCRUT_ACML_NOPE")
    private Integer spclhsRcrutAcmlNope;

    @Column(name = "PLAN_INTR_NOCS")
    private Integer planIntrNocs;

    @Column(name = "TECH_RCRUT_ACML_NOPE")
    private Integer techRcrutAcmlNope;

    @Column(name = "TECH_RCRUT_NOPE")
    private Integer techRcrutNope;

    @Column(name = "CNDEPT_TRN04_NOPE")
    private Integer cndeptTrn04Nope;

    @Column(name = "CNDEPT_TRN04_ACML_NOPE")
    private Integer cndeptTrn04AcmlNope;

    @Column(name = "CNDEPT_TRN01_NOPE")
    private Integer cndeptTrn01Nope;

    @Column(name = "BSCI_EXPRY_NOCS")
    private Integer bsciExpryNocs;

    @Column(name = "BSCI_VLD_NOCS")
    private Integer bsciVldNocs;

    @Column(name = "BSCI_INTR_NOCS")
    private Integer bsciIntrNocs;

    @Column(name = "CNDEPT_TRN03_NOPE")
    private Integer cndeptTrn03Nope;

    @Column(name = "PLAN_VLD_NOCS")
    private Integer planVldNocs;

    @Column(name = "CNDEPT_TRN01_ACML_NOPE")
    private Integer cndeptTrn01AcmlNope;

    @Column(name = "CNDEPT_TRN03_ACML_NOPE")
    private Integer cndeptTrn03AcmlNope;

    @Column(name = "SPCLHS_RCRUT_NOPE")
    private Integer spclhsRcrutNope;

    @Column(name = "PLAN_EXPRY_NOCS")
    private Integer planExpryNocs;

    @Column(name = "CNDEPT_TRN02_NOPE")
    private Integer cndeptTrn02Nope;

    @Column(name = "CNDEPT_TRN02_ACML_NOPE")
    private Integer cndeptTrn02AcmlNope;

    @Lob
    @Column(name = "RAW_JSON", nullable = false)
    private String rawJson;

    @Column(name = "RECEIVED_AT", nullable = false)
    private LocalDateTime receivedAt;

    // Getter/Setter 생략 가능하나 명시적으로 작성
    public Long getId() { return id; }

    public String getEntNm() { return entNm; }
    public void setEntNm(String entNm) { this.entNm = entNm; }

    public String getBizrNo() { return bizrNo; }
    public void setBizrNo(String bizrNo) { this.bizrNo = bizrNo; }

    public Integer getSpclhsRcrutAcmlNope() { return spclhsRcrutAcmlNope; }
    public void setSpclhsRcrutAcmlNope(Integer v) { this.spclhsRcrutAcmlNope = v; }

    public Integer getPlanIntrNocs() { return planIntrNocs; }
    public void setPlanIntrNocs(Integer v) { this.planIntrNocs = v; }

    public Integer getTechRcrutAcmlNope() { return techRcrutAcmlNope; }
    public void setTechRcrutAcmlNope(Integer v) { this.techRcrutAcmlNope = v; }

    public Integer getTechRcrutNope() { return techRcrutNope; }
    public void setTechRcrutNope(Integer v) { this.techRcrutNope = v; }

    public Integer getCndeptTrn04Nope() { return cndeptTrn04Nope; }
    public void setCndeptTrn04Nope(Integer v) { this.cndeptTrn04Nope = v; }

    public Integer getCndeptTrn04AcmlNope() { return cndeptTrn04AcmlNope; }
    public void setCndeptTrn04AcmlNope(Integer v) { this.cndeptTrn04AcmlNope = v; }

    public Integer getCndeptTrn01Nope() { return cndeptTrn01Nope; }
    public void setCndeptTrn01Nope(Integer v) { this.cndeptTrn01Nope = v; }

    public Integer getBsciExpryNocs() { return bsciExpryNocs; }
    public void setBsciExpryNocs(Integer v) { this.bsciExpryNocs = v; }

    public Integer getBsciVldNocs() { return bsciVldNocs; }
    public void setBsciVldNocs(Integer v) { this.bsciVldNocs = v; }

    public Integer getBsciIntrNocs() { return bsciIntrNocs; }
    public void setBsciIntrNocs(Integer v) { this.bsciIntrNocs = v; }

    public Integer getCndeptTrn03Nope() { return cndeptTrn03Nope; }
    public void setCndeptTrn03Nope(Integer v) { this.cndeptTrn03Nope = v; }

    public Integer getPlanVldNocs() { return planVldNocs; }
    public void setPlanVldNocs(Integer v) { this.planVldNocs = v; }

    public Integer getCndeptTrn01AcmlNope() { return cndeptTrn01AcmlNope; }
    public void setCndeptTrn01AcmlNope(Integer v) { this.cndeptTrn01AcmlNope = v; }

    public Integer getCndeptTrn03AcmlNope() { return cndeptTrn03AcmlNope; }
    public void setCndeptTrn03AcmlNope(Integer v) { this.cndeptTrn03AcmlNope = v; }

    public Integer getSpclhsRcrutNope() { return spclhsRcrutNope; }
    public void setSpclhsRcrutNope(Integer v) { this.spclhsRcrutNope = v; }

    public Integer getPlanExpryNocs() { return planExpryNocs; }
    public void setPlanExpryNocs(Integer v) { this.planExpryNocs = v; }

    public Integer getCndeptTrn02Nope() { return cndeptTrn02Nope; }
    public void setCndeptTrn02Nope(Integer v) { this.cndeptTrn02Nope = v; }

    public Integer getCndeptTrn02AcmlNope() { return cndeptTrn02AcmlNope; }
    public void setCndeptTrn02AcmlNope(Integer v) { this.cndeptTrn02AcmlNope = v; }

    public String getRawJson() { return rawJson; }
    public void setRawJson(String rawJson) { this.rawJson = rawJson; }

    public LocalDateTime getReceivedAt() { return receivedAt; }
    public void setReceivedAt(LocalDateTime receivedAt) { this.receivedAt = receivedAt; }
}
