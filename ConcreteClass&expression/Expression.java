//Name : Muhammad Hassan Irfan
//464849
//BESE-14-A

package expressivo;

/**
 * An immutable data type representing arithmetic expressions made of:
 *   - numbers (non-negative integers or floating-point)
 *   - variables (nonempty case-sensitive alphabetic strings)
 *   - binary operators + and *
 *
 * Datatype definition (recursive):
 *
 * Expression = Number(value: double)
 *            | Variable(name: String)
 *            | Add(left: Expression, right: Expression)
 *            | Multiply(left: Expression, right: Expression)
 *
 * All concrete syntax (parentheses, whitespace) is removed in AST.
 *
 * Safety: Expression is immutable. All variants store private final fields.
 */
public interface Expression {

    /** Parse not implemented for task 1. */
    public static Expression parse(String input) {
        throw new RuntimeException("Expression.parse() not implemented in Task 1");
    }

    /**
     * @return a valid expression string representing this AST.
     *         Must satisfy: Expression.parse(this.toString()).equals(this)
     */
    @Override String toString();

    /**
     * Structural equality:
     * - same variant (Number, Variable, Add, Multiply)
     * - same fields recursively
     * - numbers equal if mathematically equal (1 == 1.0 == 1.000)
     */
    @Override boolean equals(Object obj);

    /**
     * hashCode must be consistent with equals.
     */
    @Override int hashCode();
}
