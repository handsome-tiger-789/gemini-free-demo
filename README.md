# Gemini 데모 프로젝트

이 프로젝트는 RESTful API, H2 인메모리 데이터베이스, JPA 및 커스텀 오류 처리를 사용하여 기본적인 회원 관리 시스템을 구현한 Spring Boot 애플리케이션입니다. <br><br>
*무료 버전을 사용하여 패키지 구조와 내용이 허술함*


## 사용된 기술

*   **Spring Boot**: 3.2.3 버전
*   **Java**: 17 버전
*   **Gradle**: 빌드 자동화 도구
*   **Spring Data JPA**: 데이터 영속성 처리
*   **H2 Database**: 개발 및 테스트용 인메모리 데이터베이스
*   **Lombok**: 상용구(boilerplate) 코드 감소
*   **JPA Specifications**: 동적 쿼리 구성
*   **RESTful APIs**: 시스템과의 상호작용

## 프로젝트 구조

핵심 비즈니스 로직과 API 엔드포인트는 `org.example.geminidemo` 패키지 아래의 다음 패키지들로 구성됩니다:

*   `controller`: 들어오는 HTTP 요청을 처리하는 REST 컨트롤러를 포함합니다 (예: `MemberController`).
    *   `GlobalExceptionHandler`: 애플리케이션의 중앙 집중식 오류 처리를 제공합니다.
*   `service`: 비즈니스 로직을 포함하고 데이터 작업을 조율합니다 (예: `MemberService`).
*   `repository`: 데이터 액세스를 위한 Spring Data JPA 리포지토리를 포함합니다 (예: `MemberRepository`).
    *   `spec`: 고급 쿼리를 위한 JPA Specification 클래스를 포함합니다 (예: `MemberSpecification`).
*   `domain`: 애플리케이션의 도메인 모델을 나타내는 JPA 엔티티를 포함합니다 (예: `Member`).
*   `dto`: API 요청/응답에 사용되는 데이터 전송 객체(Data Transfer Objects)를 포함합니다 (예: `MemberResponseDto`).
*   `exception`: 커스텀 예외 클래스 및 오류 응답 구조를 포함합니다 (예: `ErrorResponse`).

## 기능

*   **회원 관리**:
    *   모든 회원 목록 조회.
    *   표준 JPA `findById`를 사용하여 ID로 회원 조회.
    *   JPA Specifications를 사용하여 ID로 회원 조회.
*   **전역 오류 처리**: `EntityNotFoundException`과 같은 예외에 대해 구조화된 오류 응답을 제공합니다.
*   **H2 콘솔**: 개발 중 데이터베이스를 쉽게 검사할 수 있도록 활성화되어 있습니다.

## 실행 방법

1.  **리포지토리 클론** (아직 하지 않았다면).
2.  터미널에서 **프로젝트 루트 디렉토리로 이동**합니다.
3.  **Spring Boot 애플리케이션 실행**:
    ```bash
    ./gradlew bootRun
    ```
    (Windows에서는 `gradlew.bat bootRun`을 사용하세요)

    애플리케이션은 일반적으로 `http://localhost:8080`에서 시작됩니다.

## H2 콘솔 접속

개발 목적으로 H2 인메모리 데이터베이스 콘솔이 활성화되어 있습니다.

1.  **애플리케이션이 실행 중인지 확인**합니다 (위 설명 참조).
2.  웹 브라우저를 열고 다음 주소로 이동합니다:
    ```
    http://localhost:8080/h2-console
    ```
3.  **다음 자격 증명 입력** (`src/main/resources/application.yml`에 명시된 내용):
    *   **JDBC URL**: `jdbc:h2:mem:testdb`
    *   **사용자 이름**: `sa`
    *   **비밀번호**: (비워두세요)
4.  "Connect" 버튼을 클릭합니다.

## API 엔드포인트

애플리케이션이 실행되면 다음 예시 엔드포인트에 접속할 수 있습니다:

*   **GET /members**: 모든 회원 목록을 조회합니다.
*   **GET /members/{id}**: 표준 JPA를 사용하여 ID로 특정 회원을 조회합니다.
*   **GET /members/{id}/spec**: JPA Specifications를 사용하여 ID로 특정 회원을 조회합니다.

`curl`을 사용한 예시:
```bash
# 모든 회원 조회
curl http://localhost:8080/members

# ID로 회원 조회 (예: ID 1)
curl http://localhost:8080/members/1

# Specification을 사용하여 ID로 회원 조회 (예: ID 1)
curl http://localhost:8080/members/1/spec
```