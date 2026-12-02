package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends TestBase{


    @Test

    public void demoTest(){

        String eventTitle = "Playwright Test";


        LoginPage loginpage = new LoginPage(page, base_url);
        HomePage homePage=  loginpage.loginToApplication();
        //HomePage homePage = new HomePage(page);
        homePage.verifyHomePage();
        AdminEvents adminEvents = new AdminEvents(page);
        adminEvents.events();
        adminEvents.createEvent(eventTitle,
                "QA Test Summit",
                "Conference",
                "Hyderabad",
                "Hitech City",
                "2026-12-20T18:10",
                "100",
                "200");

        EventsPage eventsPage = new EventsPage(page);
        eventsPage.all_events();
        Locator targetEventCard = eventsPage.findEventCard(eventTitle);
        int seatsNumBeforeBooking = eventsPage.getSeatCount(targetEventCard);
        BookingFormPage bookingForm = eventsPage.proceed_For_Booking(targetEventCard);
        bookingForm.fillBookingForm("Samanth", "sam12@gmail.com", "9876544215");
        MyBookingPage bookings = new MyBookingPage(page);
        bookings.myBookings();
        page.reload();
        eventsPage.all_events();
        eventsPage.waitForEventsToLoad();
        eventsPage.getSeatsAfterBooking(eventTitle, seatsNumBeforeBooking);





    }
}
