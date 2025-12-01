//Name : Muhammad Hassan Irfan
//464849
//BESE-14-A


package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;

public class ExpressionTest {

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false;
    }

    @Test
    public void testNumberToString() {
        Expression n = new Number(5);
        assertEquals("5", n.toString());
    }

    @Test
    public void testVariableToString() {
        Expression x = new Variable("x");
        assertEquals("x", x.toString());
    }

    @Test
    public void testAddToString() {
        Expression e = new Add(new Number(1), new Variable("x"));
        assertEquals("(1 + x)", e.toString());
    }

    @Test
    public void testMultiplyToString() {
        Expression e = new Multiply(new Number(2), new Number(3));
        assertEquals("(2 * 3)", e.toString());
    }

    @Test
    public void testStructuralEquality() {
        assertEquals(
            new Add(new Number(1), new Variable("x")),
            new Add(new Number(1), new Variable("x"))
        );
    }

    @Test
    public void testInequalityDifferentStructure() {
        assertNotEquals(
            new Add(new Number(1), new Variable("x")),
            new Add(new Variable("x"), new Number(1))
        );
    }

    @Test
    public void testHashCodeConsistency() {
        Expression e1 = new Multiply(new Number(2), new Variable("y"));
        Expression e2 = new Multiply(new Number(2), new Variable("y"));
        assertEquals(e1.hashCode(), e2.hashCode());
    }
}
