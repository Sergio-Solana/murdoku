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

        public static void main(String[] args) {
                inicializarTablero();

        public static void main(String[] args) {
                mostrarTablero();
                boolean terminado = false;
                while (!terminado) {
                        mostrarTablero();
                        System.out.println();
                        mostrarPendientes();
                        mostrarMenu();
                        System.out.print("Elige una opcion (0-4): ");
                        String op = teclado.next();

                        if (op.equals("1")) {
                                mostrarPistasPendientes();
                                char letra = leerLetra("Letra del personaje (A, B, C, D, E, F o V): ");
                                if (letra != ' ') {
                                        int fila = leerNumero("Fila (1-7): ");
                                        if (fila != -1) {
                                                int columna = leerNumero("Columna (1-7): ");
                                                if (columna != -1) {
                                                        colocar(letra, fila, columna);
                                                }
                                        }
                                }
                        } else if (op.equals("2")) {
                                char letra = leerLetra("Letra del personaje a quitar: ");
                                if (letra != ' ') {
                                        quitar(letra);
                                }
                        } else if (op.equals("3")) {
                                terminado = resolverCaso();
                        } else if (op.equals("4")) {
                                pistas();
                        } else if (op.equals("0")) {
                                System.out.println("Has salido de la partida.");
                                terminado = true;
                        } else {
                                System.out.println("Opcion no valida. Escribe un numero del 0 al 4.");
                        }
                }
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

        // Comprueba si una casilla puede ser ocupada
        public static boolean esTransitable(int fila, int columna) {

<<<<<<< HEAD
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
        }=======

        int elemento = elementos[fila][columna];

        return elemento==VACIO||elemento==SILLA||elemento==ALFOMBRA;

        }

        /* Pistas de los distintos personajes */

        public static void pistas() {

                // Reinicio de colores
                String RESET = "\u001B[0m";
                String NEGRO_TEXTO = "\u001B[30m";
                String BLANCO = "\u001B[97m";

                String F_ROJO = "\u001B[41m";
                String F_VERDE = "\u001B[42m";
                String F_AMARILLO = "\u001B[43m";
                String F_AZUL = "\u001B[44m";
                String F_MORADO = "\u001B[45m";
                String F_CYAN = "\u001B[46m";
                String F_GRIS = "\u001B[100m";

                // Combinación de texto negro + fondo para las líneas con texto
                String ROJO = NEGRO_TEXTO + F_ROJO;
                String VERDE = NEGRO_TEXTO + F_VERDE;
                String AMARILLO = NEGRO_TEXTO + F_AMARILLO;
                String AZUL = NEGRO_TEXTO + F_AZUL;
                String MORADO = NEGRO_TEXTO + F_MORADO;
                String CYAN = NEGRO_TEXTO + F_CYAN;
                String GRIS = NEGRO_TEXTO + F_GRIS;

                // TITULO
                System.out.println("\n");
                System.out.println(BLANCO + "============================== PISTAS =============================="
                                + RESET);
                System.out.println();

                // PRIMERA FILA

                System.out.println(
                                F_ROJO + "                      " + RESET + " " +
                                                F_VERDE + "                      " + RESET + " " +
                                                F_AMARILLO + "                      " + RESET);

                System.out.println(
                                ROJO + "      AVERY (A)       " + RESET + " " +
                                                VERDE + "      BRUNO (B)       " + RESET + " " +
                                                AMARILLO + "    CHRISTIAN (C)     " + RESET);

                System.out.println(
                                ROJO + "                      " + RESET + " " +
                                                VERDE + "                      " + RESET + " " +
                                                AMARILLO + "                      " + RESET);

                System.out.println(
                                ROJO + "     Estaba sobre     " + RESET + " " +
                                                VERDE + "    Estaba sentado    " + RESET + " " +
                                                AMARILLO + "     Estaba en la     " + RESET);

                System.out.println(
                                ROJO + "     una alfombra     " + RESET + " " +
                                                VERDE + "     en una silla     " + RESET + " " +
                                                AMARILLO + "    Zona de picnic    " + RESET);

                System.out.println(
                                ROJO + "                      " + RESET + " " +
                                                VERDE + "     el Cenador       " + RESET + " " +
                                                AMARILLO + "                      " + RESET);

                System.out.println(
                                F_ROJO + "                      " + RESET + " " +
                                                F_VERDE + "                      " + RESET + " " +
                                                F_AMARILLO + "                      " + RESET);

                // SEGUNDA FILA

                System.out.println();

                System.out.println(
                                F_AZUL + "                      " + RESET + " " +
                                                F_MORADO + "                      " + RESET + " " +
                                                F_CYAN + "                      " + RESET);

                System.out.println(
                                AZUL + "      DAPHNE (D)      " + RESET + " " +
                                                MORADO + "       ETHAN (E)      " + RESET + " " +
                                                CYAN + "      FABIAN (F)      " + RESET);

                System.out.println(
                                AZUL + "                      " + RESET + " " +
                                                MORADO + "                      " + RESET + " " +
                                                CYAN + "                      " + RESET);

                System.out.println(
                                AZUL + "    Estaba junto a    " + RESET + " " +
                                                MORADO + "    Estaba sentado    " + RESET + " " +
                                                CYAN + "     Estaba en el     " + RESET);

                System.out.println(
                                AZUL + "     unas flores      " + RESET + " " +
                                                MORADO + "     en una silla     " + RESET + " " +
                                                CYAN + "      Estanque        " + RESET);

                System.out.println(
                                AZUL + "   y junto a un árbol " + RESET + " " +
                                                MORADO + "                      " + RESET + " " +
                                                CYAN + "    Norte de Ethan    " + RESET);

                System.out.println(
                                F_AZUL + "                      " + RESET + " " +
                                                F_MORADO + "                      " + RESET + " " +
                                                F_CYAN + "                      " + RESET);

                // VICKY: VICTIMA CENTRADA

                System.out.println("\n\n");

                System.out.println(
                                "                      " +
                                                F_GRIS + "                      " + RESET);

                System.out.println(
                                "                      " +
                                                GRIS + "       VICKY (V)      " + RESET);

                System.out.println(
                                "                      " +
                                                GRIS + "                      " + RESET);

                System.out.println(
                                "                      " +
                                                GRIS + "    Era la víctima    " + RESET);

                System.out.println(
                                "                      " +
                                                GRIS + "     Estaba sola      " + RESET);

                System.out.println(
                                "                      " +
                                                GRIS + "   con el asesino     " + RESET);

                System.out.println(
                                "                      " +
                                                F_GRIS + "                      " + RESET);

                System.out.println();
        }

        // Deja todas las casillas del tablero vacias (' ').
        public static void inicializarTablero() {
                for (int f = 0; f < TAM; f++) {
                        for (int c = 0; c < TAM; c++) {
                                tablero[f][c] = ' ';
                        }
                }
        }

        // Devuelve el indice del personaje en el array letras, o -1 si no existe
        public static int buscarPersonaje(char letra) {
                letra = Character.toUpperCase(letra);
                for (int i = 0; i < letras.length; i++) {
                        if (letras[i] == letra) {
                                return i;
                        }
                }
                return -1;
        }

        // Comprueba que fila y columna (indices 0-6) estan dentro del tablero
        public static boolean coordenadasValidas(int fila, int columna) {
                return fila >= 0 && fila < TAM && columna >= 0 && columna < TAM;
        }

        // True si no hay ningun personaje en la fila
        public static boolean filaLibre(int fila) {
                for (int c = 0; c < TAM; c++) {
                        if (tablero[fila][c] != ' ') {
                                return false;
                        }
                }
                return true;
        }

        // True si no hay ningun personaje en la columna
        public static boolean columnaLibre(int columna) {
                for (int f = 0; f < TAM; f++) {
                        if (tablero[f][columna] != ' ') {
                                return false;
                        }
                }
                return true;
        }

        // True si arriba, abajo, izquierda o derecha hay ese elemento
        // y esa casilla esta en la misma zona (sin diagonales)
        public static boolean elementoAdyacente(int fila, int columna, int elemento) {
                int[] df = { -1, 1, 0, 0 };
                int[] dc = { 0, 0, -1, 1 };

                for (int i = 0; i < 4; i++) {
                        int nf = fila + df[i];
                        int nc = columna + dc[i];

                        if (coordenadasValidas(nf, nc)
                                        && elementos[nf][nc] == elemento
                                        && zonas[nf][nc] == zonas[fila][columna]) {
                                return true;
                        }
                }
                return false;
        }

        // Busca donde esta colocado un personaje. Devuelve {fila, columna}
        // o null si no esta en el tablero. (Metodo auxiliar)
        public static int[] buscarPosicion(char letra) {
                for (int f = 0; f < TAM; f++) {
                        for (int c = 0; c < TAM; c++) {
                                if (tablero[f][c] == letra) {
                                        return new int[] { f, c };
                                }
                        }
                }
                return null;
        }

        // Fabian debe estar al norte de Ethan (fila menor).
        public static boolean comprobarFabianEthan(char letra, int fila) {
                int iEthan = buscarPersonaje('E');
                int iFabian = buscarPersonaje('F');

                if (letra == 'F' && colocados[iEthan]) {
                        int[] posEthan = buscarPosicion('E');
                        return fila < posEthan[0];
                }
                if (letra == 'E' && colocados[iFabian]) {
                        int[] posFabian = buscarPosicion('F');
                        return posFabian[0] < fila;
                }
                return true;
        }

        // Valida la pista individual del personaje en la casilla (fila, columna)
        public static boolean comprobarPista(char letra, int fila, int columna) {
                switch (letra) {

                        case 'A':
                                return elementos[fila][columna] == ALFOMBRA;

                        case 'B':
                                return elementos[fila][columna] == SILLA
                                                && zonas[fila][columna] == CENADOR;

                        case 'C':
                                return zonas[fila][columna] == PICNIC;

                        case 'D':
                                return elementoAdyacente(fila, columna, FLORES)
                                                && elementoAdyacente(fila, columna, ARBOL);

                        case 'E':
                                return elementos[fila][columna] == SILLA
                                                && comprobarFabianEthan('E', fila);

                        case 'F':
                                return zonas[fila][columna] == ESTANQUE
                                                && comprobarFabianEthan('F', fila);

                        case 'V':
                                // La pista de Vicky se comprueba al final, en resolverCaso()
                                return true;

                        default:
                                return false;
                }
        }

        // Reune todas las validaciones. Recibe las coordenadas del usuario (1-7).
        // Devuelve null si el movimiento es valido o un texto con el motivo.
        public static String validarMovimiento(char letra, int fila, int columna) {

                int indice = buscarPersonaje(letra);
                if (indice == -1) {
                        return "Ese personaje no existe.";
                }
                letra = letras[indice];

                if (colocados[indice]) {
                        return nombres[indice] + " ya esta colocado.";
                }

                // Pasar de coordenadas 1-7 a indices 0-6
                int f = fila - 1;
                int c = columna - 1;

                if (!coordenadasValidas(f, c)) {
                        return "Coordenadas fuera del tablero (deben estar entre 1 y 7).";
                }
                if (!esTransitable(f, c)) {
                        return "La casilla no es transitable.";
                }
                if (tablero[f][c] != ' ') {
                        return "La casilla ya esta ocupada por otro personaje.";
                }
                if (!filaLibre(f)) {
                        return "Ya hay otro personaje en esa fila.";
                }
                if (!columnaLibre(c)) {
                        return "Ya hay otro personaje en esa columna.";
                }
                if (!comprobarPista(letra, f, c)) {
                        return "No se cumple la pista de " + nombres[indice] + ".";
                }

                return null; // todo correcto
        }

        // True si los siete personajes estan colocados
        public static boolean todosColocados() {
                for (int i = 0; i < colocados.length; i++) {
                        if (!colocados[i]) {
                                return false;
                        }
                }
                return true;
        }

        // Devuelve la letra del asesino: el unico personaje (aparte de Vicky)
        // que esta en la misma zona que ella. Si no hay exactamente uno, ' '.
        public static char identificarAsesino() {
                int[] posVicky = buscarPosicion('V');
                if (posVicky == null) {
                        return ' ';
                }

                int zonaVicky = zonas[posVicky[0]][posVicky[1]];
                int cuantos = 0;
                char asesino = ' ';

                for (int i = 0; i < letras.length; i++) {
                        if (letras[i] != 'V' && colocados[i]) {
                                int[] pos = buscarPosicion(letras[i]);
                                if (zonas[pos[0]][pos[1]] == zonaVicky) {
                                        cuantos++;
                                        asesino = letras[i];
                                }
                        }
                }

                if (cuantos == 1) {
                        return asesino;
                }
                return ' ';
        }

        // Comprueba la solucion final. Devuelve true si el caso esta resuelto.
        public static boolean resolverCaso() {

                if (!todosColocados()) {
                        System.out.println("Aun faltan personajes por colocar.");
                        return false;
                }

                for (int i = 0; i < letras.length; i++) {
                        int[] pos = buscarPosicion(letras[i]);
                        if (!comprobarPista(letras[i], pos[0], pos[1])) {
                                System.out.println("No se cumple la pista de " + nombres[i] + ".");
                                return false;
                        }
                }

                char asesino = identificarAsesino();
                if (asesino == ' ') {
                        System.out.println("Vicky no esta sola con exactamente otro personaje.");
                        return false;
                }

                System.out.println("CASO RESUELTO. El asesino es "
                                + nombres[buscarPersonaje(asesino)] + ".");
                return true;
        }

        // ===================== INTERFAZ (menu, tablero y entradas)
        // =====================

        public static void mostrarTablero() {
                System.out.println();
                System.out.println("   1 2 3 4 5 6 7");
                for (int f = 0; f < TAM; f++) {
                        System.out.print((f + 1) + "  ");
                        for (int c = 0; c < TAM; c++) {
                                char simbolo;
                                if (tablero[f][c] != ' ') {
                                        simbolo = tablero[f][c];
                                } else if (elementos[f][c] != VACIO) {
                                        simbolo = simboloElemento(elementos[f][c]);
                                } else if (!filaLibre(f) || !columnaLibre(c)) {
                                        simbolo = 'X';
                                } else {
                                        simbolo = '.';
                                }
                                System.out.print(simbolo + " ");
                        }
                        System.out.println();
                }
        }

        // Muestra los personajes que todavia no se han colocado
        public static void mostrarPendientes() {
                System.out.print("Personajes sin colocar: ");
                boolean alguno = false;
                for (int i = 0; i < letras.length; i++) {
                        if (!colocados[i]) {
                                System.out.print(nombres[i] + " (" + letras[i] + ")  ");
                                alguno = true;
                        }
                }
                if (!alguno) {
                        System.out.print("ninguno");
                }
                System.out.println();
        }

        // Muestra la pista de cada personaje que todavia no esta colocado
        public static void mostrarPistasPendientes() {
                System.out.println();
                System.out.println("----- PISTAS DE LOS PERSONAJES SIN COLOCAR -----");
                for (int i = 0; i < letras.length; i++) {
                        if (!colocados[i]) {
                                System.out.println(letras[i] + " - " + nombres[i] + ": " + textoPistas[i]);
                        }
                }
                System.out.println("------------------------------------------------");
        }

        public static void mostrarMenu() {
                System.out.println();
                System.out.println("--------------- MENU ---------------");
                System.out.println("1) Colocar un personaje");
                System.out.println("2) Quitar un personaje");
                System.out.println("3) Resolver el caso");
                System.out.println("4) Ver las pistas");
                System.out.println("0) Salir");
                System.out.println("------------------------------------");
        }

        // Pide una letra y comprueba que sea un unico caracter. Devuelve ' ' si no es
        // valido
        public static char leerLetra(String mensaje) {
                System.out.print(mensaje);
                String texto = teclado.next();
                if (texto.length() != 1) {
                        System.out.println("Error: debes escribir UNA sola letra.");
                        return ' ';
                }
                return Character.toUpperCase(texto.charAt(0));
        }

        // Pide un numero entero. Devuelve -1 si lo escrito no es un numero
        public static int leerNumero(String mensaje) {
                System.out.print(mensaje);
                if (!teclado.hasNextInt()) {
                        teclado.next(); // descarta lo que no era un numero
                        System.out.println("Error: debes escribir un numero.");
                        return -1;
                }
                return teclado.nextInt();
        }

        public static void colocar(char letra, int fila, int columna) {
                String error = validarMovimiento(letra, fila, columna);
                if (error != null) {
                        System.out.println("Movimiento rechazado: " + error);
                        return;
                }
                int i = buscarPersonaje(letra);
                tablero[fila - 1][columna - 1] = letras[i];
                colocados[i] = true;
                System.out.println(nombres[i] + " colocado en la fila " + fila + ", columna " + columna + ".");
        }

        public static void quitar(char letra) {
                int i = buscarPersonaje(letra);
                if (i == -1 || !colocados[i]) {
                        System.out.println("Ese personaje no esta en el tablero.");
                        return;
                }
                int[] pos = buscarPosicion(letras[i]);
                tablero[pos[0]][pos[1]] = ' ';
                colocados[i] = false;
                System.out.println(nombres[i] + " retirado del tablero.");
        }

        >>>>>>>feature-Sergio
}
