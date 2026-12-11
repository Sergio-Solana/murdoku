import java.util.Scanner;

public class Murdoku {

    static final int TAM = 7;

    // Identificadores de las zonas
    static final int PICNIC = 1;
    static final int JARDIN = 2;
    static final int ESTANQUE = 3;
    static final int CENADOR = 4;

    // Identificadores de los elementos
    static final int VACIO = 0;
    static final int SILLA = 1;
    static final int ALFOMBRA = 2;
    static final int ARBOL = 3;
    static final int FLORES = 4;
    static final int PIEDRA = 5;
    static final int MESA = 6;

    static Scanner teclado = new Scanner(System.in);

    // Tablero donde se colocan los personajes
    static char[][] tablero = new char[TAM][TAM];

    // Elementos fijos del escenario
    static int[][] elementos = {
            { 0, 1, 1, 0, 4, 0, 4 },
            { 3, 2, 2, 0, 0, 0, 4 },
            { 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 5, 0, 0, 3 },
            { 1, 0, 0, 0, 0, 0, 1 },
            { 0, 0, 0, 0, 0, 0, 1 },
            { 2, 2, 1, 0, 1, 6, 0 }
    };

    // Zona a la que pertenece cada casilla
    static int[][] zonas = {
            { 1, 1, 1, 1, 2, 2, 2 },
            { 1, 1, 1, 1, 2, 2, 2 },
            { 1, 1, 3, 3, 2, 2, 2 },
            { 1, 1, 3, 3, 3, 2, 2 },
            { 1, 1, 3, 3, 4, 4, 4 },
            { 1, 1, 1, 3, 4, 4, 4 },
            { 1, 1, 1, 1, 4, 4, 4 }
    };

    // Datos de los personajes
    static String[] nombres = {
            "Avery", "Bruno", "Christian",
            "Daphne", "Ethan", "Fabian", "Vicky"
    };

    static char[] letras = {
            'A', 'B', 'C', 'D', 'E', 'F', 'V'
    };

    // Indica qué personajes ya están colocados
    static boolean[] colocados = new boolean[7];

    public static void main(String[] args) {
        mostrarTablero();

    }

    // Devuelve el símbolo correspondiente a un elemento
    public static char simboloElemento(int elemento) {

        switch (elemento) {

            case SILLA:
                return 'S';

            case ALFOMBRA:
                return '=';

            case ARBOL:
                return 'T';

            case FLORES:
                return '*';

            case PIEDRA:
                return 'P';

            case MESA:
                return 'M';

            default:
                return '.';

        }

    }

    // Muestra el tablero con los elementos, personajes y zonas
    public static void mostrarTablero() {

        System.out.print("  ");

        for (int columna = 0; columna < TAM; columna++) {
            System.out.print((columna + 1) + " ");
        }

        System.out.println();

        for (int fila = 0; fila < TAM; fila++) {

            System.out.print((fila + 1) + " ");

            for (int columna = 0; columna < TAM; columna++) {

                String color = colorZona(zonas[fila][columna]);

                // Comprobar si hay un personaje en la casilla
                if (tablero[fila][columna] != '\0') {

                    System.out.print(color
                            + tablero[fila][columna]
                            + " " + "\u001B[0m");

                    // Comprobar si la casilla está vacía y descartada
                } else if (elementos[fila][columna] == VACIO
                        && casillaDescartada(fila, columna)) {

                    System.out.print(color
                            + "X " + "\u001B[0m");

                } else {

                    System.out.print(color
                            + simboloElemento(elementos[fila][columna])
                            + " " + "\u001B[0m");
                }
            }

            System.out.println();
        }
    }

    // Color correspondiente a cada zona
    public static String colorZona(int zona) {

        switch (zona) {

            case PICNIC:
                return "\u001B[103m";

            case JARDIN:
                return "\u001B[42m";

            case ESTANQUE:
                return "\u001B[44m";

            case CENADOR:
                return "\u001B[45m";

            default:
                return "\u001B[0m";
        }
    }

    // Lee un número entero y comprueba que la entrada sea válida
    public static int leerEntero() {

        String entrada;
        boolean valido;

        do {
            entrada = teclado.next();
            valido = true;

            for (int i = 0; i < entrada.length(); i++) {

                if (entrada.charAt(i) < '0' || entrada.charAt(i) > '9') {
                    valido = false;
                }
            }
            if (!valido) {
                System.out.println("Error. Introduce un número entero positivo o cero");
            }

        } while (!valido);

        return Integer.parseInt(entrada);
    }

    // Lee la letra del personaje introducida por el usuario
    public static char leerPersonaje() {

        String entrada = teclado.next();

        while (entrada.length() != 1) {

            System.out.println("Error. Introduce una sola letra.");

            entrada = teclado.next();
        }

        return entrada.toUpperCase().charAt(0);
    }

    // Comprueba si una casilla está descartada
    public static boolean casillaDescartada(int fila, int columna) {

        for (int i = 0; i < TAM; i++) {

            if (tablero[fila][i] != '\0') {
                return true;
            }
        }

        for (int i = 0; i < TAM; i++) {

            if (tablero[i][columna] != '\0') {
                return true;
            }
        }

        return false;
    }

    // Muestra los personajes que todavía no están colocados
    public static void mostrarPersonajesPendientes() {

        System.out.println("Personajes pendientes:");

        for (int i = 0; i < nombres.length; i++) {

            if (!colocados[i]) {

                System.out.println(letras[i] + " - " + nombres[i]);
            }
        }
    }

    // Muestra las opciones del menú del juego
    public static void mostrarMenu() {

        System.out.println();
        System.out.println("========== MENÚ MURDOKU ==========");
        System.out.println("1. Colocar personaje");
        System.out.println("2. Eliminar personaje");
        System.out.println("3. Resolver el caso");
        System.out.println("==================================");
        System.out.print("Selecciona una opción: ");
    }

    // Elimina un personaje del tablero
    public static void eliminarPersonaje() {

        System.out.print("Introduce la letra del personaje que quieres eliminar: ");
        char letra = leerPersonaje();

        for (int fila = 0; fila < TAM; fila++) {

            for (int columna = 0; columna < TAM; columna++) {

                if (tablero[fila][columna] == letra) {

                    tablero[fila][columna] = '\0';

                    for (int i = 0; i < letras.length; i++) {

                        if (letras[i] == letra) {
                            colocados[i] = false;
                        }
                    }

                    System.out.println("Personaje eliminado correctamente.");
                    return;
                }
            }
        }

        System.out.println("Error. El personaje no está colocado o no existe.");
    }

    // Coloca un personaje en el tablero
    public static void colocarPersonaje() {

        System.out.print("Introduce la letra del personaje: ");
        char letra = leerPersonaje();

        System.out.print("Introduce la fila (1-7): ");
        int fila = leerEntero() - 1;

        System.out.print("Introduce la columna (1-7): ");
        int columna = leerEntero() - 1;

        if (validarMovimiento(letra, fila, columna)) {

            // Colocar el personaje en el tablero
            tablero[fila][columna] = letra;

            // Actualizar el array de personajes colocados
            for (int i = 0; i < letras.length; i++) {

                if (letras[i] == letra) {
                    colocados[i] = true;
                }
            }

            System.out.println("Personaje colocado correctamente.");
        }
    }
    // Método provisional hasta incorporar la parte del compañero
public static boolean validarMovimiento(char letra, int fila, int columna) {

    return false;
}
}
