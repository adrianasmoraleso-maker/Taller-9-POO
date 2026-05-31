package org.taller;

    public class PruebaSuperPE {

        public static void main(String[] args) {

            System.out.println("\n--------- Empleado (uso de super) ---------\n");

            Empleado emp = new Empleado(
                    "Marta Ruiz",
                    35,
                    "Recursos Humanos"
            );

            emp.mostrarDetalles();
        }
    }