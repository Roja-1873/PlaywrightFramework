package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MyBookingPage {

    Page page;
    public MyBookingPage(Page page){

        this.page = page;
    }

    public void myBookings(){

        String bookingRef = page.locator(".booking-ref").innerText();
        System.out.println(bookingRef);
        page.getByText("View My Bookings").click();

        //Verify Booking cards

        Locator bookingCards = page.locator("#booking-card");
        Locator targetBookingCard = bookingCards.filter(new Locator.FilterOptions().setHasText(bookingRef));
        assertThat(targetBookingCard).isVisible();


    }
}
