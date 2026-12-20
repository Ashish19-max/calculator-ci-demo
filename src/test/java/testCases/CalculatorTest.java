package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Calculator;

public class CalculatorTest  {
	 Calculator calculator = new Calculator();

	    @Test
	    public void verifyAddition() {
	        Assert.assertEquals(
	            calculator.add(10, 20), 30
	        );
	    }

	    @Test
	    public void verifySubtraction() {
	        Assert.assertEquals(
	            calculator.subtract(20, 10), 10
	        );
	    }

	    @Test
	    public void verifyMultiplication() {
	        Assert.assertEquals(
	            calculator.multiply(5, 4), 20
	        );
	    }

	    @Test
	    public void verifyDivision() {
	        Assert.assertEquals(
	            calculator.divide(20, 5), 4
	        );
	    }

	    @Test(expectedExceptions = IllegalArgumentException.class)
	    public void verifyDivisionByZero() {
	        calculator.divide(10, 0);
	    }
}
