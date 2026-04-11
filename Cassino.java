import javax.swing.JOptionPane;

public class Cassino {
    private double cash = 10000;
    private double gamble;
    private int resultado;
    private String apost;

Cassino(){
        if(cash > 0){
            this.cash = cash;
        }
    }

    public void setResultado(int resultado){
        if (0 < resultado && resultado < 3){
            this.resultado = resultado;
        }
    }

    //public int getResultado(){
       // return resultado;
    //}

    public void setCash(double cash){
        if (cash >= 0){
            this.cash = cash;
        }

    }

 //  public double getCash(){
 //       return cash;
  //  }

    public void setGamble(Double gamble){
        this.gamble = gamble;
    }

    void black(){
        if(resultado == 1){
            cash += gamble*2;
            JOptionPane.showMessageDialog(null, "GANHOU!!!!!" + cash);
            
        }else{
            cash -= gamble;
            JOptionPane.showMessageDialog(null, "PERDEU!!!!!" + cash);
            
        }

    }

   void red(){
        if(resultado == 2){
            cash += gamble*2;
           JOptionPane.showMessageDialog(null, "GANHOU!!!!!" + cash);
            
        }else{
            cash -= gamble;
            JOptionPane.showMessageDialog(null, "PERDEU!!!!!" + cash);
            
        }

    }

}
