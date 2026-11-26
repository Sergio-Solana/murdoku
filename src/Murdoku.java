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

        // Mostrar los números de las columnas
        System.out.print("  ");

        for (int columna = 0; columna < TAM; columna++) {
            System.out.print((columna + 1) + " ");
        }

        System.out.println();

        // Recorrer las filas del tablero
        for (int fila = 0; fila < TAM; fila++) {

            // Mostrar el número de la fila
            System.out.print((fila + 1) + " ");

            // Recorrer las columnas del tablero
            for (int columna = 0; columna < TAM; columna++) {

                // Obtener el color de la zona de la casilla
                String color = colorZona(zonas[fila][columna]);

                // Comprobar si hay un personaje en la casilla
                if (tablero[fila][columna] != '\0') {

                    System.out.print(color
                            + tablero[fila][columna]
                            + " " + "\u001B[0m");

                } else {

                    // Mostrar el elemento con el color de su zona
                    System.out.print(color
                            + simboloElemento(elementos[fila][columna])
                            + " " + "\u001B[0m");
                }
            }

            System.out.println();
        }
    }

    // Devuelve el color correspondiente a cada zona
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

    //Controlar la entrada de usuarios 
    
    public static void entradaUsuarios() {

    




    }



    
}
