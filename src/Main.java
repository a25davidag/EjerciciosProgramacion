import java.sql.SQLOutput;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        double[][] notas = {
                {7, 6, 8, 5},
                {9, 8, 7, 6},
                {5, 6, 6, 4}
        };
        //mediaAlumno(notas);
        //mediaAsignatura(notas);
        mejorMedia(notas);
        //La nota media de cada alumno

        int[][] cine = {
                {1, 0, 1, 1, 0, 0, 1, 0},
                {1, 1, 1, 0, 0, 1, 1, 1},
                {0, 0, 1, 1, 1, 0, 0, 0},
                {1, 1, 0, 0, 1, 1, 1, 0},
                {0, 1, 1, 0, 0, 1, 0, 1}
        };
        asientosCine(cine);

        int[][] matrizsuma = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        sumarMatrizDiagonal(matrizsuma);

    }

    public static double[] mediaAlumno(double[][] matrix) {
        double[] medias = new double[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            double suma = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                suma = suma + matrix[i][j];
            }
            medias[i] = suma / matrix[i].length;
        }
        System.out.println(Arrays.toString(medias));
        return medias;
    }

    //La nota media de cada asignatura
    public static double[] mediaAsignatura(double[][] matrix) {
        double[] medias = new double[matrix[0].length];

        for (int i = 0; i < matrix[0].length; i++) {
            double suma = 0;
            for (int j = 0; j < matrix.length; j++) {
                suma = suma + matrix[j][i];
            }
            medias[i] = suma / matrix.length;
        }
        System.out.println(Arrays.toString(medias));
        return medias;
    }

    //Qué alumno tiene mejor media
    public static double mejorMedia(double[][] matrix) {
        double mediaMax = 0;
        for (int i = 0; i < matrix.length; i++) {
            double suma = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                suma = suma + matrix[i][j];
            }
            double media = suma / matrix[i].length;
            if (media > mediaMax) {
                mediaMax = media;
            }

        }

        return mediaMax;
    }

    public static int asientosCine(int[][] matrix) {

        int ocupados = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 1) {
                    ocupados++;
                }
            }
        }
        System.out.println(ocupados);
        return ocupados;

    }
    public static int sumarMatrizDiagonal(int[][]matrix){
        int suma=0;
        int n=matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(i+j == n-1){
                    suma=suma+matrix[i][j];
                }
            }
        }
        System.out.println(suma);
        return suma;
    }
}
/*
Recorrer la matriz al revés (de abajo a arriba)

for (int i = matriz.length - 1; i >= 0; i--) {
        for (int j = 0; j < matriz[i].length; j++) {
        System.out.print(matriz[i][j] + " ");
    }
            System.out.println();
}
*/
//----------------------------------------------------------------------------------------------
/*
Recorrer SOLO una columna

int columna = 0;

for (int i = 0; i < notas.length; i++) {
        System.out.println(notas[i][columna]);
}

*/
//----------------------------------------------------------------------------------------------
/*
Recorrer SOLO una fila concreta

int[][] notas = {
    {6, 7, 8},
    {5, 6, 4},
    {9, 8, 10}
};

int fila = 1;

for (int j = 0; j < notas[fila].length; j++) {
    System.out.println(notas[fila][j]);
}

*/
//----------------------------------------------------------------------------------------------
/*
Recorrer de derecha a izquierda

for (int i = 0; i < matriz.length; i++) {
    for (int j = matriz[i].length - 1; j >= 0; j--) {
        System.out.print(matriz[i][j] + " ");
    }
    System.out.println();
}

*/
//----------------------------------------------------------------------------------------------
/*
Solo la parte superior de la matriz
j > i

for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[i].length; j++) {
        if (j > i) {
            System.out.print(matriz[i][j] + " ");
        }
    }
}

*/
//----------------------------------------------------------------------------------------------
/*
Solo la parte inferior
i > j

for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[i].length; j++) {
        if (i > j) {
            System.out.print(matriz[i][j] + " ");
        }
    }
}

*/
//----------------------------------------------------------------------------------------------
/*
Ejemplo 1️⃣: Cambiar TODAS las notas menores de 5 a 5

for (int i = 0; i < notas.length; i++) {
    for (int j = 0; j < notas[i].length; j++) {
        if (notas[i][j] < 5) {
            notas[i][j] = 5;
        }
    }
}

*/
//----------------------------------------------------------------------------------------------
/*
Ejemplo 2️⃣: Cambiar varias notas concretas (por valor)

for (int i = 0; i < notas.length; i++) {
    for (int j = 0; j < notas[i].length; j++) {
        if (notas[i][j] == 4 || notas[i][j] == 3) {
            notas[i][j] = 5;
        }
    }
}

*/
//----------------------------------------------------------------------------------------------
/*
Ejemplo 3️⃣: Cambiar solo una zona concreta

int fila = 1;

for (int j = 0; j < notas[fila].length; j++) {
    if (notas[fila][j] < 5) {
        notas[fila][j] = 5;
    }
}

*/
//----------------------------------------------------------------------------------------------
/*
Ejemplo 4️⃣: Cambiar solo una columna

int columna = 2;

for (int i = 0; i < notas.length; i++) {
    notas[i][columna] = 10;
}

*/