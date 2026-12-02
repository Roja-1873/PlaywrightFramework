package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTests {

    Playwright pw;
    Browser browser;
    Page page;

    @BeforeTest
    public void setUp(){

        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page=browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        page.setDefaultTimeout(11000);// setting the time globally for all the actions to wait for 8 secs
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        PlaywrightAssertions.setDefaultAssertionTimeout(8000); // globally giving time for all the assertions

    }

    @Test

    public void demoTest(){

        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //locators
        //for actions by default the wait time is 10 secs
        page.getByPlaceholder("you@email.com").fill("roja2chinni@gmail.com");
        page.getByLabel("Password").fill("Rojasri@1873");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");

        //Creating Event

        page.getByLabel("Title").fill("Hyderabad Event");
        page.locator("#admin-event-form textarea").fill("QA Summit", new Locator.FillOptions().setTimeout(12000)); // giving custom timeout for this action to wait for 12 secs
        page.getByLabel("Category").selectOption("Workshop");
        page.locator("#city").fill("Hyderabad");
        page.getByPlaceholder("Venue name & address").fill("Hitech City");
        page.getByLabel("Event Date & Time").fill("2026-11-30T09:45");
        page.getByPlaceholder("0.00").fill("100");
        page.locator("#total-seats").fill("200");
        page.waitForTimeout(3000);
        page.getByTestId("add-event-btn").click(new Locator.ClickOptions().setTimeout(6000)); //giving custom timeout for this action to wait for 6 secs

        //Event Created!
        assertThat(page.getByText("Event created!")).isVisible();// by default assertion will wait for 5 secs
        //Find newly created event in the list
        page.locator("#nav-events").click();
        Locator eventCards = page.getByTestId("event-card"); //{loc1, loc2, loc3}
        System.out.println(eventCards.count());
        Locator targetEventCard = eventCards.filter(new Locator.FilterOptions().setHasText("Hyderabad Event"));
        assertThat(targetEventCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000)); // giving custom timeout specially for this assertion
        //getByText is a locator method which will return the matching element with text we are passing
        String seatsText = targetEventCard.getByText("seats").innerText();
        System.out.println(seatsText);
        int seatNumBeforeBooking = Integer.parseInt(seatsText.split(" ")[0]);
        targetEventCard.getByTestId("book-now-btn").click(new Locator.ClickOptions().setTimeout(9000));

        //Book a seat
        page.getByPlaceholder("Your full name").fill("Samantha");
        page.getByTestId("customer-email").fill("sam123@gmial.com");
        page.locator("#phone").fill("1234567890");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bookingRef = page.locator(".booking-ref").innerText();
        System.out.println(bookingRef);
        page.getByText("View My Bookings").click(new Locator.ClickOptions().setTimeout(5000));

        //Verify Booking cards

        Locator bookingCards = page.locator("#booking-card");
        Locator targetBookingCard = bookingCards.filter(new Locator.FilterOptions().setHasText(bookingRef));
        assertThat(targetBookingCard).isVisible();

        //Seats Count reduction check after booking

        page.locator("#nav-events").click();
        page.waitForTimeout(5000);
        Locator eventCardsAfterbooking = page.getByTestId("event-card");
        Locator targetEventCardAfterBooking = eventCardsAfterbooking.filter(new Locator.FilterOptions().setHasText("Hyderabad Event"));
        String seatsTextAfterBooking = targetEventCardAfterBooking.getByText("seats").innerText();
        System.out.println(seatsTextAfterBooking);

        int SeatNumAfterBooking = Integer.parseInt(seatsTextAfterBooking.split(" ")[0]);
        Assert.assertTrue(seatNumBeforeBooking > SeatNumAfterBooking);




    }
}
