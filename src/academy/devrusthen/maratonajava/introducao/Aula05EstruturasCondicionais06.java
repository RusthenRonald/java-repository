package academy.devrusthen.maratonajava.introducao;

public class Aula05EstruturasCondicionais06 {
    static void main() {
        //Daos os valores de 1 a 7 , imrpima se é dia útil ou final de semanana
        //Considerando 1 como domingo

        byte dia = 7;
         switch (dia){
             case 1:
                 System.out.println("Domingo");
             case 7:
                 System.out.println("FDS");
                 break;
             case 3:
             case 4:
             case 5:
             case 6:
                 System.out.println("Dia útil");
             default:
                 System.out.println("Opção inválida");
         }
    }
}
