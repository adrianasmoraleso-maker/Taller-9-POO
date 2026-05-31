package org.taller;

public class Pez extends Animal {
    public String tipoDeAgua;

    public Pez(String especie, String tipoDeAgua) {
        super(especie); // Invoca el constructor de Animal
        this.tipoDeAgua = tipoDeAgua;
    }

    public void mostrarDetalles() {
        super.mostrarEspecie(); // Invoca el método de Animal
        System.out.println("Tipo de agua: " + tipoDeAgua);
    }
}
