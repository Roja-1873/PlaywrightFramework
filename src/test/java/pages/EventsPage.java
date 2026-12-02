package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage {

    Page page;

    public EventsPage(Page page) {

        this.page = page;
    }

    public void all_events() {


        page.locator("#nav-events").click();

    }

    public Locator waitForEventsToLoad(){

        Locator eventCards = page.getByTestId("event-card"); //{loc1, loc2, loc3}
        assertThat(eventCards.first()).isVisible();
        return eventCards;

    }

    public Locator findEventCard(String eventTitle){

        Locator eventCards = waitForEventsToLoad();
        Locator targetEventCard = eventCards.filter(new Locator.FilterOptions().setHasText(eventTitle));
        assertThat(targetEventCard).isVisible();
        return targetEventCard;

    }

    public int getSeatCount(Locator targetEventCard){

        String seatsText = targetEventCard.getByText("seats").innerText();
        System.out.println(seatsText);
        return Integer.parseInt(seatsText.split(" ")[0]);

    }

    public BookingFormPage proceed_For_Booking(Locator targetEventCard){

        targetEventCard.getByTestId("book-now-btn").click();
        return new BookingFormPage(page);

    }

    public void getSeatsAfterBooking(String eventTitle, int seatsBeforeBooking){
        Locator eventCardsAfterbooking = page.getByTestId("event-card");
        Locator targetEventCardAfterBooking = eventCardsAfterbooking.filter(new Locator.FilterOptions().setHasText(eventTitle));
        int seatsAfterBooking = getSeatCount(targetEventCardAfterBooking);
        Assert.assertTrue(seatsBeforeBooking > seatsAfterBooking);
    }








}
