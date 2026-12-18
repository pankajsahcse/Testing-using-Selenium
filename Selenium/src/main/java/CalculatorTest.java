import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

	@Test(priority = 1)
	public void addition() {
		int result = 10 + 20;

		Assert.assertEquals(result, 30);
	}

	@Test(priority = 2)
	public void subtraction() {
		int result = 20 - 10;

		Assert.assertEquals(result, 10);
	}

	@Test(priority = 3)
	public void multiplication() {
		int result = 10 * 5;

		Assert.assertEquals(result, 60);
	}
}

/*
 * PASSED: CalculatorTest.addition 
 * PASSED: CalculatorTest.subtraction 
 * FAILED:CalculatorTest.multiplication java.lang.AssertionError: expected [60] but found [50]
 * 
 * =============================================== Default test Tests run: 3,
 * Failures: 1, Skips: 0 ===============================================
 * 
 * 
 * =============================================== Default suite Total tests
 * run: 3, Passes: 2, Failures: 1, Skips: 0
 * ===============================================
 */