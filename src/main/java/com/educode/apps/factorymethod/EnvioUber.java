package com.educode.apps.factorymethod;

public class EnvioUber implements Envio{
    @Override
    public void enviarProducto() {
        System.out.println("Enviando con Uber");
    }
}
