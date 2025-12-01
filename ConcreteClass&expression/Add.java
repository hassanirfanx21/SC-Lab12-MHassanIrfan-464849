//Name : Muhammad Hassan Irfan
//464849
//BESE-14-A

package expressivo;

/** Immutable addition expression. */
public class Add implements Expression {

    private final Expression left;
    private final Expression right;

    // AF: represents left + right
    // RI: left != null, right != null
    // Safety: fields are final and Expression is immutable

    private void checkRep() {
        assert left != null;
        assert right != null;
    }

    public Add(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    public Expression getLeft() { return left; }
    public Expression getRight() { return right; }

    @Override
    public String toString() {
        return "(" + left.toString() + " + " + right.toString() + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Add)) return false;
        Add that = (Add) obj;
        return this.left.equals(that.left) &&
               this.right.equals(that.right);
    }

    @Override
    public int hashCode() {
        return 31 * left.hashCode() + right.hashCode();
    }
}
