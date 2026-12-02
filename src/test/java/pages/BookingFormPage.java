package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {

    Page page;


    private final static String name_placeholder = "Your full name";
    private final static String email_testId = "customer-email";
    private final static String phn_placeholder= "+91 98765 43210";

    public BookingFormPage(Page page){
        this.page = page;
    }




    public void fillBookingForm(String name, String email, String phnnum){
        page.getByPlaceholder(name_placeholder).fill(name);
        page.getByTestId(email_testId).fill(email);
        page.getByPlaceholder(phn_placeholder).fill(phnnum);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();

    }
}
