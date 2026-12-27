package com.training.student.steps;

import com.training.student.pages.StudentPage;
import com.training.student.support.TestContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class StudentCreationSteps {

    private final TestContext context;
    private StudentPage studentPage;

    public StudentCreationSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user opens the student management page")
    public void openStudentManagementPage() {
        studentPage = new StudentPage(context.getDriver());
        studentPage.open();
    }

    @When("the user enters valid student details")
    public void enterValidStudentDetails() {
        String email = "qa+" + UUID.randomUUID() + "@example.test";
        context.setGeneratedEmail(email);
        studentPage.enterStudentDetails(
                "QA",
                "Automation",
                email,
                "QA Automation"
        );
    }

    @And("submits the student form")
    public void submitStudentForm() {
        studentPage.submit();
    }

    @Then("the student is created successfully")
    public void verifyStudentCreated() {
        assertTrue(
                studentPage.isSuccessMessageDisplayed(),
                "The success message is not displayed."
        );
    }

    @And("correctly displayed")
    public void verifyStudentAppearsInRefreshedList() {
        assertTrue(
                studentPage.isStudentVisibleAfterRefresh(context.getGeneratedEmail()),
                "The created student does not appear in the refreshed list."
        );
    }
}
