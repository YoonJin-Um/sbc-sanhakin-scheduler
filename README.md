# sbc-sanhakin-scheduler

## 개요
- 산학인 시스템 `https://www.smes.go.kr/sanhakin/api/sbc01` REST API를 주기적으로 호출하여
  JSON 응답을 파싱하고, Oracle DB 테이블에 **세부 컬럼 + RAW JSON** 형태로 저장하는
  Spring Boot 3 예제 프로젝트입니다.

## 주요 기능
- 스케줄러(@Scheduled)로 주기적으로 SBC01 API 호출
- Oracle DB 연동
- Jackson(ObjectMapper)로 JSON 파싱
- 주요 필드를 컬럼에 매핑하여 저장 (`COMPANY_STATUS`)
- 각 기업별 RAW JSON도 함께 저장

## 프로젝트 구조
- `SanhakinSchedulerApplication` : Spring Boot main
- `SchedulerService` : 스케줄러 + JSON 파싱 + 저장
- `ApiClient` : RestTemplate을 이용한 API 호출
- `CompanyStatus` : JPA Entity (Oracle 테이블 매핑)
- `CompanyStatusRepository` : JPA Repository
- `schema/create_table_oracle.sql` : Oracle 테이블 생성 예시

## 빌드 및 실행
```bash
mvn clean package
java -jar target/sbc-sanhakin-scheduler-0.0.1-SNAPSHOT.jar
```

## 사전 준비
1. Oracle DB에 `schema/create_table_oracle.sql` 실행
2. `src/main/resources/application.properties`에서
   - `spring.datasource.url`
   - `spring.datasource.username`
   - `spring.datasource.password`
   - 필요시 `sanhakin.api.sbc01` 및 `sanhakin.scheduler.cron`
   값을 환경에 맞게 수정
