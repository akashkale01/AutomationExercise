//package tests;
//import utils.Excel_Utility;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//import java.io.IOException;
//
//public class LoginTest {
//
//	@Test(dataProvider = "loginData")
//	public void testLogin(String username, String password) {
//		System.out.println("Username: " + username + ", Password: " + password);
//		// Replace with actual login steps using Selenium
//	}
//	@DataProvider(name = "loginData")
//	public Object[][] getLoginData() throws IOException {
//		String path = System.getProperty("user.dir") + "/testdata/LoginData.xls";
////		Excel_Utility excel = new Excel_Utility(path, "Sheet1");
////		return excel.getAllData(2); // 2 = number of columns (username, password)
//	}
//}