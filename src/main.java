import java.util.Scanner;

public class main {
    public static void main(String[] args) {
           /*
         ============================================================
         OBJETIVO DEL PROGRAMA
         ============================================================
         Practicar:
         1) Tipos primitivos en Java (int, long, float, double, char, boolean)
         2) Diferencia entre conversión implícita (automática) y explícita (casting)
         3) Efectos: truncamiento, redondeo y pérdida de precisión
         4) Lectura por teclado y conversiones típicas
        */

        Scanner sc = new Scanner(System.in);

        System.out.println("=== DEMO: TIPOS DE DATOS Y CASTEO EN JAVA ===\n");

        // ------------------------------------------------------------
        // 1) TIPOS ENTEROS: byte, short, int, long
        // ------------------------------------------------------------
        // int es el entero "por defecto" (4 bytes).
        int edad = 18;

        // long es un entero grande (8 bytes). Para literales long, conviene usar sufijo L.
        long poblacion = 47_000_000L; // El guion bajo _ es solo para legibilidad.

        System.out.println("[1] ENTEROS");
        System.out.println("edad (int) = " + edad);
        System.out.println("poblacion (long) = " + poblacion);
        System.out.println();

        // ------------------------------------------------------------
        // 2) DECIMALES: float y double
        // ------------------------------------------------------------
        // double es el decimal por defecto (8 bytes). float tiene 4 bytes.
        // IMPORTANTE: un literal decimal como 1.23 ES double por defecto.
        // Por eso, para float se usa sufijo f.
        float temperatura = 36.5f;
        double precio = 19.99; // es double automáticamente

        System.out.println("[2] DECIMALES");
        System.out.println("temperatura (float) = " + temperatura);
        System.out.println("precio (double) = " + precio);
        System.out.println();

        // ------------------------------------------------------------
        // 3) char y boolean
        // ------------------------------------------------------------
        // char ocupa 2 bytes (UTF-16). Guarda un único carácter.
        char inicial = 'J';

        // boolean guarda true/false.
        boolean mayorDeEdad = (edad >= 18);

        System.out.println("[3] CHAR Y BOOLEAN");
        System.out.println("inicial (char) = " + inicial);
        System.out.println("mayorDeEdad (boolean) = " + mayorDeEdad);
        System.out.println();

        // ------------------------------------------------------------
        // 4) CONVERSIÓN IMPLÍCITA (WIDENING): de menor a mayor "capacidad"
        // ------------------------------------------------------------
        // Esto NO necesita casting porque no suele perder información.
        // Ejemplo típico: int -> double
        int a = 7;
        double aComoDouble = a; // conversión automática: 7 -> 7.0

        System.out.println("[4] CONVERSIÓN IMPLÍCITA (AUTOMÁTICA)");
        System.out.println("a (int) = " + a);
        System.out.println("aComoDouble (double) = " + aComoDouble);
        System.out.println("Explicación: int -> double es seguro (más bits y más rango).");
        System.out.println();

        // ------------------------------------------------------------
        // 5) CONVERSIÓN EXPLÍCITA (NARROWING): de mayor a menor "capacidad"
        // ------------------------------------------------------------
        // Esto SÍ necesita casting porque puede perder información.
        double d1 = 1.2221;
        int d1ComoInt = (int) d1; // TRUNCA: se queda con la parte entera (no redondea)

        System.out.println("[5] CASTING EXPLÍCITO (CON PÉRDIDA POTENCIAL)");
        System.out.println("d1 (double) = " + d1);
        System.out.println("d1ComoInt (int) = " + d1ComoInt);
        System.out.println("Explicación: (int) trunca -> 1.2221 pasa a 1 (NO redondea).");
        System.out.println();

        // Otro ejemplo de pérdida: número grande en double a int.
        double dGrande = 3_000_000_000.0; // 3 mil millones (supera el máximo de int)
        int dGrandeAInt = (int) dGrande;  // aquí hay desbordamiento / valor inesperado

        System.out.println("[5b] EJEMPLO DE RIESGO: DESBORDAMIENTO");
        System.out.println("dGrande (double) = " + dGrande);
        System.out.println("dGrandeAInt (int) = " + dGrandeAInt);
        System.out.println("Explicación: int tiene límite (~2.147 millones). Puede salir un valor raro.");
        System.out.println();

        // ------------------------------------------------------------
        // 6) TRUNCAR vs REDONDEAR A 1 DECIMAL (con double)
        // ------------------------------------------------------------
        double x = 1.267;

        // Truncar a 1 decimal: corta sin redondear (1.267 -> 1.2)
        double truncado1Decimal = Math.floor(x * 10) / 10.0;

        // Redondear a 1 decimal: redondeo matemático (1.267 -> 1.3)
        double redondeado1Decimal = Math.round(x * 10) / 10.0;

        System.out.println("[6] TRUNCAR VS REDONDEAR (A 1 DECIMAL)");
        System.out.println("x = " + x);
        System.out.println("truncado1Decimal = " + truncado1Decimal);
        System.out.println("redondeado1Decimal = " + redondeado1Decimal);
        System.out.println();

        // ------------------------------------------------------------
        // 7) PROBLEMA CLÁSICO DE DECIMALES EN BINARIO
        // ------------------------------------------------------------
        double p = 0.1;
        double q = 0.2;
        double suma = p + q;

        System.out.println("[7] PRECISIÓN EN DOUBLE (IEEE 754)");
        System.out.println("0.1 + 0.2 = " + suma);
        System.out.println("¿Es exactamente 0.3? -> " + (suma == 0.3));
        System.out.println("Explicación: algunos decimales no se representan exactamente en binario.");
        System.out.println();

        // ------------------------------------------------------------
        // 8) ENTRADA POR TECLADO + CASTEO Y CONVERSIONES
        // ------------------------------------------------------------
        System.out.println("[8] ENTRADA POR TECLADO");
        System.out.print("Introduce tu edad (entero): ");

        if (!sc.hasNextInt()) {
            System.out.println("Error: no has introducido un entero. Fin del programa.");
            sc.close();
            return;
        }

        int edadUsuario = sc.nextInt();

        // Convertimos la edad a double (implícito) para calcular medias o porcentajes
        double edadUsuarioDouble = edadUsuario;

        // Ejemplo: calcular la mitad (si lo haces con int, se trunca)
        int mitadEntera = edadUsuario / 2;       // división entera (trunca)
        double mitadReal = edadUsuario / 2.0;    // división real

        System.out.println("\nHas introducido: " + edadUsuario);
        System.out.println("edadUsuarioDouble (double) = " + edadUsuarioDouble);
        System.out.println("mitadEntera (int) = " + mitadEntera + "  -> (trunca si es impar)");
        System.out.println("mitadReal (double) = " + mitadReal + "   -> (mantiene decimales)");
        System.out.println();

        // ------------------------------------------------------------
        // 9) MINI-RETO: CASTEAR PARA CONSEGUIR UNA DIVISIÓN CON DECIMALES
        // ------------------------------------------------------------
        // Si ambos son int, la división es entera. Solución: convertir uno a double.
        int n1 = 5;
        int n2 = 2;

        double divisionCorrecta = (double) n1 / n2; // forzamos a double para no truncar

        System.out.println("[9] DIVISIÓN ENTERA VS DIVISIÓN REAL");
        System.out.println("n1 = " + n1 + ", n2 = " + n2);
        System.out.println("n1 / n2 (int/int) = " + (n1 / n2));
        System.out.println("(double)n1 / n2 = " + divisionCorrecta);
        System.out.println("Explicación: si hay un double en la operación, el resultado es decimal.");
        System.out.println();

        System.out.println("=== FIN DE LA DEMO ===");
        sc.close();
    }
}
