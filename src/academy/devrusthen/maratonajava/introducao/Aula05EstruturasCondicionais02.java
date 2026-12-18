package academy.devrusthen.maratonajava.introducao;

public class Aula05EstruturasCondicionais02 {

    static void main() {
        // idade < 15 categoria infantil
        //idade >=15 && idade < 18 categoria juvenil
        //idade >=18 categoria adulto

        int idade =12;
        String categoria;
        if (idade <15 ){
            categoria = "Infantil";
        } else if (idade>=15 && idade <18){
            categoria="Juvenil";
        } else{
            categoria="Adulto";
        }
        System.out.println(categoria);
    }
}
