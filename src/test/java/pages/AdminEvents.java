package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEvents {

    Page page;

    private final static String title_label = "Title";
    private final static String title_Description = "Describe the event…";
    private final static String category_label = "Category";
    private final static String city_label = "City";
    private final static String venue_placeholder = "Venue name & address";
    private final static String eventdate_label = "Event Date & Time";
    private final static String price_placeholder = "0.00";
    private final static String seats_label = "Total Seats";
    private final static String addEventBtn ="add-event-btn";
    private final static String success_msg ="Event created!";

    public AdminEvents(Page page) {
        this.page = page;
    }

    public void events(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }

    public void createEvent(String title, String description, String category, String city, String venue, String eventDate, String price, String seats){
        page.getByLabel(title_label).fill(title);
        page.getByPlaceholder(title_Description).fill(description, new Locator.FillOptions().setTimeout(12000)); // giving custom timeout for this action to wait for 12 secs
        page.getByLabel(category_label).selectOption(category);
        page.getByLabel(city_label).fill(city);
        page.getByPlaceholder(venue_placeholder).fill(venue);
        page.getByLabel(eventdate_label).fill(eventDate);
        page.getByPlaceholder(price_placeholder).fill(price);
        page.getByLabel(seats_label).fill(seats);
        page.waitForTimeout(3000);
        page.getByTestId(addEventBtn).click(new Locator.ClickOptions().setTimeout(6000)); //giving custom timeout for this action to wait for 6 secs

        //Event Created!
        assertThat(page.getByText(success_msg)).isVisible();// by default assertion will wait for 5 secs

    }
}
