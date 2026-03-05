import java.util.Map;

public class Context {
    private Map<String, Object> variables;

    public Context(Map<String, Object> variables) {
        this.variables = variables;
    }

    public Object getVariable(String name) {
        return variables.get(name);
    }
}
