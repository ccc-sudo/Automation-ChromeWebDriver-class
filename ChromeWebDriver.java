import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

public class ChromeWebDriver {
    ChromeWebDriver(String url) {
        //下载驱动
        WebDriverManager.chromedriver().setup();
        //添加配置
        ChromeOptions options = new ChromeOptions();
        //允许浏览器访问所有链接
        options.addArguments("--remote-allow-origins=*");
        //无头模式
        options.setPageLoadStrategy(PageLoadStrategy.NONE);
        //new 网页驱动对象
        driver = new ChromeDriver(options);
        driver.get(url);
        curWindow = driver.getWindowHandle();
        //设置隐式等待
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }
    //点击一个元素
    public void click(String element) {
        driver.findElement(By.cssSelector(element)).click();
    }
    //通过选择器点击一个超链接
    public void clickUrl(String element) {
        click(element);
        if(false == curWindow.equals(driver.getWindowHandle()) &&
                getWindowHandles().size() > 2) {
            close();
        }
        switchToWindow();
    }
    //通过选择器向元素输入
    public void send(String element, String message) {
        driver.findElement(By.cssSelector(element)).sendKeys(message);
    }
    //上传文件
    public void sendFile(String element, String filename) {
        driver.findElement(By.cssSelector(element)).sendKeys(filename);
    }
    //清空输入框内容
    public void clear(String element) {
        driver.findElement(By.cssSelector(element)).clear();
    }
    //获取指定元素的文本
    public String getText(String element) {
        return driver.findElement(By.cssSelector(element)).getText();
    }
    //获取当前页面标题
    public String getTitle() {
        return driver.getTitle();
    }
    //获取当前页的 url
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    //释放浏览器
    public void quit() {
        driver.quit();
    }
    //获取驱动起始窗口
    public String getWindowHandle() {
        return curWindow;
    }
    //获取所有窗口
    public Set<String> getWindowHandles() {
        return driver.getWindowHandles();
    }
    //切换页面
    public boolean switchToWindow() {
        Set<String> windowList = getWindowHandles();
        if(1 == windowList.size()) {
            driver.switchTo().window(curWindow);
            return true;
        }
        for(String w : windowList) {
            if(false == curWindow.equals(w)) {
                driver.switchTo().window(w);
            }
        }
        return true;
    }
    //关闭页面
    public void close() {
        if(false == curWindow.equals(driver.getWindowHandle())) {
            driver.close();
            switchToWindow();
        }
        else {
            quit();
        }
    }
    //截图
    public void screenshot(String filename) throws IOException {
        File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file,new File(filename));
    }
    //浏览器前进
    public void next() {
        driver.navigate().forward();
    }
    //浏览器后退
    public void prev() {
        driver.navigate().back();
    }
    //浏览器刷新
    public void refresh() {
        driver.navigate().refresh();
    }

    //弹窗确认
    void alertAccept() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
    //弹窗取消
    void alertDismiss() {
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }
    //向弹窗输入消息
    void alertSendKeys(String message) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(message);
    }

    private WebDriver driver;   //驱动
    private String curWindow;
}
