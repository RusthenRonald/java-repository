package academy.devrusthen.maratonajava.introducao;

public class Aula06EstruturasDeRepetição02 {
    static void main() {
        //Imprima todos os números pares de 0 até 1000000
        for (int i=0;i<1000000;i++){
            if (i%2 == 0){
                System.out.println("O número "+i+" é par");
            }
        }
//        for (int i=0;i<1000000;i=i+2){
//            System.out.println(i);
//        }
    }
}
