package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;  //log4j
import org.apache.logging.log4j.Logger; //log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

//this BaseClass contains commonly used classes for the project
public class BaseClass {

	 public  static WebDriver driver;
	 public Logger logger;
	 public Properties p;
	 
	@BeforeClass(groups = {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException {
		
		//loading config.properities file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(file);  //loads property file
		 
		logger = LogManager.getLogger(this.getClass());
		
		//if we want to execute test cases in Grid Remote environment, follow the below steps
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities cap = new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows")) {
				
				cap.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac")) {
				
				cap.setPlatform(Platform.MAC);
				
			}
			else {
				System.err.println("No matching OS is found");
				return;
			}
			
			//browser
			switch(br.toLowerCase()) {
			
			case "chrome": cap.setBrowserName("chrome");
							break;
							
			case "mac":cap.setBrowserName("mac");
						break;
						
			case "edge":cap.setBrowserName("MicrosoftEdge");
					break;
					
			default: System.out.println("No matching browser");
						return;												
						
			}
			
			//launch the remote web driver here
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);
		
		}
		
		// Below is the condition if the grid is executed in local environment
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch(br.toLowerCase()) {
			
			
			case "chrome" : driver= new ChromeDriver();
							break;
			case "edge" : driver = new EdgeDriver();
							break;
			case "firefox" : driver = new FirefoxDriver();
							break;
			default : System.out.println("Invalid browser");
						return;
			}
			
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://tutorialsninja.com/demo/");
		driver.get(p.getProperty("AppUrl"));  //reading url from properties file
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups = {"Sanity","Regression","Master"})
	public void tearDown() {
		driver.quit();
		
	}
	
	
	//this method is used to generate random letters/numbers/Alpanumeric fields for every registration page entries
		public String randomString() {
			
			 String generated_string =  RandomStringUtils.randomAlphabetic(5);
			 return generated_string;
		}
		
		
		public String randomNumber() {
			
			 String generated_num =  RandomStringUtils.randomNumeric(10);
			 return generated_num;
		}
		
		public String randomAlpaNumeric() {
			
			 String generated_alpanum =  RandomStringUtils.randomAlphanumeric(8);
			 return generated_alpanum;
		}

		public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String destination = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

		try {
			FileUtils.copyFile(source, new File(destination));
		} catch (Exception e) {
			e.getMessage();
		}
		return destination;

	}
	
}
