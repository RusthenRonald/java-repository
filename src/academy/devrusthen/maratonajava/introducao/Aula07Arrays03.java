package academy.devrusthen.maratonajava.introducao;

public class Aula07Arrays03 {
    static void main() {
        //Antes
        int [] numeros = new int[3];

        //Inicializa e ja atribui valores
        int[] numeros2 = {5,4,3,2,1};

        int[] numeros3 = new int[]{1,2,3,4,5};

//        for (int i = 0; i <numeros2.length ; i++) {
//            System.out.println(numeros2[i]);
//        }

        for(int num:numeros2){
            System.out.println(num);
        }
    }
}
