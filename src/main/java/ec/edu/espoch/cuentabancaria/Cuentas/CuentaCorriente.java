/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cuentabancaria.Cuentas;

/**
 *
 * @author AKRU
 */
public class CuentaCorriente extends Cuenta {
    protected float sobregiro=0;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    } 
    
    @Override
    public boolean consignar(float cantidad){
        if(sobregiro>0){
            cantidad=cantidad-sobregiro;
            sobregiro=0;
        }
        super.consignar(cantidad);
        return false;
    }
    
    @Override
    public boolean retirar(float cantidad ){
        saldo=saldo-cantidad;
        if(cantidad>saldo){
            sobregiro=saldo;
        }
        return true;
    }
    
    @Override
    public float calcularInteres(){
        float tasaMensual = tasaAnual / 12;
        float interesMensual = saldo * (tasaMensual / 100); 
        saldo= interesMensual +saldo; 
        return tasaMensual;
    }
    
    @Override
    public float extractoMensual(){
        super.extractoMensual();
        return extractoMensual();
        
    }
    
    @Override
    public void imprimir(){
    }

    @Override
    public String toString() {
        return "CuentaCorriente{"+super.toString() + "sobregiro=" + sobregiro + '}';
    }
    

}
