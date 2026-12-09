/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe = "";
        do {
            // informe = String.format("%d\n" , contador);
            // informe = String.format("%s%d\n", informe, contador);

            contador = contador + 1;
            suma = suma + contador;

        } while (contador <= 10);
        System.out.printf("%s", informe);
        System.out.printf("\nLa suma es: %d\n", suma);
    }
    /*
    1)Si se ejecuta la linea 31 el valor que obitene contador con cada ciclo
    reemplaza al valor anterior y nunca se guarda
    
    2)Si se ejecuta la linea 32 los valores anterirores se van guardando a 
    medida que van avanzando los ciclos
     */
}
