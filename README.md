
# Patrón de Diseño: Factory Method


Este proyecto es una implementación práctica del patrón de diseño Factory Method (Método Fábrica) en Java.

## Descripción
El patrón Factory Method proporciona una interfaz para crear objetos en una superclase, pero permite a las subclases alterar el tipo de objetos que se crearán. En este ejemplo, el proyecto demuestra cómo gestionar diferentes tipos de envíos (Camión, DHL, Uber) utilizando una estructura de clases flexible y desacoplada.

## Estructura del Proyecto
- com.educode.apps.Main: Clase principal que ejecuta la demostración.

- com.educode.apps.factorymethod: Contiene la interfaz de comportamiento y sus implementaciones concretas para los diferentes servicios de envío.

- com.educode.apps.factorymethod.creator: Contiene las clases creadoras y sus clases que heredan para los diferentes servicios de envío.

## Requisitos
- Java Development Kit (JDK) 11 o superior

- Apache Maven

## Cómo compilar y ejecutar
1. Compilar el proyecto  
Para generar el archivo .jar, abre una terminal en la raíz del proyecto y ejecuta en la terminal:

``mvn clean package``

2. Ejecutar el proyecto  
Una vez compilado, puedes ejecutar el JAR resultante:

``java -jar target/FactoryMethod-1.0-SNAPSHOT.jar``  
### Estructura del pom.xml (Configuración necesaria)
Para que el archivo sea ejecutable, asegúrate de tener configurado el plugin en tu pom.xml:
```xml
<build> 
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-jar-plugin</artifactId>
            <version>3.3.0</version>
            <configuration>
                <archive>
                    <manifest>
                        <mainClass>com.educode.apps.Main</mainClass>
                    </manifest>
                </archive>
            </configuration>
        </plugin>
    </plugins>
</build>
``` 

## Autor
Proyecto desarrollado por Eduardo Soberanes.

