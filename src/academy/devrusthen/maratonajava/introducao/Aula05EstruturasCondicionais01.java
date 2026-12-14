package academy.devrusthen.maratonajava.introducao;

public class Aula05EstruturasCondicionais01 {
    static void main() {
        int idade =15;
        boolean isAutorizadoComprarBebida = idade >=18;
        // !
        if(isAutorizadoComprarBebida == false){
            System.out.println("Autorizado a comprar bebida alcólica");
        } else{
            System.out.println("Não autorizado a comprar bebida alcólica");
        }

        if(!isAutorizadoComprarBebida){
            System.out.println("Não autorizado a compra bebida alcólica");
        }


    }
}
