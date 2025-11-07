package com.healthcare.hospital.tests;

import com.healthcare.hospital.base.BaseTest;
import com.healthcare.hospital.pages.PatientRegistrationPage;
import com.healthcare.hospital.pages.LoginPage;
import com.healthcare.hospital.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

public class PatientRegistrationTests extends BaseTest {
    
    private PatientRegistrationPage patientRegistrationPage;
    private LoginPage loginPage;
    
    @BeforeMethod
    public void setUp() {
        loginPage = new LoginPage(driver);
        patientRegistrationPage = new PatientRegistrationPage(driver);
        
        // Login as hospital staff
        loginPage.login(
            config.getProperty("hospital.admin.username"),
            config.getProperty("hospital.admin.password")
        );
        
        // Navigate to patient registration
        driver.get(config.getProperty("hospital.app.url") + "/patients/register");
    }
    
    @Test(priority = 1, description = "Register new patient with valid details")
    public void testValidPatientRegistration() {
        // Arrange
        String firstName = "John";
        String lastName = "Doe";
        String dob = "1985-06-15";
        String gender = "Male";
        String phone = "555-0123";
        String email = "john.doe@email.com";
        String address = "123 Main St, Anytown, ST 12345";
        String emergencyContact = "Jane Doe";
        String emergencyPhone = "555-0124";
        String insuranceProvider = "BlueCross BlueShield";
        String policyNumber = "BC123456789";
        String groupNumber = "GRP001";
        
        // Act
        patientRegistrationPage.enterPatientDetails(firstName, lastName, dob, gender);
        patientRegistrationPage.enterContactInformation(phone, email, address);
        patientRegistrationPage.enterEmergencyContact(emergencyContact, emergencyPhone);
        patientRegistrationPage.enterInsuranceDetails(insuranceProvider, policyNumber, groupNumber);
        patientRegistrationPage.clickRegisterButton();
        
        // Assert
        Assert.assertTrue(patientRegistrationPage.isRegistrationSuccessful(), 
            "Patient registration should be successful");
        Assert.assertTrue(patientRegistrationPage.getSuccessMessage().contains("Patient registered successfully"),
            "Success message should be displayed");
    }
    
    @Test(priority = 2, description = "Verify required field validation")
    public void testRequiredFieldValidation() {
        // Act - Try to register without required fields
        patientRegistrationPage.clickRegisterButton();
        
        // Assert
        Assert.assertTrue(patientRegistrationPage.getErrorMessage().contains("required"),
            "Error message should indicate required fields");
    }
    
    @Test(priority = 3, description = "Register patient with insurance verification")
    public void testPatientRegistrationWithInsuranceVerification() {
        // Arrange
        String[] patientData = TestDataProvider.getPatientData("valid_with_insurance");
        
        // Act
        patientRegistrationPage.enterPatientDetails(
            patientData[0], patientData[1], patientData[2], patientData[3]);
        patientRegistrationPage.enterContactInformation(
            patientData[4], patientData[5], patientData[6]);
        patientRegistrationPage.enterEmergencyContact(
            patientData[7], patientData[8]);
        patientRegistrationPage.enterInsuranceDetails(
            patientData[9], patientData[10], patientData[11]);
        patientRegistrationPage.clickRegisterButton();
        
        // Assert
        Assert.assertTrue(patientRegistrationPage.isRegistrationSuccessful(),
            "Patient registration with insurance should be successful");
    }
    
    @Test(priority = 4, description = "Register emergency patient")
    public void testEmergencyPatientRegistration() {
        // Arrange - Minimal required information for emergency
        String firstName = "Emergency";
        String lastName = "Patient";
        String dob = "1990-01-01";
        String gender = "Female";
        
        // Act
        patientRegistrationPage.enterPatientDetails(firstName, lastName, dob, gender);
        patientRegistrationPage.clickRegisterButton();
        
        // Assert
        Assert.assertTrue(patientRegistrationPage.isRegistrationSuccessful(),
            "Emergency patient registration should be successful with minimal information");
    }
    
    @Test(priority = 5, description = "Verify duplicate patient prevention")
    public void testDuplicatePatientPrevention() {
        // Arrange - Use existing patient data
        String firstName = "John";
        String lastName = "Doe";
        String dob = "1985-06-15";
        String gender = "Male";
        
        // Act
        patientRegistrationPage.enterPatientDetails(firstName, lastName, dob, gender);
        patientRegistrationPage.clickRegisterButton();
        
        // Assert
        Assert.assertTrue(patientRegistrationPage.getErrorMessage().contains("already exists") ||
                         patientRegistrationPage.getErrorMessage().contains("duplicate"),
            "System should prevent duplicate patient registration");
    }
}