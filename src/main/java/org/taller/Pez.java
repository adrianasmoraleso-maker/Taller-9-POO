package org.taller;

public class Pez extends Animal {
    public String tipoDeAgua;

    public Pez(String especie, String tipoDeAgua) {
        super(especie); // Invoca el constructor de Animal
        this.tipoDeAgua = tipoDeAgua;
    }

    public void mostrarDetalles() {
        System.out.println(super.especie);
    }
}

    /* public void mostrarDetalles() {
        super.mostrarEspecie(); // Invoca el método de Animal
        System.out.println("Tipo de agua: " + tipoDeAgua);
    }
}
*/


/* Ejercicio4: Uso incorrecto de super

Al cambiar el atributo "especie" de la clase "Animal" a "private" e
intentar acceder a él desde la clase "Pez" utilizando "super.especie",
el compilador genera un error de acceso. Esto ocurre porque los atributos
declarados como "private" solo pueden ser utilizados dentro de la clase
donde fueron definidos. Aunque "Pez" hereda de "Animal", los miembros privados
no son accesibles directamente desde las clases derivadas. La palabra reservada
"super" permite referenciar elementos heredados de la superclase, pero no puede
ignorar las reglas de encapsulamiento establecidas por el modificador de acceso
"private".

Por esta razón, el acceso directo a "super.especie" no está permitido y debe
realizarse mediante métodos públicos o protegidos definidos en la clase base.

 */