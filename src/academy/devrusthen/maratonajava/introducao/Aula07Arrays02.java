package academy.devrusthen.maratonajava.introducao;

public class Aula07Arrays02 {
    static void main() {
        //byte, short , int , long , float e double 0
        // char unicode '\u0000'
        //boolean false
        // String null
        //Caso não inicialize a variável do array ela segue valores padrões

        String [] nomes = new String[4];
        nomes[0]="Goku";
        nomes[1]="Kurosaki";
        nomes[2]="Luffy";
        nomes[3]="Luffy";

        for (int i = 0; i < nomes.length ; i++) {
            System.out.println(nomes[i]);
        }
    }
}
