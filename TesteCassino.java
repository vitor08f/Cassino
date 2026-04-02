import java.util.Random;
import javax.swing.JOptionPane;
public class TesteCassino {
    public static void main(String[] args){
        String bank = JOptionPane.showInputDialog("Digite o valor a depositar");
        double bankDouble = Double.parseDouble(bank);
        Cassino c1 = new Cassino(bankDouble);
        Random gerador = new Random();
        while (true){
        String apost = JOptionPane.showInputDialog("Digite o valor a apostar");
        double aspotDouble = Double.parseDouble(apost);
        c1.gamble(aspotDouble);
        int resultado = gerador.nextInt(1,11);
        System.out.println(resultado);

        
        if(resultado == 10){

            c1.cash += aspotDouble*5;

            JOptionPane.showMessageDialog(null, "saldo: "+ c1.cash,"GANHOU!!!",0);
        }else{
            c1.cash -= aspotDouble;

            JOptionPane.showMessageDialog(null, "saldo: "+ c1.cash,"PERDEU!!!",0);

        }






    }
}
}
