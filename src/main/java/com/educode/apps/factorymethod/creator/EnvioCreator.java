package com.educode.apps.factorymethod.creator;

import com.educode.apps.factorymethod.Envio;

public abstract class EnvioCreator {

    protected abstract Envio crearEnvio();

    public void realizarEnvio() {
        Envio envio = crearEnvio();
        envio.enviarProducto();
    }
}
