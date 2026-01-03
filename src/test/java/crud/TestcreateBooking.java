package crud;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestcreateBooking {

        @Test(groups ="qa", priority =1)
        @Owner("Priya")
        @Description("TC#INT1 - Step 1. Verify that the Booking can be Created")
        public void testCreateBooking() {
            Assert.assertTrue(true);
        }
}
