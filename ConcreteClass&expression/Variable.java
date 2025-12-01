//Name : Muhammad Hassan Irfan
//464849
//BESE-14-A

package expressivo;

/** Immutable variable expression. */
public class Variable implements Expression {

    private final String name;

    // AF: represents the variable named 'name'
    // RI: name must be nonempty and letters only
    // Safety: String is immutable, object is final

    private void checkRep() {
        assert name.matches("[A-Za-z]+");
    }

    public Variable(String name) {
        this.name = name;
        checkRep();
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Variable)) return false;
        Variable that = (Variable) obj;
        return this.name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
