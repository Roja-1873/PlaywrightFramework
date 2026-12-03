package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TestBase {

    Playwright pw;
    Browser browser;
    Page page;
    String base_url;

    @BeforeTest
    public void setUp() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        String browserName= prop.getProperty("browser");

        //The below 2 lines are for command line execution, if we are not passing any value from command line then it will take the value from config.properties file

        //String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
        //String envName = System.getProperty("env")!=null ? System.getProperty("env") : prop.getProperty("env");



        pw = Playwright.create();

        if("firefox".equals(browserName))
        {
            browser = pw.firefox().launch();
        }
        else if("safari".equals(browserName))
        {
            browser = pw.webkit().launch();
        }
        else{
            //browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = pw.chromium().launch();
        }

        page=browser.newPage();
        page.setDefaultTimeout(11000);
        base_url = prop.getProperty("qa.base_url");



    }
}
