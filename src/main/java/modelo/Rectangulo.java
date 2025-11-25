/*
 * Autor: Cristian Arias
 * Fecha y versión: 25/11/2025  |  Versión: 1.0
 * Descripción:
 * Clase modelo que representa un rectángulo con atributos base y altura.
 * Contiene métodos getters, setters y un metodo para calcular el área.
 */

// Define el paquete donde se encuentra la clase Rectangulo.
package modelo;

// Declara la clase pública Rectangulo.
public class Rectangulo {

    // Declara el atributo base del rectángulo.
    private int base;

    // Declara el atributo altura del rectángulo.
    private int altura;

    // Constructor vacío requerido para usar la clase como JavaBean.
    public Rectangulo() {
    }

    // Constructor que recibe base y altura para inicializar el rectángulo.
    public Rectangulo(int base, int altura) {
        // Asigna el valor recibido al atributo base.
        this.base = base;
        // Asigna el valor recibido al atributo altura.
        this.altura = altura;
    }

    // Metodo getter que devuelve el valor de altura.
    public int getAltura() {
        return altura;
    }

    // Metodo setter que establece un nuevo valor para altura.
    public void setAltura(int altura) {
        this.altura = altura;
    }

    // Metodo getter que devuelve el valor de base.
    public int getBase() {
        return base;
    }

    // Metodo setter que establece un nuevo valor para base.
    public void setBase(int base) {
        this.base = base;
    }

    // Metodo que calcula y devuelve el área del rectángulo.
    public double getArea(){
        // Retorna el resultado de multiplicar base por altura.
        return this.base * this.altura;
    }

}
