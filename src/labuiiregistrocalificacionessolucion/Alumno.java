/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labuiiregistrocalificacionessolucion;

/**
 * El Alumno al cual se le realiza el calculo de promedio final
 *
 * @author alopezorozco
 */
public class Alumno {

    // TODO 1: Crea dos campos, un campo de tipo String que se llame nombre
    // y un arreglo para capturar las calificaciones del alumno de tipo double
    // el nombre del campo es calificaciones Ej: private double [] calificaciones;
    private String nombre;
    private double[] calificaciones;

    // TODO 2: Crea el constructor con un parámetro de tipo String, para asignar
    // al campo nombre su valor
    // No olvides llamar al setter del campo nombre para que se validen los datos
    public Alumno(String nombre) {
        setNombre(nombre);

        //Todo 3: Inicializa  el arreglo con un tamaño de 5
        calificaciones = new double[5];
    }

    // TODO 4: Crea el getter para el campo nombre
    public String getNombre() {
        return nombre;
    }

    // TODO 5: Crea el setter para el nombre
    public void setNombre(String nombre) {

        // TODO 6: Lanza una excepción del tipo IllegalArgumentException si
        // la longitud del nombre es menor a 3 caracteres
        // mensaje: "El nombre del alumno debe ser mayor a 3 caracteres"
        if (nombre.length() < 3) {
            throw new IllegalArgumentException("El nombre del alumno debe ser mayor a 3 caracteres");
        }

        this.nombre = nombre;
    }

    // TODO 7: Crea el setter para las calificaciones
    // este método recibe dos párametros la posición donde se almacenará
    // la calificación en el arreglo y la calificación correspondiente
    // al ser un getter, el método no retorna valor
    public void setCalificacion(int posicion, double calificacion) {

        // TODO 8: Lanza una excepción del tipo
        // ArrayIndexOutOfBoundsException
        // si el valor de posición es menor que
        // 0 y mayor o igual a la longitud del arreglo
        // mensaje "La posición indicada para el arreglo no existe
        if (posicion < 0 || posicion >= calificaciones.length) {
            throw new ArrayIndexOutOfBoundsException("La posicion indicada para el arreglo no existe");
        }

        // TODO 9: Si calificacion es menor que 0 o calificacion es mayor que 10
        // lanza una excepción de tipo IllegalArgumentException con el siguiente mensaje
        // "La califcación debe estar entre 0 y 10
        if (calificacion < 0 || calificacion > 10) {
            throw new IllegalArgumentException("La califcacion debe estar entre 0 y 10");
        }

        calificaciones[posicion] = calificacion;
    }

    // TODO 10: Crea el getter para calificaciones      
    public double[] getCalificaciones() {
        return calificaciones;
    }

}
