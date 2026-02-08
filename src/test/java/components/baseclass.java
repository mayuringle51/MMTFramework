package components;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pages.LandingPage;

public class baseclass {

	public WebDriver driver;
	public Properties prop;
	public LandingPage landingPage;

	
	public void driverSetup() throws IOException {

		prop = new Properties();
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\resources\\config.properties");
		prop.load(file);
		browerSetup();
		driver.get(getURL());

	}

	private void browerSetup() {
		if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (prop.getProperty("browser").equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new SafariDriver();
		}
	}

	private String getURL() {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Timeout()));
		return prop.getProperty("url");
	}

	private int Timeout() {
		String timeout = prop.getProperty("implicitTimeout");
		return Integer.parseInt(timeout);
	}

	@AfterMethod
	public void tearDown() {
		driver.close();
	}

	@BeforeMethod
	public LandingPage InitiliaseBrowser() throws IOException {
		driverSetup();
		landingPage = new LandingPage(driver);
		return landingPage;

	}
	
	public List<HashMap<String,String>> getJsonData() throws IOException {
		File file = new File(System.getProperty("user.dir")+"\\src\\test\\java\\testData\\registerData.json");
		String Json = FileUtils.readFileToString(file,StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(Json, new TypeReference<List<HashMap<String,String>>>(){});
		return data;
	}
}
