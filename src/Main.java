import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // ── CASO 1: ADMIN activo, menor de edad ──────────────────
        Map<String, Object> datos1 = new HashMap<>();
        datos1.put("rol",    "ADMIN");
        datos1.put("activo", true);
        datos1.put("edad",   17);

        // ── CASO 2: no es ADMIN, mayor de edad ───────────────────
        Map<String, Object> datos2 = new HashMap<>();
        datos2.put("rol",    "USER");
        datos2.put("activo", true);
        datos2.put("edad",   25);

        // ── CASO 3: no es ADMIN, menor de edad ───────────────────
        Map<String, Object> datos3 = new HashMap<>();
        datos3.put("rol",    "USER");
        datos3.put("activo", false);
        datos3.put("edad",   15);

        // ── Construir el AST: (rol=="ADMIN" AND activo==true) OR (edad>18) ──
        Expression regla = buildRule();

        // ── Evaluar los tres casos ────────────────────────────────
        System.out.println("Regla: (rol==\"ADMIN\" AND activo==true) OR (edad > 18)");
        System.out.println("─────────────────────────────────────────────────────");

        evaluar("Caso 1 | ADMIN activo, edad 17", regla, datos1);
        evaluar("Caso 2 | USER,        edad 25", regla, datos2);
        evaluar("Caso 3 | USER inactivo, edad 15", regla, datos3);
    }

    // Construye el árbol de expresión una sola vez
    private static Expression buildRule() {

        Expression esAdmin = new TerminalExpression("rol",    "==", "ADMIN");
        Expression estaActivo = new TerminalExpression("activo", "==", true);
        Expression esMayorDeEdad = new TerminalExpression("edad",   ">",  18);

        Expression condicionAdmin = new AndExpression(esAdmin, estaActivo);

        return new OrExpression(condicionAdmin, esMayorDeEdad);
    }

    private static void evaluar(String label, Expression regla, Map<String, Object> datos) {
        Context ctx = new Context(datos);
        boolean resultado = regla.interpret(ctx);
        System.out.println(label + "  →  ¿Acceso? " + (resultado ? "✅ SÍ" : "❌ NO"));
    }
}