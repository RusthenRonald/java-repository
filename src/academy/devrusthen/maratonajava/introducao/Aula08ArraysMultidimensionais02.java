package academy.devrusthen.maratonajava.introducao;

public class Aula08ArraysMultidimensionais02 {
    static void main() {
        int[][] arrayInt = new int [3][];

        int [] array = {1,2,3};

        //1 forma é puxando de outro array simples
        arrayInt[0] = array;
        //2 forma
        arrayInt[1] = new int[]{1,2,3,4,5};
        //3 forma sem atribuir valores
        arrayInt[2] = new int[3];
        //4 forma atribuindo valores + inicializando
        int [][] arrayInt2 = {{0,0},{1,2,3},{1,2,3,4,5,6}};

        for(int[] arrayBase:arrayInt){
            System.out.println("\n");
            for(int num:arrayBase){
                System.out.print(num + " ");
            }
        }
    }
}
