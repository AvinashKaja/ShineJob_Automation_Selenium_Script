package shinejob;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

@SuppressWarnings("unused")
public class ShineLabs {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-infobars");
		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://www.shine.com");
		driver.manage().window().maximize();
		
		System.out.println("Page Title: " + driver.getTitle());
	    System.out.println("Current URL: " + driver.getCurrentUrl());
		login(driver);
        searchJobs(driver);
        applyingForJob(driver);
       	}
		 public static void login(WebDriver driver) throws InterruptedException {
		
	        WebElement login=driver.findElement(By.xpath("//*[@id=\"__next\"]/header/div[3]/div/div/div[2]/div[1]/div/button"));
	        login.click();
	        Thread.sleep(2000);
	        
	        WebElement email = driver.findElement(By.name("email"));
	        email.sendKeys("kajaavinash2002@gmail.com");
	        Thread.sleep(3000);
	        
	        WebElement password = driver.findElement(By.name("password"));
	        password.sendKeys("Avinash@2002");
	        
	        driver.findElement(By.xpath("(//button[text()='Login'])[3]")).click();
	        Thread.sleep(2000); 
	        
	        System.out.println("Logged in successfully.");
	        System.out.println("Page Title After Login: " + driver.getTitle());
	        System.out.println("Current URL After Login: " + driver.getCurrentUrl());
	    }
		 public static void searchJobs(WebDriver driver) throws InterruptedException { 
		
		 WebElement search= driver.findElement(By.id("skills"));
		 search.click();
		 
	        WebElement jobType = driver.findElement(By.id("id_q"));
	        jobType.click();
	        jobType.sendKeys("Software Tester");
	        Thread.sleep(1000);
	        
	        WebElement setlocation = driver.findElement(By.id("id_loc"));
	        setlocation.click();
	        setlocation.sendKeys("Hyderabad");
	        Thread.sleep(1000);
	        
	        WebElement experienceBox = driver.findElement(By.id("searchBar_experience"));
	        experienceBox.click();    
	        experienceBox.sendKeys("2");
	        Thread.sleep(1000);
	        
	        driver.findElement(By.id("id_new_search_submit_button")).click();
	        Thread.sleep(0000); 
 	    }
	 
	 public static void applyingForJob(WebDriver driver) throws InterruptedException {
	
		 
		 	JavascriptExecutor scroll = (JavascriptExecutor) driver;
		 	scroll.executeScript("window.scrollBy(0,300)");
	        driver.findElement(By.xpath("(//div[@class=\"jobCardNova_bigCardCenter__uVExC\"])[2]")).click();
	        
	        WebElement JobTitle=driver.findElement(By.xpath("//*[@class=\"jdCard_jdHeading__PNubI\"]"));
	        String JobTitles = JobTitle.getText();
	        System.out.println("Job Title: " + JobTitles);
	        
	        WebElement CompanyName=driver.findElement(By.xpath("//*[@class=\"jdCard_jdSubHeading__g2e7D\"]"));
	        String companyNameText = CompanyName.getText();
	        System.out.println("Company Name: " + companyNameText);
	        
	        WebElement nova =  driver.findElement(By.xpath("//button[@class=\"jdCard_jdBtn__fkrMw nova_btn nova_btn-primary \"]"));
	        nova.click();
	        Thread.sleep(1000);
	        
	        WebElement schedule = driver.findElement(By.xpath("//span[@class=\"interviewAssuredModalNova_schedule__SAYZN\"]"));
	       	schedule.click();
	        Thread.sleep(1000);
	        
	        WebElement scheduleTime = driver.findElement(By.xpath("(//span[@class=\"scheduleForLaterModalNova_scheduleTime__vnoox \"])[1]"));
	        scheduleTime.click();
	        
	        WebElement Inner = driver.findElement(By.xpath("//button[@class=\"scheduleForLaterModalNova_scheduleModalInnerBottomBtn__nVS5b nova_btn nova_btn-primary\"]"));
	        Inner.click();
	        
	        Thread.sleep(1000);
	        
	        WebElement confirmationmessage = driver.findElement(By.xpath("//button[@class=\"youAreAllSetModalNova_youAreModalInnerBottomBtn__2vgYS nova_btn nova_btn-primary\"]"));
	        System.out.println("Confirmation Message: " + confirmationmessage.getText());
	        confirmationmessage.click();
	        
	       
	        
	        
	    }
	 

}






















