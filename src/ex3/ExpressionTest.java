package ex3;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ExpressionTest {

    @Test
    public void testConstant() {
        Expression e = new ConstantExpression(-43);
        assertEquals(-43, e.evaluate());
    }

    @Test
    public void testAddition() {
        Expression e = new AddExpression(new ConstantExpression(100), new ConstantExpression(-100));
        assertEquals(0, e.evaluate());
    }

    @Test
    public void testSubtraction() {
        Expression e = new SubtractExpression(new ConstantExpression(100), new ConstantExpression(-100));
        assertEquals(200, e.evaluate());
    }

    @Test
    public void testMultiplication() {
        Expression e = new MultiplyExpression(new ConstantExpression(100), new ConstantExpression(-100));
        assertEquals(-10000, e.evaluate());
    }

    @Test
    public void testDivision() {
        Expression e = new DivideExpression(new ConstantExpression(100), new ConstantExpression(-100));
        assertEquals(-1, e.evaluate());
    }

    @Test
    public void testComplexExpression() {
        // 1+2-3*4/5
        Expression e = new SubtractExpression(
                new AddExpression(new ConstantExpression(1), new ConstantExpression(2)),
                new DivideExpression(
                        new MultiplyExpression(new ConstantExpression(3), new ConstantExpression(4)),
                        new ConstantExpression(5)
                )
        );
        assertEquals(1, e.evaluate());
    }
}
