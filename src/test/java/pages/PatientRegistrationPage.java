package com.healthcare.hospital.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

public class PatientRegistrationPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    @FindBy(id = "patientFirstName")
    private WebElement firstNameField;
    
    @FindBy(id = "patientLastName")
    private WebElement lastNameField;
    
    @FindBy(id = "patientDOB")
    private WebElement dateOfBirthField;
    
    @FindBy(id = "patientGender")
    private WebElement genderDropdown;
    
    @FindBy(id = "patientPhone")
    private WebElement phoneField;
    
    @FindBy(id = "patientEmail")
    private WebElement emailField;
    
    @FindBy(id = "patientAddress")
    private WebElement addressField;
    
    @FindBy(id = "emergencyContactName")
    private WebElement emergencyContactField;
    
    @FindBy(id = "emergencyContactPhone")
    private WebElement emergencyPhoneField;
    
    @FindBy(id = "insuranceProvider")
    private WebElement insuranceProviderDropdown;
    
    @FindBy(id = "policyNumber")
    private WebElement policyNumberField;
    
    @FindBy(id = "groupNumber")
    private WebElement groupNumberField;
    
    @FindBy(id = "registerPatientBtn")
    private WebElement registerButton;
    
    @FindBy(id = "cancelBtn")
    private WebElement cancelButton;
    
    @FindBy(className = "success-message")
    private WebElement successMessage;
    
    @FindBy(className = "error-message")
    private WebElement errorMessage;
    
    public PatientRegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    public void enterPatientDetails(String firstName, String lastName, String dob, String gender) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
        
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        
        dateOfBirthField.clear();
        dateOfBirthField.sendKeys(dob);
        
        Select genderSelect = new Select(genderDropdown);
        genderSelect.selectByVisibleText(gender);
    }
    
    public void enterContactInformation(String phone, String email, String address) {
        phoneField.clear();
        phoneField.sendKeys(phone);
        
        emailField.clear();
        emailField.sendKeys(email);
        
        addressField.clear();
        addressField.sendKeys(address);
    }
    
    public void enterEmergencyContact(String contactName, String contactPhone) {
        emergencyContactField.clear();
        emergencyContactField.sendKeys(contactName);
        
        emergencyPhoneField.clear();
        emergencyPhoneField.sendKeys(contactPhone);
    }
    
    public void enterInsuranceDetails(String provider, String policyNumber, String groupNumber) {
        Select insuranceSelect = new Select(insuranceProviderDropdown);
        insuranceSelect.selectByVisibleText(provider);
        
        policyNumberField.clear();
        policyNumberField.sendKeys(policyNumber);
        
        groupNumberField.clear();
        groupNumberField.sendKeys(groupNumber);
    }
    
    public void clickRegisterButton() {
        registerButton.click();
    }
    
    public void clickCancelButton() {
        cancelButton.click();
    }
    
    public String getSuccessMessage() {
        return successMessage.getText();
    }
    
    public String getErrorMessage() {
        return errorMessage.getText();
    }
    
    public boolean isRegistrationSuccessful() {
        try {
            return successMessage.isDisplayed() && 
                   successMessage.getText().contains("Patient registered successfully");
        } catch (Exception e) {
            return false;
        }
    }
}