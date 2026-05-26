package com.educode.apps.factorymethod;

public class EnvioCamion implements Envio{
    @Override
    public void enviarProducto() {
        System.out.println("Enviando con camion");
    }
}
