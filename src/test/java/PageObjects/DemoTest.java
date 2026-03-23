//package PageObjects;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//public class DemoTest {
//
//	@Test
//	public void GoogleTitleCheck() {
//	    Assert.assertEquals("Google", "Google");
//	}
//	@Test
//	public void GoogleTitleCheckFail() {
//	    Assert.assertEquals("Google", "Wrong");
//	}
//}





package PageObjects;

import org.testng.Assert;

import org.testng.annotations.Test;



public class DemoTest {

    @Test(description = "1")
    public void GoogleTitleCheck() {
        Assert.assertEquals("Google", "Google");
    }

    @Test(description = "2")
    public void GoogleTitleCheckFail() {
        Assert.assertEquals("Google", "Wrong");
    }
}