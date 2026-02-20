package ScreenShotPackage;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

public class logininstascreenshot {
   /* package webDriverMethodsPackage1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

    public class instaloginscreenshot {

        public static void main(String[] args) {
            // TODO Auto-generated method stub
	/*	package webDriverMethodsPackage1;

		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.By;
		public class pendriveinstagram {

			public static void main(String[] args) {
				/*/
				/*package webDriversMethods;

				import org.openqa.selenium.By;
				import org.openqa.selenium.WebDriver;
				import org.openqa.selenium.chrome.ChromeDriver;

				public class Using_Xpath_Instagram {*/
					public static void main(String[]args) {
            try {
                WebDriver driver =new ChromeDriver();
                driver.manage().window().maximize();
                Thread.sleep(2000);
                driver.get("https://www.instagram.com/");
              //  Thread.sleep(2000);
                driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email' and contains(@class,'_aa4b _add6 _ac4d _ap35')]")).sendKeys("kpgc1998@yahoo.com");
                Thread.sleep(2000);
                driver.findElement(By.xpath("//input[@aria-label=\"Password\" and contains(@class,'_aa4b _add6 _ac4d _ap35')]")).sendKeys("iasGOPI.2024");
                Thread.sleep(2000);
                driver.findElement(By.xpath("//button[@type='submit' and contains(@class,' _aswp _aswr _aswu _asw_ _asx2')]")).click();
                Alert alertObj = driver.switchTo().alert();
                alertObj.accept();
                driver.findElement(By.xpath("//button[@role='button']")).click();
                Thread.sleep(2000);
                alertObj.dismiss();
Thread.sleep(2000);
                driver.findElement(By.xpath("//div[contains@class,'x1i10hfl xjqpnuy xc5r6h4 xqeqjp1 x1phubyo xdl72j9 x2lah0s x3ct3a4 xdj266r x14z9mp xat24cr x1lziwak x2lwn1j xeuugli x1hl2dhg xggy1nq x1ja2u2z x1t137rt x1q0g3np x1a2a7pz x6s0dn4 xjyslct x1ejq31n x18oe1m7 x1sy0etr xstzfhl x9f619 x1ypdohk x1f6kntn xl56j7k x17ydfre x2b8uid xlyipyv x87ps6o x14atkfc x5c86q x18br7mf x1i0vuye xl0gqc1 xr5sc7 xlal1re x14jxsvd xt0b8zv xjbqb8w xr9e8f9 x1e4oeot x1ui04y5 x6en5u8 x972fbf x10w94by x1qhh985 x14e42zd xt0psk2 xt7dq6l xexx8yu xyri2b x18d9i69 x1c1uobl x1n2onr6 x1n5bzlp']")).click();
/*							Thread.sleep(4000);
							driver.findElement(By.xpath("//div[contains (@class,'x1i10hfl xjqpnuy xc5r6h4 xqeqjp1 x1phubyo xdl72j9 x2lah0s x3ct3a4 xdj266r x14z9mp xat24cr x1lziwak x2lwn1j xeuugli x1hl2dhg xggy1nq x1ja2u2z x1t137rt x1q0g3np x1a2a7pz x6s0dn4 xjyslct x1ejq31n x18oe1m7 x1sy0etr xstzfhl x9f619 x1ypdohk x1f6kntn xl56j7k x17ydfre x2b8uid xlyipyv x87ps6o x14atkfc x5c86q x18br7mf x1i0vuye xl0gqc1 xr5sc7 xlal1re x14jxsvd xt0b8zv xjbqb8w xr9e8f9 x1e4oeot x1ui04y5 x6en5u8 x972fbf x10w94by x1qhh985 x14e42zd xt0psk2 xt7dq6l xexx8yu xyri2b x18d9i69 x1c1uobl x1n2onr6 x1n5bzlp')]")).click();
							Thread.sleep(4000);
							driver.findElement(By.xpath("(//div[contains(@class,'x9f619 x3nfvp2 xr9ek0c xjpr12u xo237n4 x6pnmvc x7nr27j x12dmmrz xz9dl7a xpdmqnj xsag5q8 x1g0dm76 x80pfx3 x159b3zp x1dn74xm xif99yt x172qv1o x4afuhf x1lhsz42 x10v4vz6 xdoji71 x1dejxi8 x9k3k5o x8st7rj x11hdxyr x1eunh74 x1wj20lx x1obq294 x5a5i1n xde0f50 x15x8krk')])[2]")).click();
							Thread.sleep(4000);
							driver.findElement(By.xpath("//input[contains(@class,'x1lugfcp x1hmx34t x1obq294 x5a5i1n xde0f50 x15x8krk x972fbf x10w94by x1qhh985 x14e42zd x9f619 x5n08af xl565be x5yr21d x1a2a7pz xyqdw3p xv54qhq xg8j3zb xf7dkkf x1yc453h xh8yej3 xhtitgo xs3hnx8 x1dbmdqj xoy4bel x7xwk5j')]")).sendKeys("nani");
							Thread.sleep(4000);*/
                TakesScreenshot screenshot=(TakesScreenshot)driver;
                File tempFile=screenshot.getScreenshotAs(OutputType.FILE);
                File srcFile=new File("./screenshot/instapic.png");
                FileHandler.copy(tempFile,srcFile);
            }
            catch(Exception e) {
                e.printStackTrace();
            }
        }
    }
