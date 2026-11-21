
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
       if(cant<=(getSaldo()+limiteSobregiro)){
         if(cant<=getSaldo()){  
          setSaldo(getSaldo()-cant);
         }else{ 
           setSaldo(0); 
           deuda=cant-getSaldo();
         }
       }
      }else{
        System.out.println("Solo cantidades positivas son validas");
      }  
    }
    public void mostrarClienteDeuda(){
      if(deuda>0){
          System.out.println("El titular: "+ getTitular() + "tiene una deuda de " + deuda);       
      }
    }
}
