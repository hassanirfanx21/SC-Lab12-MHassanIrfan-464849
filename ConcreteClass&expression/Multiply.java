//Name : Muhammad Hassan Irfan
//464849
//BESE-14-A

package expressivo;

/** Immutable multiplication expression. */
public class Multiply implements Expression {

    private final Expression left;
    private final Expression right;

    // AF: left * right
    // RI: neither null
    // Safety: fields final, Expression immutable

    private void checkRep() {
        assert left != null;
        assert right != null;
    }

    public Multiply(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Multiply)) return false;
        Multiply that = (Multiply) obj;
        return this.left.equals(that.left) &&
               this.right.equals(that.right);
    }

    @Override
    public int hashCode() {
        return 37 * left.hashCode() + right.hashCode();
    }
}
