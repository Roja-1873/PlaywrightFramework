package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static java.nio.file.Paths.get;

public class HiddenAlertDialogMouseHover {

    Playwright pw;
    Browser browser;
    Page page;

    @BeforeTest(alwaysRun = true)
    public void setUp() {

        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");

    }

    @Test(groups = {"smoke"})

    public void Hidden_MouseHover_Alert(){

        Assert.assertTrue(page.getByPlaceholder("Hide/Show Example").isVisible());
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Hide")).click();
        Assert.assertTrue(page.getByPlaceholder("Hide/Show Example").isHidden());
        page.onDialog(dialog -> dialog.accept());
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
        page.waitForTimeout(3000);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
        //page.waitForTimeout(3000);
       // page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).click();

        FrameLocator framePage = page.frameLocator("#courses-iframe");
        framePage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
        //here we used parent to child traverse in locator [findout parent here I have taken class then give space and then tag of child here tag is h1]
        String learningText = framePage.locator(".inner-box h1").textContent();
        System.out.println(learningText);

    }

    @Test
    public void screenshot(){

        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pageScreenshot.png")));

        Locator hiddenText = page.getByPlaceholder("Hide/Show Example");
        hiddenText.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("HiddenTextScreenshot.png")));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Hide")).click();
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("EntirePageAfterHidden.png")));



    }
}
