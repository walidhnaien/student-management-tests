# language: en
@ui @creation @STUA4-1 @STUA4-7
Feature: Student creation

  As a student management user
  I want to create a student
  So that the student is registered and appears in the student list

  Scenario: Create a student with valid information
    Given the user opens the student management page
    When the user enters valid student details
    And submits the student form
    Then the student is created successfully
    And correctly displayed
