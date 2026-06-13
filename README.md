# BookStore API - Unit Test Project

## Mô tả
Dự án BookStore API với đầy đủ Unit Test cho 3 tầng: Repository, Service, Controller.  
Sử dụng JaCoCo để đo code coverage với threshold tối thiểu 80%.

## Yêu cầu
- JDK 17+
- Gradle

## Cách chạy test

```bash
./gradlew test
```

## Xem JaCoCo Coverage Report

Chạy lệnh sau để sinh báo cáo:

```bash
./gradlew test jacocoTestReport
```

Mở file HTML report tại: `build/reports/jacoco/test/html/index.html`

## Kiểm tra Coverage Threshold

```bash
./gradlew test jacocoTestCoverageVerification
```

Build sẽ fail nếu coverage dưới 80% (đã exclude model, dto, exception).

## Cấu trúc dự án

```
src/main/java/com/re/
├── model/
│   └── Book.java                 # Entity class
├── repository/
│   └── BookRepository.java       # JPA Repository
├── service/
│   └── BookService.java          # Business logic
├── controller/
│   └── BookController.java       # REST Controller
└── exception/
    └── ResourceNotFoundException.java

src/test/java/com/re/
├── repository/
│   └── BookRepositoryTest.java   # @DataJpaTest
├── service/
│   └── BookServiceTest.java      # @Mock + @InjectMocks
└── controller/
    └── BookControllerTest.java   # @WebMvcTest + MockMvc
```
