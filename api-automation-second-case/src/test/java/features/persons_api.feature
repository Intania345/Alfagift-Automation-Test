Feature: Verify following response data persons endpoint

  Scenario: Verify the value of total data should return the expected amount “10”
    Given User sets API endpoint with query parameters
    When  User sends GET request to api v2 persons
    Then  Response should have status code 200
    And   Total data should be 10

  Scenario: Verify each person’s gender should return the expected value “male”
    Given User sets API endpoint with query parameters
    When  User sends GET request to api v2 persons
    Then  Response should have status code 200
    And   Each gender of persons should be "male"

  Scenario: Verify each person’s birthday should return the value between the given birthday_start, and birthday_end
    Given User sets API endpoint with query parameters
    When  User sends GET request to api v2 persons
    Then  Response should have status code 200
    And   Each birthday of persons should be between "1990-01-01" and "2000-12-31"

