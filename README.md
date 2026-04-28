Project Structure

karthika/
├── pom.xml
└── src/main/
    ├── java/com/karthika/internship/
    │   ├── InternshipManagementApplication.java
    │   ├── config/   SecurityConfig.java, DataInitializer.java
    │   ├── model/    Student, Mentor, Company, Internship,
    │   │             AttendanceTracker, Certificate,
    │   │             PerformanceEvaluation, ProgressReport, AppUser
    │   ├── repository/  (9 JPA repos)
    │   ├── service/  InternshipService, CustomUserDetailsService
    │   ├── controller/ AdminController, UserController, AuthController
    │   └── exception/  GlobalExceptionHandler, ResourceNotFoundException
    └── resources/
        ├── application.properties  (SQLite config)
        ├── static/css/style.css
        └── templates/
            ├── auth/login.html
            ├── admin/  (dashboard, students, mentors, companies,
            │            internships, attendance, certificates,
            │            evaluations, reports + forms)
            ├── user/   (dashboard, internships, attendance,
            │            certificates, evaluations, reports)
            └── error/error.html
