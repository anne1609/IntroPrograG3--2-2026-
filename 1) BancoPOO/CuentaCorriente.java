
public class CuentaCorriente extends CuentaBancaria
{
    private double limiteSobregiro;
    private double deuda;
    public CuentaCorriente(double saldo,String titular,double limiteSobregiro){
     super(saldo,titular);
     this.limiteSobregiro=limiteSobregiro;
     deuda=0;
    }
    @Override
    public void retirar(double cant){
      if(cant>0){
       if(cant<=(getSaldo()+(limiteSobregiro-deuda))){
         if(cant<=getSaldo()){  
          setSaldo(getSaldo()-cant);
         }else{ 
            deuda=deuda+(cant-getSaldo());
            setSaldo(0); 
         }
       }else{
        System.out.println("Saldo y sobregiro insuficientes");
       }
      }else{
        System.out.println("Solo cantidades positivas son validas");
      }  
    }
    public void pagarCheque(double cant){
     retirar(cant);
    }
    public void mostrarClienteDeuda(){
      if(deuda>0){
          System.out.println("El titular: "+ getTitular() + "tiene una deuda de " + deuda);       
      }
    }
}
