

public class CajaDeAhorro extends CuentaBancaria
{
    private double tasaInteres;
    private double interesGanado;
    public CajaDeAhorro(String titular,double saldo,double tasaInteres){
      super(saldo,titular);
      this.tasaInteres=tasaInteres;
      interesGanado=0;
    }
    public void calcularInteres(){
      interesGanado=(getSaldo()*tasaInteres)/100;  
    }
    public void aplicarInteres(){
      calcularInteres();
      depositar(interesGanado);
    }
}
