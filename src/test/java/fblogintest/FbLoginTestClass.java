package fblogintest;

import org.testng.annotations.Test;

import fbloginbase.FbLoginBaseClass;
import fbloginpage.FbLoginpageClass;
import utilities.ExcelUtils;

public class FbLoginTestClass extends FbLoginBaseClass {
	
	@Test
	public void verifyLogin() {
		
		FbLoginpageClass p1 = new FbLoginpageClass(driver);
		
		String xl="C:\\Users\\anton\\Desktop\\Luminar\\fblog.xlsx";
		String sheet="Sheet1";
		
		int rowCount=ExcelUtils.getRowCount(xl, sheet);
		
		for(int i=1;i<=rowCount;i++) {
			String username=ExcelUtils.getcellvalue(xl, sheet, i, 0);
			System.out.println("Username:"+username);
			
			String password=ExcelUtils.getcellvalue(xl, sheet, i, 1);
			System.out.println("Password:"+password);
			
			p1.setvalues(username, password);

			p1.clickbtn();
		}
		
	}
	
}
