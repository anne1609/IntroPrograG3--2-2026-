

public class CuentaBancaria
{
    private double saldo;
    private String titular;
    private String [] movimientos;
    private int cantMov;
    public CuentaBancaria(double saldo,String titular){
     this.saldo=saldo;
     this.titular=titular;
     movimientos= new String[100];
     cantMov=0;
    }
    public double getSaldo(){
        return saldo;
    }
    public void setSaldo(double nuevoSaldo){
        saldo=nuevoSaldo;
    }
    public String getTitular(){
        return titular;
    }
    public void depositar(double cant){
     if(cant>0){
        saldo=saldo+cant;
        movimientos[cantMov]="Se realizo el deposito de: "+ cant+ " en la cuenta de: "+titular+", el saldo actual es "+ saldo;
        cantMov++; 
    }else{
      System.out.println("Solo cantidades positivas son validas");  
     }
    }
    public void retirar(double cant){
      if(cant>0){
       if(cant<=saldo){
        saldo=saldo-cant;
        movimientos[cantMov]="Se realizo el retiro de: "+ cant+ " en la cuenta de: "+titular+", el saldo actual es "+ saldo;
        cantMov++; 
       }else{
        System.out.println("Saldo insuficiente");
       }  
      }else{
        System.out.println("Solo cantidades positivas son validas");
      }  
      
    }
    public void mostrarSaldo(){
       System.out.println("El saldo actual es: "+saldo);
    }
}
