# 🏥 HOSPIN - 병원 웹 서비스 플랫폼

AI 기반 진료과 추천 및 병원 예약 관리 웹 서비스

사용자의 증상을 기반으로 적절한 진료과를 추천하고  
병원 예약 및 진료 기록을 관리할 수 있도록 구현한  
의료 서비스 플랫폼 프로젝트입니다.

Spring Boot 기반 REST API 서버를 구축하고  
JWT 인증 시스템과 예약 및 진료 기록 관리 기능을 구현했습니다.

---

## 📌 Project Background

병원 이용 시 많은 사용자가  
"어떤 진료과를 방문해야 하는지" 혼란을 겪는 경우가 많습니다.

이 문제를 해결하기 위해  
사용자의 증상 정보를 기반으로 적절한 진료과를 추천하고  
예약 및 진료 기록 관리를 제공하는 의료 서비스 플랫폼을  
웹 서비스 형태로 구현했습니다.

---

## 🚀 Main Features

### 👤 사용자 인증
- 회원가입 / 로그인 기능
- JWT 기반 인증 및 인가 처리
- Spring Security 기반 인증 필터 적용

### 🩺 진료과 추천
- 사용자 증상 기반 진료과 추천 기능 제공

### 📅 예약 시스템
- 진료과 및 의사 선택
- 병원 예약 생성
- 예약 조회 기능

### 📋 진료 기록 관리
- 환자 진료 기록 조회
- 진료 기록 상세 조회

### 🔎 공통 API
- 진료과 목록 조회
- 진료과별 의사 조회

---

## 🛠 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Security
- JPA (Hibernate)

### Database
- MySQL (AWS RDS)

### Infrastructure
- AWS EC2
- AWS RDS

### API Documentation
- Swagger

### Authentication
- JWT (JSON Web Token)

---

## 🏗 System Architecture

HOSPIN 시스템은 웹 클라이언트와 Spring Boot 기반 백엔드 서버로 구성된  
RESTful 아키텍처 구조로 설계되었습니다.

사용자의 요청은 REST API를 통해 서버로 전달되며  
Spring Boot 애플리케이션이 비즈니스 로직을 처리한 뒤  
MySQL 데이터베이스와 연동하여 데이터를 관리합니다.

또한 인증 및 권한 관리를 위해  
JWT 기반 인증 시스템을 적용했습니다.

### Architecture Overview

```
Client (Web Browser)
        │
        ▼
Frontend (HTML / CSS / JavaScript)
        │
        ▼
Spring Boot REST API Server
        │
        ├── Spring Security
        ├── JWT Authentication
        ├── Business Logic (Service Layer)
        │
        ▼
MySQL Database (AWS RDS)
```

---

## 🧩 Backend Architecture

백엔드는 **Layered Architecture 구조**로 설계되었습니다.

각 계층은 다음과 같은 역할을 수행합니다.

| Layer | Description |
|------|-------------|
| Controller | HTTP 요청 처리 및 API 엔드포인트 제공 |
| Service | 비즈니스 로직 처리 |
| Repository | 데이터베이스 접근 (JPA) |
| Entity | 데이터베이스 테이블과 매핑되는 객체 |
| DTO | API 요청 및 응답 데이터 전달 객체 |
| Security | JWT 기반 인증 및 권한 관리 |

### Backend Layer Structure

```
Controller
   │
   ▼
Service
   │
   ▼
Repository
   │
   ▼
Database
```

---

## 📂 Project Structure

HOSPIN 백엔드는 **Layered Architecture 구조**를 기반으로 설계되었습니다.

```
backend
 └── src
     └── main
         └── java
             └── com.example.hospin

                 ├── config
                 │     ├── BootstrapSuperAdmin
                 │     ├── SecurityConfig
                 │     ├── SwaggerConfig
                 │     └── WebConfig
                 │
                 ├── controller
                 │     ├── AdminController
                 │     ├── AdminUserController
                 │     ├── AiRecommendController
                 │     ├── AuthController
                 │     ├── DepartmentController
                 │     ├── DoctorController
                 │     ├── MedicalRecordController
                 │     └── ReservationController
                 │
                 ├── domain.entity
                 │     ├── Department
                 │     ├── Doctor
                 │     ├── Gender
                 │     ├── MedicalRecord
                 │     ├── Reservation
                 │     ├── SymptomDepartmentMapping
                 │     ├── User
                 │     └── UserRole
                 │
                 ├── dto
                 │     ├── AiRecommendRequest
                 │     ├── AiRecommendResponse
                 │     ├── DepartmentResponseDto
                 │     ├── DoctorResponseDto
                 │     ├── LoginRequest
                 │     ├── LoginResponse
                 │     ├── MedicalRecordDetailDto
                 │     ├── MedicalRecordRequestDto
                 │     ├── MedicalRecordResponseDto
                 │     ├── MedicalRecordSummaryDto
                 │     ├── ReservationRequestDto
                 │     ├── ReservationResponseDto
                 │     ├── SignupRequest
                 │     └── UserResponseDto
                 │
                 ├── repository
                 │     ├── DepartmentRepository
                 │     ├── DoctorRepository
                 │     ├── MedicalRecordRepository
                 │     ├── ReservationRepository
                 │     ├── SymptomDepartmentMappingRepository
                 │     └── UserRepository
                 │
                 ├── security
                 │     ├── JwtAuthenticationFilter
                 │     ├── UserDetailsImpl
                 │     └── UserDetailsServiceImpl
                 │
                 ├── service
                 │     ├── AdminService
                 │     ├── AdminUserService
                 │     ├── AiRecommendService
                 │     ├── AuthService
                 │     ├── DepartmentService
                 │     ├── DoctorService
                 │     ├── MedicalRecordService
                 │     ├── ReservationService
                 │     └── UserService
                 │
                 ├── util
                 │     └── JwtUtil
                 │
                 └── HospinApplication
                 
 └── resources
       ├── application.properties
       ├── data.sql
       └── schema.sql
```

---

## 🔐 Authentication Flow

사용자 인증은 **JWT(JSON Web Token)** 기반으로 구현되었습니다.

```
Client Login Request
        │
        ▼
Spring Security Authentication
        │
        ▼
JWT Token Issued
        │
        ▼
Client stores token
        │
        ▼
API Request with JWT
        │
        ▼
JwtAuthenticationFilter Validation
```

---

## 🗄 Database ERD

주요 테이블 구조

- User : 사용자 정보
- Department : 진료과 정보
- Doctor : 의사 정보
- Reservation : 병원 예약 정보
- MedicalRecord : 진료 기록
- SymptomDepartmentMapping : 증상 기반 진료과 추천을 위한 매핑 테이블

  
![HOSPIN ERD](hospin-erd.png)
---

## ☁ Deployment Architecture

```
User
  │
  ▼
AWS EC2 (Spring Boot Server)
  │
  ▼
AWS RDS (MySQL Database)
```

---

## 📡 API Example

### Login

POST /api/auth/login

### Request

```json
{
  "email": "user@test.com",
  "password": "1234"
}
```

### Response

```json
{
  "accessToken": "JWT_TOKEN",
  "tokenType": "Bearer"
}
```

---

## 📑 API Endpoints

HOSPIN 백엔드는 총 **19개의 REST API**로 구성되어 있으며  
예약 / 진료 기록 / AI 추천 / 관리자 관리 기능을 제공합니다.

---

## 📡 API List

### 🔐 Auth API

| Method | Endpoint | Description |
|------|------|-------------|
| POST | /auth/signup | 회원가입 |
| POST | /auth/login | 로그인 |
| POST | /auth/logout | 로그아웃 |

### 🩺 AI Recommendation API

| Method | Endpoint | Description |
|------|------|-------------|
| POST | /ai/recommend | 진료과 추천 |

### 👨‍⚕️ Doctor API

| Method | Endpoint | Description |
|------|------|-------------|
| GET | /doctors | 의사 조회 |
| PUT | /doctors/{doctorId} | 의사 수정 |

### 📅 Reservation API

| Method | Endpoint | Description |
|------|------|-------------|
| POST | /reservations | 예약 생성 |
| GET | /reservations/my | 예약 조회 |
| DELETE | /reservations/{reservationId} | 예약 취소 |

### 📋 Medical Record API

| Method | Endpoint | Description |
|------|------|-------------|
| POST | /medical-records | 진료 기록 등록 |
| GET | /medical-records/{userId} | 진료 기록 조회 |

### 🏥 Department API

| Method | Endpoint | Description |
|------|------|-------------|
| GET | /common/departments | 진료과 목록 |
| GET | /common/departments/{id} | 진료과 상세 |

### 👑 Admin API

| Method | Endpoint | Description |
|------|------|-------------|
| PUT | /admin/approve/{userId} | 관리자 승인 |
| PUT | /admin/reject/{userId} | 관리자 거절 |
| GET | /admin/pending | 승인 대기 조회 |

---

## 🔧 Local Setup

비밀번호와 키는 코드에 넣지 않고 환경변수로 읽습니다.

1. Java 17, Gradle, MySQL 8을 준비하고 데이터베이스를 만듭니다.

   ```sql
   CREATE DATABASE hospin_db CHARACTER SET utf8mb4;
   ```

2. 예시 파일을 복사한 뒤 `backend/.env`에 값을 채웁니다.

   ```bash
   cd backend
   cp .env.example .env
   ```

   | 환경변수 | 설명 |
   |------|-------------|
   | `DB_URL` | MySQL 접속 주소 |
   | `DB_USERNAME`, `DB_PASSWORD` | DB 계정 |
   | `JWT_SECRET` | JWT 서명 키, 64바이트 이상 (`openssl rand -hex 64`) |
   | `SUPER_ADMIN_EMAIL`, `SUPER_ADMIN_PASSWORD` | 처음 실행할 때 만드는 최고 관리자 계정 |
   | `SUPER_ADMIN_USERNAME` | 최고 관리자 이름 (선택, 기본값 `superadmin`) |
   | `API_SERVER_URL` | Swagger에 표시할 서버 주소 (선택, 기본값 `http://localhost:8080`) |

3. `backend` 폴더에서 서버를 실행합니다. 테이블은 처음 실행할 때 만들어집니다.

   ```bash
   ./gradlew bootRun
   ```

   Swagger: http://localhost:8080/swagger-ui/index.html

---

## 🧪 API Documentation (Swagger)

Swagger UI를 통해 API 테스트가 가능합니다.

현재 서버는 비용 절감을 위해 중지된 상태이며  
필요 시 EC2 인스턴스를 재배포하여 확인할 수 있습니다.

```
http://52.79.75.251:8080/swagger-ui/index.html
```
