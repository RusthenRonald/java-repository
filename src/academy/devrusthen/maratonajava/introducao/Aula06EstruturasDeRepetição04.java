package academy.devrusthen.maratonajava.introducao;

public class Aula06EstruturasDeRepetição04 {
    //dado o valor de um carro, descubra em quantas vezes ele pode ser parcelado
    //condicao valorParcela >= 1000


    static void main() {
       double valorTotal =30000;
        for (int parcela = 1; parcela <=valorTotal ; parcela++) {
            double valorParcela = valorTotal / parcela;
//            if(valorParcela >=1000){
//                System.out.println("Parcela: "+parcela+" R$"+valorParcela);
//            } else{
//                break;
//            }
            if(valorParcela<1000){
                break;
            }
            System.out.println("Parcela: "+parcela+" R$"+valorParcela);
        }
    }
}
