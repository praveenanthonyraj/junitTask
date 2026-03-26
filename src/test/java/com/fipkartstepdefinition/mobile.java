package com.fipkartstepdefinition;

import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.*;

public class mobile {

    static WebDriver driver;
    static long start;

    @BeforeClass
    public static void browserLaunch() throws InterruptedException {
    	System.setProperty("Webdriver.edge.driver","C:\\Users\\sys\\eclipse-workspace\\Junitday1\\target\\msedgedriver.exe");
		 driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
   // @AfterClass
   // public static void quit() {
       // driver.quit();
  //  }
   @Before
   public void startTime() {
        start = System.currentTimeMillis();
   }
    @After
        public void endTime() {
          long end = System.currentTimeMillis();
        System.out.println("Time taken: " + (end - start));
  }
    // Method 1 - Pop up handle
    @Test
    public void method1() throws InterruptedException {
    	 //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // WebElement until = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='✕']")));
        // until.click();
        
          WebElement element = driver.findElement(By.xpath("//span[text()='✕']"));
          element.click();
           
    }
      //  Method 2 - Search
       @Test
    public void method2() throws InterruptedException {
        WebElement search = driver.findElement(By.xpath("(//input[@placeholder='Search for Products, Brands and More'])[1]"));
        search.sendKeys("realme mobile");
        search.sendKeys(Keys.ENTER);     
    }
    // 
    @Ignore
    @Test
    public void method3() {
    }

    //  Method 4 - Select mobile + Excel write
    @Test
    public void method4() throws IOException  {

        driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]")).click();
        WebElement mobileName = driver.findElement(By.xpath("//div[text()='P4 Lite 5G (Mosaic Blue, 128 GB)']"));
        String mobileName1 = mobileName.getText();
        System.out.println(mobileName);
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Mobile");
        sheet.createRow(0).createCell(0).setCellValue(mobileName1);
       FileOutputStream file = new FileOutputStream("junit.xlsx");
       workbook.write(file);
    }

      //  Method 5 - Screenshot
     @Test
      public void method5_screenshot() throws Exception {
    	 TakesScreenshot ts =(TakesScreenshot)driver;
	      File src = ts.getScreenshotAs(OutputType.FILE);
	      File dec = new File("C:\\Users\\sys\\eclipse-workspace\\Junitday1\\target\\drop.png");
	     FileUtils.copyFile(src, dec);

}
}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
