package WorkingWithAssert;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class working_HardAssert {
	@Test
	public void HD() throws InterruptedException {
		String a="Vishakha";
		String b="Vishakha";
		String c="Verma";
		
		Assert.assertEquals(a,b);
		System.out.println(true);
		Assert.assertNotEquals(a, c);
		System.out.println("true");
		
		Assert.assertTrue(a.equals(b));
		Assert.assertFalse(a.equals(c));
		
	System.out.println(false);
	
	Object obj1=null;
	Object obj2=new Object();
	
	Assert.assertNull(obj1);
	Assert.assertNotNull(obj2);
	System.out.println("Assert null method");
		
		
		
	//	Thread.sleep(2000);
	}

}
