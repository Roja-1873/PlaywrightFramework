package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class ChildPageRadioCheckBox {

    Playwright pw;
    Browser browser;
    Page page;
    BrowserContext context;

    @BeforeMethod(alwaysRun = true)
    public void setUp(){

        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        //BrowserContext is a new incognito window which will not share cookies
        context = browser.newContext();
        // Start tracing before creating / navigating a page.

        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        page= context.newPage();
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");


    }

    @AfterMethod
    public void tearDown(){

        // Stop tracing and export it into a zip archive.
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
    }


    @Test(groups = {"smoke"})

    public void childWindowTest(){

        Locator blinkingLinks = page.locator(".blinkingText");
        //Here after clicking on the link new page will open and child page is holding the new page
        Page childPage = context.waitForPage(()-> blinkingLinks.first().click());
        childPage.waitForLoadState();
       String childText =  childPage.locator(".red").textContent();
       String emaildId = childText.split("at ")[1].split(" ")[0];
       //System.out.println(emaildId);
        page.locator("#username").fill(emaildId);
        System.out.println(page.locator("#username").inputValue());
        page.waitForTimeout(3000);

    }

    @Test

    public void checkBoxTest(){
        Locator radiobtn = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
        radiobtn.click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();
        Assert.assertTrue(radiobtn.isChecked());

        Locator checkBox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions"));
        checkBox.check();
        Assert.assertTrue(checkBox.isChecked());

        page.getByRole(AriaRole.COMBOBOX).selectOption("Teacher");
        page.waitForTimeout(3000);

    }
}
