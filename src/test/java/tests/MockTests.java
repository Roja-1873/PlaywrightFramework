package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MockTests {

    Playwright pw;
    Browser browser;
    Page page;


    @BeforeTest
    public void setUp() {

        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        page.setDefaultTimeout(11000);// setting the time globally for all the actions to wait for 8 secs
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        PlaywrightAssertions.setDefaultAssertionTimeout(8000); // globally giving time for all the assertions

    }

    @Test(description = "sandbox banner is shown when 6 events are returned")

    public void demoTest() {

        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //locators
        //for actions by default the wait time is 10 secs
        page.getByPlaceholder("you@email.com").fill("roja2chinni@gmail.com");
        page.getByLabel("Password").fill("Rojasri@1873");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.route("**/api/events**", route -> route.fulfill(new Route.FulfillOptions().setPath(Paths.get("src/test/resources/events_6.json"))));
        //page.waitForTimeout(8000);

        Locator eventcards = page.getByTestId("event-card"); // it should return 6 cards only as we are passing only 6 in json file

        assertThat(eventcards.first()).isVisible(); // here if we don't add the assrtion statements, test will fail because page will load but it will not wait till all the event cards gets loading
        Assert.assertEquals(eventcards.count(), 6);

        assertThat(page.locator(".mx-1").first()).isVisible(); // Here we are validating the banner message is visible or not when 6 events are returned from the API

        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.route("**/api/events**", route -> route.fulfill(new Route.FulfillOptions().setPath(Paths.get("src/test/resources/events_4.json"))));
        Locator eventcards1 = page.getByTestId("event-card"); // it should return 4 cards only as we are passing only 4 in json file

        assertThat(eventcards1.first()).isVisible(); // here if we don't add the assrtion statements, test will fail because page will load but it will not wait till all the event cards gets loading
        Assert.assertEquals(eventcards1.count(), 4);

        assertThat(page.locator(".mx-1").first()).isHidden(); // Here we are validating the banner message is visible or not when 4 events are returned from the API

    }

    @Test

    public void resume_Test(){

        page.getByPlaceholder("you@email.com").fill("rahulshetty1@yahoo.com");
        page.getByLabel("Password").fill("magiclife1!");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
        page.getByTestId("nav-bookings").click();

        page.route("**/api/bookings**", route -> route.resume(new Route.ResumeOptions().setUrl("https://api.eventhub.rahulshettyacademy.com/api/bookings/72116"))); // here we are giving another account url which is having this record

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();

        assertThat(page.getByText("Access Denied")).isVisible();








    }

}
