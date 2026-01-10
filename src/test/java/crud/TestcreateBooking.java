package crud;

import base.BaseTest;
import endpoints.APIConstants;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojos.Booking_response;

public class TestcreateBooking extends BaseTest {

        @Test(groups ="reg", priority =1)
        @Owner("Priya")
        @Description("TC#INT1 - Step 1. Verify that the Booking can be Created")
        public void testCreateBookingPOST() {
            requestSpecification.basePath(APIConstants.CREATE_UPDATE_BOOKING_URL);
            response = RestAssured.given(requestSpecification)
                    .when().body(payloadManager.createPayloadBookingAsString())
                    .post();
            validatableResponse = response.then().log().all();
            validatableResponse.statusCode(200);
            Booking_response bookingResponse = payloadManager.bookingResponseJava(response.asString());
            assertActions.verifyStringKey(bookingResponse.getBooking().getFirstname(), "Pramod");
            assertActions.verifyStringKeyNotNull(bookingResponse.getBookingid());
        }
}
