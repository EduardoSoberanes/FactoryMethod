package com.educode.apps.factorymethod.creator;

import com.educode.apps.factorymethod.Envio;
import com.educode.apps.factorymethod.EnvioUber;

public class EnvioUberCreator extends EnvioCreator {
    @Override
    protected Envio crearEnvio() {
        return new EnvioUber();
    }
}
