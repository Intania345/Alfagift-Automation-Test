package stepDefinitions;

import controller.PersonController;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import view.APIResponseValidator;

import static org.junit.Assert.assertEquals;

public class PersonAPISteps {
    public Response response;
    public int ResponseCode;
    public PersonController controller = new PersonController();
    public APIResponseValidator validator = new APIResponseValidator();

    @Given("User sets API endpoint with query parameters")
    public void user_sets_api_endpoint() {
        System.out.println("Already sets in controller");
    }

    @When("User sends GET request to api v2 persons")
    public void User_sends_GET_request_to_api_v2_persons() {
        response = controller.getPersonsData();
    }

    @Then("Response should have status code {int}")
    public void response_should_have_status_code(Integer int1) {
        response.then().statusCode(200);
        ResponseCode = response.getStatusCode();
        assertEquals(200, ResponseCode);
    }

    @Then("Total data should be {int}")
    public void total_data_should_be(Integer Total) throws Exception {
        validator.validateResponseTotal(response, Total);
    }

    @Then("Each gender of persons should be {string}")
    public void Each_gender_of_persons_should_be(String Gender) throws Exception {
        validator.validateResponseGender(response, "male");
    }

    @Then("Each birthday of persons should be between {string} and {string}")
    public void Each_birthday_of_persons_should_be_between(String birthday_start, String birthday_end) throws Exception {
        validator.validateResponseBirthday(response, "1990-01-01", "2000-12-31");
    }
}
