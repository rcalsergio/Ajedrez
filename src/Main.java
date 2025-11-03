// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

    }


    public static int[][] movimientoCaballo(int fila, int columna) {
        int[][] tablero = new int[8][8];
        int[][] movimientos = {
                {2,1},{2,-1},{-2,1},{-2,-1},
                {1,2},{1,-2},{-1,2},{-1,-2}
        };


        for(int[] movimiento : movimientos){
            int nuevaFila = fila + movimiento[0];
            int nuevaColumna = columna + movimiento[1];
            if(nuevaFila < 8 && nuevaFila >= 0 && nuevaColumna < 8 && nuevaColumna >=0) {
                tablero [nuevaFila][nuevaColumna] = 1;
            }
        }
        return tablero;
    }

    public static int[][] movimientoAlfil(int fila, int columna) {
        int[][] tablero = new int[8][8];

        int[][] direcciones = {
                {1, 1},
                {1, -1},
                {-1, 1},
                {-1, -1}
        };

        for (int[] dir : direcciones) {
            int nuevaFila = fila + dir[0];
            int nuevaColumna = columna + dir[1];

            while (nuevaFila >= 0 && nuevaFila < 8 && nuevaColumna >= 0 && nuevaColumna < 8) {
                tablero[nuevaFila][nuevaColumna] = 1;
                nuevaFila = nuevaFila + dir[0];
                nuevaColumna = nuevaColumna + dir[1];
            }
        }

        return tablero;
    }

    public static int[][] movimientoTorre(int fila, int columna) {
        int[][] tablero = new int[8][8];

            for(int i=0;i<tablero.length;i++){
                tablero[fila][i] = 1;
                tablero[i][columna] = 1;
            }
            tablero[fila][columna] = 0;


        return tablero;
    }


}