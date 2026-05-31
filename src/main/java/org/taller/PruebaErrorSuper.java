package org.taller;

public class PruebaErrorSuper {

    public PruebaErrorSuper() {
        super.inexistente();
    }
}

/*

Ejercicio 3: Uso incorrecto de super

Al intentar utilizar la palabra reservada "super" dentro de una clase
que no hereda de otra, el compilador genera un error. Esto ocurre porque
"super" es una referencia especial que permite acceder a miembros de la
superclase inmediata. Si la clase no está definida mediante herencia
(`extends`), no existe una superclase accesible y, por tanto, el compilador
no puede resolver la referencia "super"

Este comportamiento garantiza que "super" solo pueda utilizarse en contextos
donde exista una relación de herencia válida entre clases.

 */