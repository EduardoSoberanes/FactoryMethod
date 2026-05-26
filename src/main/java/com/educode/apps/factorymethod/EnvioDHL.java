package com.educode.apps.factorymethod;

public class EnvioDHL implements Envio{
    @Override
    public void enviarProducto() {
        System.out.println("Enviando con DHL");
    }
}
