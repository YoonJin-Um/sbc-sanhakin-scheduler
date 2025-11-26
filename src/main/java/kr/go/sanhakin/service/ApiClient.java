package kr.go.sanhakin.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ApiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * SBC01 API 호출 (쿼리스트링 등은 URL에 포함하여 설정)
     */
    public String fetchSbc01(String url) {
        ResponseEntity<String> resp = restTemplate.getForEntity(url, String.class);
        if (!resp.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Non-success response from SBC01: " + resp.getStatusCode());
        }
        return resp.getBody();
    }
}
