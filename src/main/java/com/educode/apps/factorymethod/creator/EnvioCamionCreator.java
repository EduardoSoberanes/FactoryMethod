package com.educode.apps.factorymethod.creator;

import com.educode.apps.factorymethod.Envio;
import com.educode.apps.factorymethod.EnvioCamion;

public class EnvioCamionCreator extends EnvioCreator {
    @Override
    protected Envio crearEnvio() {
        return new EnvioCamion();
    }
}
