//Name : Muhammad Hassan Irfan
//464849
//BESE-14-A

package expressivo;

/** Immutable numeric expression. */
public class Number implements Expression {

    private final double value;

    // Abstraction function: represents the non-negative number value
    // Rep invariant: value >= 0
    // Safety from rep exposure: value is primitive and final

    private void checkRep() {
        assert value >= 0;
    }

    public Number(double value) {
        this.value = value;
        checkRep();
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        if (value == (long) value) {
            return Long.toString((long) value);
        }
        return Double.toString(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Number)) return false;
        Number that = (Number) obj;
        return Double.compare(this.value, that.value) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
