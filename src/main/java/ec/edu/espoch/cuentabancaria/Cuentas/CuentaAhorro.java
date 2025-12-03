/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cuentabancaria.Cuentas;

/**
 *
 * @author AKRU
 */
public class CuentaAhorro extends Cuenta {
    protected boolean activa;


    
    public CuentaAhorro(float saldo, float tasaAnual){
        super(saldo,tasaAnual);
        this.activa=true;
              
    }
    
    
    @Override
    public boolean consignar(float cantidad){
        boolean resp=false;
        if(activa){
            resp=super.consignar(cantidad);
        }
            
        return resp;
    }
    
    @Override
    public boolean retirar(float cantidad ){
        boolean resp=false;
        if (cantidad > 0 && cantidad <=saldo){
            saldo=saldo-cantidad;
    
        }
        return resp;
        
    }
    
    @Override
    public float calcularInteres(){
        float tasaMensual = tasaAnual / 12;
        float interesMensual = saldo * (tasaMensual / 100); 
        saldo= interesMensual +saldo; 
        return tasaMensual;
        
    }
    
   @Override
    public float extractoMensual() {
    if (retiros > 4) {
        int retirosExtra = retiros - 4;
        comisionMensual = comisionMensual + (retirosExtra * 1000);
    }
    super.extractoMensual(); 
        if (saldo < 10000) {
            activa = false;
        } else {
            activa = true;
        }
        return saldo;
}
    
    @Override
    public void imprimir(){
    int totalTransacciones = numeroConsignaciones + numeroRetiros;
    System.out.println("Saldo de la cuenta: $" + saldo);
    System.out.println("Comisión mensual: $" + comisionMensual);
    System.out.println("Número de transacciones realizadas: " + totalTransacciones);
    }

    @Override
    public String toString() {
        return "CuentaAhorro{"+super.toString() + "activa=" + activa + '}';
    }
    
    
    
    
    
    
    
    
    
    
}
