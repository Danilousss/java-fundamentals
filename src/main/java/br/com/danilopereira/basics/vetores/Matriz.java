package br.com.danilopereira.basics.vetores;

public class Matriz {

    int [][] matriz;

    public Matriz(int[][] matriz) {
        this.matriz = matriz;
    }

    public Matriz(){}

    public int[][] getMatriz() {
        return matriz;
    }

    public void setMatriz(int[][] matriz) {
        this.matriz = matriz;
    }

    public boolean CheckMatriz(int [][] matriz){
        // exercício do leetCode (3546. Equal Sum Grid Partition I)
        // CONDITIONS--
        // Each of the two resulting sections formed by the cut is non-empty.
        // The sum of the elements in both sections is equal.

        boolean result = false;
        int linhas = matriz.length;
        int colunas = matriz[0].length;
        long total = 0;

        for (int[] linha : matriz) {
            for( long elemento : linha){
                total += elemento;
            }
        }
        if(total%2 != 0)return false;

        long metade = total/2, soma = 0;

        for (int i = 0; i < linhas-1; i++) {
            for (int j = 0; j < colunas; j++) {
                soma += matriz[i][j];
                if(metade == soma) return true;
            }
        }
        soma = 0;
        for (int j = 0; j < colunas-1; j++) {
            for (int i = 0; i < linhas; i++) {
                soma += matriz[i][j];
                if(soma == metade) return true;
            }
        }
        return result;
    }
}
