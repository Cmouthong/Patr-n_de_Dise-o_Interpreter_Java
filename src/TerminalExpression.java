public class TerminalExpression implements Expression {

    private String variable;
    private String operator;
    private Object value;

    public TerminalExpression(String variable, String operator, Object value) {
        this.variable = variable;
        this.operator = operator;
        this.value = value;
    }

    @Override
    public boolean interpret(Context context) {

        Object contextValue = context.getVariable(variable);

        if (contextValue == null) return false;

        switch (operator) {
            case "==":  return contextValue.equals(value);
            case "!=":  return !contextValue.equals(value);
            case ">":   return toDouble(contextValue) > toDouble(value);
            case "<":   return toDouble(contextValue) < toDouble(value);
            case ">=":  return toDouble(contextValue) >= toDouble(value);
            case "<=":  return toDouble(contextValue) <= toDouble(value);
            default:    return false;
        }
    }

    private double toDouble(Object val) {
        return ((Number) val).doubleValue();
    }
}
