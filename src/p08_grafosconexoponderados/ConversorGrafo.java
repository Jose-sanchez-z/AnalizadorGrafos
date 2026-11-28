package p08_grafosconexoponderados;

/**
 * Lee las representaciones del editor y expresa sus conexiones como adyacencia.
 * Las filas se conservan en el mismo orden y pueden tener nombres de A a Z.
 */
class ConversorGrafo {

    static final String ADYACENCIA = "Matriz de adyacencia";
    static final String INCIDENCIA = "Matriz de incidencia";
    static final String LISTA = "Lista de adyacencia";

    final char[] nombres;
    final int[][] matrizAd;

    ConversorGrafo(String texto, String representacion, boolean dirigido, boolean ponderado) {
        String entrada = texto.trim();
        // La primera línea de una matriz puede rotular las columnas con #.
        if (!LISTA.equals(representacion) && entrada.startsWith("#")) {
            String[] partes = entrada.split("\\R", 2);
            entrada = partes.length == 2 ? partes[1].trim() : "";
        }
        if (entrada.isEmpty()) {
            throw new IllegalArgumentException("Ingrese al menos un vértice.");
        }
        String[] filas = entrada.split("\\R");
        int n = filas.length;
        if (n > 26) {
            throw new IllegalArgumentException("Se permiten hasta 26 vértices (A–Z).");
        }
        nombres = new char[n];
        matrizAd = new int[n][n];
        String[] datos = new String[n];
        boolean lista = LISTA.equals(representacion);
        boolean rotulado = lista || filas[0].contains(":");

        // Primero se identifican los vértices, incluidos los que no tienen aristas.
        for (int i = 0; i < n; i++) {
            String[] partes = filas[i].trim().split(":", 2);
            if (rotulado) {
                String nombre = partes[0].trim();
                if (partes.length != 2 || !nombre.matches("[A-Z]") || indice(nombre.charAt(0)) >= 0) {
                    throw new IllegalArgumentException("Fila " + (i + 1) + ": use una letra A–Z sin repetir y dos puntos.");
                }
                nombres[i] = nombre.charAt(0);
                datos[i] = partes[1].trim();
            } else {
                nombres[i] = (char) ('A' + i);
                datos[i] = filas[i].trim();
            }
        }

        if (lista) {
            leeLista(datos, ponderado);
        } else {
            int[][] matriz = leeMatriz(datos);
            if (INCIDENCIA.equals(representacion)) {
                leeIncidencia(matriz, dirigido, ponderado);
            } else {
                if (matriz[0].length != n) {
                    throw new IllegalArgumentException("La matriz de adyacencia debe ser cuadrada.");
                }
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        int peso = matriz[i][j];
                        if (peso < 0 || (!ponderado && peso > 1) || (i == j && peso != 0)) {
                            throw new IllegalArgumentException("Valor inválido en " + nombres[i] + ", " + nombres[j]
                                    + ". Revise los pesos y la diagonal.");
                        }
                        matrizAd[i][j] = peso;
                    }
                }
            }
        }
        if (!dirigido) {
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (matrizAd[i][j] != matrizAd[j][i]) {
                        throw new IllegalArgumentException("En un grafo no dirigido, las conexiones entre "
                                + nombres[i] + " y " + nombres[j] + " deben ser recíprocas y tener el mismo peso.");
                    }
                }
            }
        }
    }

    private int indice(char nombre) {
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i] == nombre) {
                return i;
            }
        }
        return -1;
    }

    private int[][] leeMatriz(String[] datos) {
        int[][] matriz = new int[datos.length][];
        for (int i = 0; i < datos.length; i++) {
            String[] valores = datos[i].isEmpty() ? new String[0] : datos[i].split("\\s+");
            if (i > 0 && valores.length != matriz[0].length) {
                throw new IllegalArgumentException("Todas las filas deben tener el mismo número de columnas.");
            }
            matriz[i] = new int[valores.length];
            for (int j = 0; j < valores.length; j++) {
                matriz[i][j] = leeEntero(valores[j]);
            }
        }
        return matriz;
    }

    private void leeLista(String[] datos, boolean ponderado) {
        for (int i = 0; i < datos.length; i++) {
            if (datos[i].isEmpty()) {
                continue;
            }
            for (String vecino : datos[i].split("\\s+")) {
                String formato = ponderado ? "[A-Z]\\([0-9]+\\)" : "[A-Z]";
                if (!vecino.matches(formato)) {
                    throw new IllegalArgumentException("Fila " + nombres[i] + ": use "
                            + (ponderado ? "B(3) para indicar destino y peso." : "B para indicar un vecino."));
                }
                int j = indice(vecino.charAt(0));
                int peso = ponderado ? leeEntero(vecino.substring(2, vecino.length() - 1)) : 1;
                if (j < 0 || j == i || peso <= 0 || matrizAd[i][j] != 0) {
                    throw new IllegalArgumentException("Vecino o peso inválido en " + nombres[i] + ": " + vecino);
                }
                matrizAd[i][j] = peso;
            }
        }
    }

    private void leeIncidencia(int[][] matriz, boolean dirigido, boolean ponderado) {
        // Cada columna describe una arista de dos extremos distintos.
        for (int j = 0; j < matriz[0].length; j++) {
            int origen = -1;
            int destino = -1;
            for (int i = 0; i < matriz.length; i++) {
                int valor = matriz[i][j];
                if (valor == 0) {
                    continue;
                }
                if (origen < 0 && (dirigido ? valor < 0 : valor > 0)) {
                    origen = i;
                } else if (destino < 0 && valor > 0) {
                    destino = i;
                } else {
                    throw errorColumna(j);
                }
            }
            if (origen < 0 || destino < 0) {
                throw errorColumna(j);
            }
            int peso = matriz[destino][j];
            int valorOrigen = dirigido ? -peso : peso;
            if (matriz[origen][j] != valorOrigen || (!ponderado && peso != 1)) {
                throw errorColumna(j);
            }
            if (matrizAd[origen][destino] != 0) {
                throw new IllegalArgumentException("Arista repetida en la columna " + (j + 1) + ".");
            }
            matrizAd[origen][destino] = peso;
            if (!dirigido) {
                matrizAd[destino][origen] = peso;
            }
        }
    }

    private IllegalArgumentException errorColumna(int columna) {
        return new IllegalArgumentException("Columna " + (columna + 1)
                + ": deben aparecer exactamente dos extremos con el peso y los signos del tipo de grafo.");
    }

    private int leeEntero(String dato) {
        try {
            return Integer.parseInt(dato);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Número entero inválido: " + dato);
        }
    }
}
