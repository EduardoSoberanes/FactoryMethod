package com.educode.apps.factorymethod.creator;

import com.educode.apps.factorymethod.Envio;
import com.educode.apps.factorymethod.EnvioDHL;

public class EnvioDHLCreator extends EnvioCreator {
    @Override
    protected Envio crearEnvio() {
        return new EnvioDHL();
    }
}
