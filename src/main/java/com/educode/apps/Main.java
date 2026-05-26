package com.educode.apps;

import com.educode.apps.factorymethod.creator.EnvioCamionCreator;
import com.educode.apps.factorymethod.creator.EnvioCreator;
import com.educode.apps.factorymethod.creator.EnvioDHLCreator;
import com.educode.apps.factorymethod.creator.EnvioUberCreator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EnvioCreator envio = new EnvioUberCreator();
        envio.realizarEnvio();
        envio = new EnvioCamionCreator();
        envio.realizarEnvio();
        envio = new EnvioDHLCreator();
        envio.realizarEnvio();
    }
}