Hệ thống microservice quản lý nhật ký cá nhân gồm:
- Eureka Server
- Config Server
- API Gateway
- MariaDB (User & Journal DB)
- Docker & Docker Compose
- User Service
- Journal Service

## Cấu trúc project
- eureka-server: Dịch vụ đăng ký và phát hiện dịch vụ (Service Discovery)
- config-server: Dịch vụ cấu hình tập trung
- api-gateway: Cổng API để định tuyến và bảo mật các dịch vụ
- user-service: Dịch vụ quản lý người dùng
- journal-service: Dịch vụ quản lý nhật ký cá nhân
- docker-compose-dev.yml: Tập tin Docker Compose cho môi trường phát triển
- docker-compose-prod.yml: Tập tin Docker Compose cho môi trường sản xuất

## Môi trường development được chia làm 2 phần

### 🔹 Thành phần chạy bằng Docker 
- Eureka Server
- Config Server
- MariaDB (User + Journal)
#### chạy bằng Docker Compose: 
``` docker compose -f docker-compose-dev.yml up -d ```


### 🔹 Thành phần chạy Local (chạy bằng IDE từng project)
- User Service
- Journal Service
- API Gateway

## Môi trường production được chạy hoàn toàn bằng Docker Compose
#### chạy bằng Docker Compose: 
``` docker compose -f docker-compose-prod.yml up -d ```

## Test API
### Kiem tra Eureka Server
``` http://localhost:8761/ ```
### Kiem tra Config Server
``` http://localhost:8888/user-service/dev ```
``` http://localhost:8888/journal-service/dev ```
``` http://localhost:8888/api-gateway/dev ```
### Kiem tra API Gateway (Swagger UI)
``` http://localhost:8080/swagger-ui/index.html ```



