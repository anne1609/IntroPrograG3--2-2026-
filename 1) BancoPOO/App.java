

public class App
{
  public static void main(String args[]){
    CajaDeAhorro cah1= new CajaDeAhorro("Maria",2000,3);
    CuentaCorriente cco= new CuentaCorriente(2000,"Juan",1000);
    cah1.depositar(50);
    cco.retirar(500);
    cah1.mostrarSaldo();
    cco.pagarCheque(50);
    cco.mostrarSaldo();
  }
}
