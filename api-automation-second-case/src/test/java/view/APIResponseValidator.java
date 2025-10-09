package view;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

import io.cucumber.java.en.*;
import org.junit.Assert;

import java.text.SimpleDateFormat;
import java.util.Date;

public class APIResponseValidator {

    public void validateResponseTotal(Response response, int Total) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.asString());
        JsonNode data = root.get("data");

        Assert.assertEquals("Total data should match expected quantity", Total, data.size());
    }

    public void validateResponseGender(Response response, String Gender) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.asString());
        JsonNode data = root.get("data");

        for (JsonNode person : data) {
            String gender = person.get("gender").asText();
            Assert.assertEquals("Gender should be " + Gender, Gender, gender);

        }
    }

    public void validateResponseBirthday(Response response, String birthday_start, String birthday_end) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.asString());
        JsonNode data = root.get("data");

        SimpleDateFormat birthdate = new SimpleDateFormat("yyyy-MM-dd");
        Date startDate = birthdate.parse(birthday_start);
        Date endDate = birthdate.parse(birthday_end);

        for (JsonNode person : data) {
            String birthdayString = person.get("birthday").asText().substring(0, 10);
            Date birthday = birthdate.parse(birthdayString);
            Assert.assertTrue("Birthday should be within range", !birthday.before(startDate) && !birthday.after(endDate));
        }
    }
}
