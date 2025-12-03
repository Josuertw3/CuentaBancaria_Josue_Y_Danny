/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cuentabancaria.Cuentas;

/**
 *
 * @author AKRU
 */
public class Cuenta {
    protected float saldo;
    protected int consignaciones=0;
    protected int retiros =0;
    protected float tasaAnual;
    protected float comisionMensual=0;
    protected int numeroConsignaciones; 
    protected int numeroRetiros;        

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }
    
    public boolean consignar(float cantidad){
        
        saldo=saldo+cantidad;
        return false;
    }
    
    public boolean retirar(float cantidad ){
        boolean resp=false;
        if(cantidad > 0 && cantidad >= saldo){
            saldo=saldo-cantidad;
            resp=true;   
        }
        return resp;
    }
    
    public float calcularInteres(){
        float tasaMensual = tasaAnual / 12;
        float interesMensual = saldo * (tasaMensual / 100); 
        saldo= interesMensual +saldo;
        return tasaMensual;
    }
    
    public float extractoMensual(){
        saldo = saldo - comisionMensual; 
    
    calcularInteres(); 
    
    return saldo;
        
    }
    
    public void imprimir(){
        System.out.println("Saldo: " + saldo);
        System.out.println("Numero de consignaciones: " + consignaciones);
        System.out.println("Numero de retiros: " + retiros);
        System.out.println("Tasa anual: " + tasaAnual );
        System.out.println("Comision mensual: " + comisionMensual);
    }

    @Override
    public String toString() {
        return "Cuenta{" + "saldo=" + saldo + ", consignaciones=" + consignaciones + ", retiros=" + retiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + '}';
    }
    
    
}
