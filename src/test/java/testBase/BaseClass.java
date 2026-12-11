package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import com.google.common.io.Files;
import org.testng.annotations.Parameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.URL;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariOptions;

public class BaseClass {
	
private static final Logger logger = LogManager.getLogger(BaseClass.class);
	
	
	//Initialize driver & Launch Chrome browser
	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	public Properties p;
	public static WebDriver getDriver() {
	    return tlDriver.get();
	}
	
	
	
	@BeforeClass(groups = {"sanity", "regression", "data"})
	@Parameters({"os", "browser"})
	public void openApp(@Optional("mac") String os, @Optional("chrome") String br) throws IOException {

	    try {
	        logger.debug("Starting browser setup. OS: {}, Browser: {}", os, br);

	        FileReader file = new FileReader(".//src//test//resources//config.properties");
	        p = new Properties();
	        p.load(file);
	        file.close();

	        logger.info("Configuration properties loaded successfully.");

	        // Read execution environment from config.properties
	        String executionEnv = p.getProperty("execution_env").trim().toLowerCase();

	        logger.info("Execution environment: {}", executionEnv);

	        // Select browser and execution environment
	        switch (br.toLowerCase()) {

	            case "chrome":
	                ChromeOptions chromeOptions = new ChromeOptions();

	                if (executionEnv.equals("remote")) {
	                    chromeOptions.setPlatformName(os);
	                    tlDriver.set(new RemoteWebDriver(
	                            new URL("http://localhost:4444"), chromeOptions));
	                } else if (executionEnv.equals("local")) {
	                    tlDriver.set(new ChromeDriver(chromeOptions));
	                } else {
	                    throw new IllegalArgumentException("Invalid execution environment: " + executionEnv);
	                }
	                break;

	            case "firefox":
	                FirefoxOptions firefoxOptions = new FirefoxOptions();

	                if (executionEnv.equals("remote")) {
	                    firefoxOptions.setPlatformName(os);
	                    tlDriver.set(new RemoteWebDriver(
	                            new URL("http://localhost:4444"), firefoxOptions));
	                } else if (executionEnv.equals("local")) {
	                    tlDriver.set(new FirefoxDriver(firefoxOptions));
	                } else {
	                    throw new IllegalArgumentException("Invalid execution environment: " + executionEnv);
	                }
	                break;

	            case "safari":
	                SafariOptions safariOptions = new SafariOptions();

	                if (executionEnv.equals("remote")) {
	                    safariOptions.setPlatformName(os);
	                    tlDriver.set(new RemoteWebDriver(
	                            new URL("http://localhost:4444"), safariOptions));
	                } else if (executionEnv.equals("local")) {
	                    tlDriver.set(new SafariDriver(safariOptions));
	                } else {
	                    throw new IllegalArgumentException("Invalid execution environment: " + executionEnv);
	                }
	                break;

	            default:
	                logger.error("Invalid browser name: {}", br);
	                throw new IllegalArgumentException("Invalid browser name: " + br);
	        }

	        logger.info("{} browser launched successfully in {} environment.", br, executionEnv);

	        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        getDriver().get(p.getProperty("appURL"));
	        logger.info("Application launched: {}", p.getProperty("appURL"));

	        getDriver().manage().window().maximize();

	        logger.debug("Browser setup completed successfully.");

	    } catch (Exception e) {
	        logger.error("Failed during browser setup.", e);
	        throw e;
	    }
	} // Ends openApp Method
	
	
	
	
	
	@AfterClass(groups = {"sanity", "regression", "data"})
	public void closeApp() {

	    try {
	        logger.debug("Starting browser teardown.");

	        if (getDriver() != null) {
	            getDriver().quit();
	            logger.info("Browser closed successfully.");
	        }

	    } catch (Exception e) {
	        logger.error("Error while closing browser.", e);
	        throw e;

	    } finally {
	        tlDriver.remove();
	        logger.debug("ThreadLocal WebDriver removed.");
	    }
	} //Ends Close App Method
	
	
	public String captureScreen(String tname) throws IOException {

	    try {
	        logger.debug("Capturing screenshot for test: {}", tname);

	        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

	        TakesScreenshot ts = (TakesScreenshot) getDriver();
	        File source = ts.getScreenshotAs(OutputType.FILE);

	        String targetPath = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timeStamp + ".png";

	        File target = new File(targetPath);
	        target.getParentFile().mkdirs();

	        Files.copy(source, target);

	        logger.info("Screenshot saved successfully: {}", targetPath);

	        return targetPath;

	    } catch (Exception e) {
	        logger.error("Failed to capture screenshot for test: {}", tname, e);
	        throw e;
	    }
	}

} // Ends BaseClass
