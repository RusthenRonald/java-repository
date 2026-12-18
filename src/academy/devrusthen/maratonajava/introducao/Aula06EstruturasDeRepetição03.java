package academy.devrusthen.maratonajava.introducao;

public class Aula06EstruturasDeRepetição03 {
    static void main() {
        //Imprima os primeiros 25 números de um dado valor . Por exemplo, 50


        int valorMax = 50;
        for (int i = 0; i <= valorMax ; i++) {
            if(i>25) {
                break;
            }
            System.out.println(i);
        }
    }
}
