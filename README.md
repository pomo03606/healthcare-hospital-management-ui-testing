# Healthcare Hospital Management UI Testing

A comprehensive UI automation testing framework for healthcare hospital management systems using Selenium WebDriver with Java and TestNG.

## 🏥 Overview

This project provides automated testing for hospital management system user interfaces, covering patient management, staff workflows, appointment scheduling, and administrative functions with healthcare compliance validation.

## 🎯 Features

- **Patient Management**: Registration, admission, discharge workflows
- **Staff Operations**: Doctor schedules, nurse assignments, administrative tasks
- **Appointment System**: Scheduling, rescheduling, cancellation testing
- **Medical Records**: EMR integration, patient history, documentation
- **Billing Integration**: Insurance verification, billing workflows
- **Compliance Testing**: HIPAA compliance, audit trail validation
- **Cross-browser Support**: Chrome, Firefox, Edge, Safari testing
- **Responsive Design**: Desktop, tablet, mobile viewport testing

## 🛠️ Technology Stack

- **Language**: Java 11+
- **Testing Framework**: TestNG
- **UI Automation**: Selenium WebDriver 4.x
- **Browser Management**: WebDriverManager
- **Reporting**: Allure Reports, ExtentReports
- **Build Tool**: Maven
- **CI/CD**: GitHub Actions

## 📁 Project Structure

```
healthcare-hospital-management-ui-automation/
├── src/test/java/
│   ├── pages/              # Page Object Model classes
│   ├── tests/              # Test classes
│   ├── utils/              # Utility classes
│   └── base/               # Base test classes
├── src/test/resources/
│   ├── testdata/          # Test data files
│   └── config/            # Configuration files
├── config/                # External configuration
├── reports/               # Test reports
└── drivers/               # Browser drivers (auto-managed)
```

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox browser
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/pomo03606/healthcare-hospital-management-ui-testing.git
   cd healthcare-hospital-management-ui-testing
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Configure test environment**
   ```bash
   cp config/ui-test.properties.example config/ui-test.properties
   # Edit configuration file with your test environment details
   ```

### Running Tests

#### All Tests
```bash
mvn clean test
```

#### Specific Test Suite
```bash
mvn clean test -Dsuite=patient-management
mvn clean test -Dsuite=staff-operations
mvn clean test -Dsuite=appointments
```

#### Browser-specific Testing
```bash
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
```

#### Headless Mode
```bash
mvn clean test -Dheadless=true
```

## 🧪 Test Scenarios

### Patient Management
- ✅ Patient registration with insurance verification
- ✅ Patient search and record retrieval
- ✅ Medical history documentation
- ✅ Admission and discharge workflows
- ✅ Emergency patient registration

### Staff Operations
- ✅ Doctor schedule management
- ✅ Nurse shift assignments
- ✅ Administrative user workflows
- ✅ Department-specific access controls
- ✅ Staff communication systems

### Appointment System
- ✅ New appointment scheduling
- ✅ Appointment modifications and cancellations
- ✅ Recurring appointment setup
- ✅ Waitlist management
- ✅ Appointment reminders

### Medical Records
- ✅ Electronic Medical Record (EMR) integration
- ✅ Patient chart updates
- ✅ Prescription management
- ✅ Lab results integration
- ✅ Imaging study management

## 📊 Reporting

### Allure Reports
```bash
mvn allure:serve
```

### ExtentReports
Reports are automatically generated in `reports/extent-reports/` after test execution.

### Screenshots
Failed test screenshots are automatically captured in `reports/screenshots/`.

## ⚙️ Configuration

### Environment Configuration
Edit `config/ui-test.properties`:

```properties
# Application URL
hospital.app.url=https://hospital-ui.healthsystem.com

# User Credentials
hospital.admin.username=admin@hospital.com
hospital.admin.password=TestAdmin123!

# Browser Settings
selenium.browser=chrome
selenium.headless=false
selenium.implicit.wait=10

# Database Configuration (for test data setup)
test.db.url=jdbc:mysql://localhost:3306/hospital_test
test.db.username=test_user
test.db.password=test_pass
```

### TestNG Configuration
Test suites are defined in `src/test/resources/testng-suites/`:
- `patient-management-suite.xml`
- `staff-operations-suite.xml`
- `appointments-suite.xml`
- `regression-suite.xml`

## 🏗️ Page Object Model

### Base Page
```java
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    // Common page elements and methods
}
```

### Patient Management Page
```java
public class PatientManagementPage extends BasePage {
    // Patient-specific page elements and methods
}
```

## 🔒 Compliance & Security

- **HIPAA Compliance**: Automated validation of patient data protection
- **Audit Trail**: All user actions are logged and validated
- **Access Controls**: Role-based access testing
- **Data Privacy**: Sensitive data masking in test reports

## 🧪 Test Data Management

### Dynamic Test Data
- Patient demographics generation
- Insurance provider simulation
- Medical condition datasets
- Appointment scheduling scenarios

### Static Test Data
- User roles and permissions
- Department configurations
- Medical procedure codes
- Insurance plan details

## 🔄 Continuous Integration

GitHub Actions workflow automatically runs tests on:
- Push to main branch
- Pull request creation
- Scheduled nightly runs

## 📈 Metrics & Analytics

- Test execution time tracking
- Browser performance metrics
- Page load time validation
- Accessibility compliance scoring

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Team

- **QA Automation Engineer**: Test framework development
- **Healthcare Domain Expert**: Test scenario validation
- **DevOps Engineer**: CI/CD pipeline management

## 🔗 Related Projects

- [Healthcare Patient Management API Testing](../healthcare-patient-management-api-testing)
- [Healthcare EHR Integration API Testing](../healthcare-ehr-integration-api-testing)
- [Healthcare Telemedicine Platform UI Testing](../healthcare-telemedicine-platform-ui-testing)

---

**Note**: This is a demo project for portfolio purposes. Ensure compliance with your organization's healthcare regulations and security policies before adapting for production use.