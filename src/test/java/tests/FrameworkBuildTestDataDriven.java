package tests;

import com.microsoft.playwright.Locator;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

public class FrameworkBuildTestDataDriven extends TestBase{

    @DataProvider(name="eventBookingData")
    public Object[][] eventBookingData() throws IOException {
        return DataProviderUtil.getJsonDataToMap("src/test/resources/eventBookingData.json");

    }



    @Test(dataProvider = "eventBookingData")
    public void demoTest(HashMap<String, String> data){

        System.out.println("Test method is executing");
        System.out.println(data);

        LoginPage loginpage = new LoginPage(page, base_url);
        HomePage homePage=  loginpage.loginToApplication();
        //HomePage homePage = new HomePage(page);
        homePage.verifyHomePage();
        AdminEvents adminEvents = new AdminEvents(page);
        adminEvents.events();
        adminEvents.createEvent(
                data.get("title"),
                data.get("description"),
                data.get("category"),
                data.get("city"),
                data.get("venue"),
                data.get("dateTime"),
                data.get("price"),
                data.get("totalSeats")
        );

        EventsPage eventsPage = new EventsPage(page);
        eventsPage.all_events();
        Locator targetEventCard = eventsPage.findEventCard(data.get("title"));
        int seatsNumBeforeBooking = eventsPage.getSeatCount(targetEventCard);
        BookingFormPage bookingForm = eventsPage.proceed_For_Booking(targetEventCard);
        bookingForm.fillBookingForm(data.get("fullName"), data.get("email"), data.get("phone"));
        MyBookingPage bookings = new MyBookingPage(page);
        bookings.myBookings();
        page.reload();
        eventsPage.all_events();
        eventsPage.waitForEventsToLoad();
        eventsPage.getSeatsAfterBooking(data.get("title"), seatsNumBeforeBooking);





    }
}
