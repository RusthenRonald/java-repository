package academy.devrusthen.maratonajava.introducao;

public class Aula06EstruturasDeRepetição05 {
    //dado o valor de um carro, descubra em quantas vezes ele pode ser parcelado
    //condicao valorParcela >= 1000

    static void main() {
        double valorTotal =30000;
        for (int parcela = (int) valorTotal; parcela >=1 ; parcela--) {
            double valorParcela = valorTotal / parcela;
            if(valorParcela<1000){
                continue;
            }
            System.out.println("Parcela: "+parcela+" R$"+valorParcela);
        }
    }
}
