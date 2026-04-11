//#region imports
import java.util.Random;
import javax.swing.JOptionPane;
//#endregion
public class TesteCassino {
    public static void main(String[] args){
    //#region setting values
        String bank = JOptionPane.showInputDialog("Enter the value to deposit");
        double bankDouble = Double.parseDouble(bank);
        Cassino c1 = new Cassino();
        c1.setCash(bankDouble);
        Random gerador = new Random();
        while (true){
        String apost = JOptionPane.showInputDialog("Enter the value to gamble");
        double apostDouble = Double.parseDouble(apost);
        c1.setGamble(apostDouble);
        String cor = JOptionPane.showInputDialog("Gamble on Red(red) ou Black(black)?");
        int result = gerador.nextInt(1,3);
        System.out.println(result);
        c1.setResultado(result);
    //#endregion
        
    //#region gamble
        int r = cor.compareTo("red");

        if(r == 0){
            System.out.println("red");
            c1.red();
        }else{
            int b = cor.compareTo("black");
            if(b == 0){
                System.out.println("black");
                c1.black();
            }else{
                JOptionPane.showMessageDialog(null, "ERROR!, invalid index");
            }
        }
    //#endregion
    }

}
}
