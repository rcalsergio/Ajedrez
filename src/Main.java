// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        
        int[][]tablero = new int[8][8];

        //para ver el tablero dibujado por la Reina
        System.out.println("--------Reina-----------");
        int[][] m = movimientoReina(0,0);
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                System.out.print(m[i][j] + " ");
            }
                System.out.println();
        };
        System.out.println("--------Rey-----------");
        //para ver el tablero dibujado por el Rey
        int[][] mRey = movimientoRey(4,6);
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                System.out.print(mRey[i][j] + " ");
            }
            System.out.println();
        };
    }


    public static int[][] movimientoCaballo(int fila, int columna) {
        int[][] tablero = new int[8][8];
        int[][] movimientos = {
                {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
                {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
        };

        for (int[] movimiento : movimientos) {
            int nuevaFila = fila + movimiento[0];
            int nuevaColumna = columna + movimiento[1];

            if ((nuevaFila >= 0 && nuevaFila < 8) && ((nuevaColumna >= 0 && nuevaColumna < 8))) {
                tablero[nuevaFila][nuevaColumna] = 1;

            }

        }
        return tablero;
    }

    public static int[][] movimientoAlfil(int fila, int columna) {
        int[][] tablero = new int[8][8];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero.length; j++) {
                if(fila<i&&columna<j){
                    if((i-fila)==(j-columna)){
                        tablero[i][j]=1;
                    }
                } else if (fila<i&&columna>j) {
                    if((i-fila)==(columna-j)){
                        tablero[i][j]=1;
                    }
                } else if (fila>i&&columna<j) {
                    if((fila-i)==(j-columna)){
                        tablero[i][j]=1;
                    }
                } else if (fila>i&&columna>j) {
                    if((fila-i)==(columna-j)){
                        tablero[i][j]=1;
                    }
                }

            }
        }
            return tablero;
    }
        public static int[][] movimientoTorre ( int fila, int columna) {
            int[][] tablero = new int[8][8];

            /*if(fila >= 0 && fila < 8 && columna >= 0 && columna < 8){ Comprobación extra innecesaria*/
            for (int i = 0; i < 8; i++) {
                tablero[fila][i] = 1;
                tablero[i][columna] = 1;
            }
            tablero[fila][columna] = 0;

            return tablero;
        }
        
        
        public static int[][] movimientoReina (int fila, int columna){
            int[][] tablero = new int[8][8];
            int [][]torre = movimientoTorre(fila, columna);
            int[][]alfil = movimientoAlfil(fila, columna);
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    if (torre[i][j] == 1 || alfil[i][j] == 1) {
                        tablero[i][j] = 1;
                    }
                }
            }

            tablero[fila][columna] = 0;


            return tablero;
        }

        public static int[][] movimientoRey ( int fila, int columna){
            int[][] tablero = new int[8][8];
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i == 0 && j == 0) {
                        continue;
                    }
                    int nuevaFila = fila + i;
                    int nuevaColumna = columna + j;

                    if (nuevaFila >= 0 && nuevaFila < 8 && nuevaColumna >= 0 && nuevaColumna < 8) {
                        tablero[nuevaFila][nuevaColumna] = 1;
                    }
                }
            }
            return tablero;
        }

}





