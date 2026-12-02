package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {

    Page page;
    String base_url;
    private final static String email_placeholder = "you@email.com";
    private final static String password_label = "Password";


    public LoginPage(Page page, String baseUrl) {

        this.page = page;
        this.base_url = baseUrl;

    }

    public HomePage loginToApplication(){
        page.navigate(base_url);


        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //locators
        //for actions by default the wait time is 10 secs
        page.getByPlaceholder(email_placeholder).fill("roja2chinni@gmail.com");
        page.getByLabel(password_label).fill("Rojasri@1873");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();

        HomePage homePage = new HomePage(page);
        return homePage;

    }

}
