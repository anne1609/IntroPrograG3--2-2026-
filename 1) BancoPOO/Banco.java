

public class Banco
{
    private CuentaBancaria cuentas[];
    private int indice;
    public Banco(){
     cuentas=new CuentaBancaria[150];
     indice=0;       
    }
    public void agregarCuenta(CuentaBancaria cuenta){
     if(indice<150){   
      cuentas[indice]=cuenta;
      indice++;
     }
    }
    /*
    public int buscarCuenta(String nombre){
     int pos;
     for(int i=0;i<cuentas.length;i++){
        if(nombre.equals(cuentas[i].getTitular())){
            pos=i;
        }
     }
    }*/
}
