
package Package;

import java.util.Scanner;

public class RecorridoDeArboles {

    public static void main(String[] args) {
        
        Scanner op = new Scanner(System.in);

        // Preguntamos que tipo de recorrido van a usar
        System.out.println("Que recorrido vas a utilizar ademas del In?");
        System.out.println("Pre = 1");
        System.out.println("Post = 2");
        System.out.print("Ingresa 1 o 2: ");
        
        // Aquí guardamos la opción que escogió el usuariof
        int opcion = op.nextInt();
        op.nextLine();

        // Pedimos el recorrido in (acá todavía no pasa nada con lo que escogieron)
        System.out.println("Introduce el recorrido In-order:");
        // El split hace que lo que hay en el strin arreglo se separe número por numero cada quenhay un espacio
        String[] In = op.nextLine().trim().split("\\s+");
        
        // Pedimos el otro recorrido
        System.out.println("Introduce el otro recorrido:");
        String[] PreOPost = op.nextLine().trim().split("\\s+");

        // Guardamos el espacio del que quedaron los arreglos 
        int n = In.length;
        
        // Hacemos un string arreglo del tamaño que se guardó arriba
        String[] Fila = new String[n];

        // Si se puso Preorden (opción 1)
        // Acomidamos los números en el arreglo
        if (opcion == 1) {
            for (int i = 0; i < n; i++) {
                Fila[i] = PreOPost[i];             }
        } 
        // Si puso Post orden, casi lo mismo pero hay que voltear los numeros
        else {
            for (int i = 0; i < n; i++) {
                // Con esto se voltean los números
                Fila[i] = PreOPost
                        [n - 1 - i]; 
            }
        }

        // Hacemos el arreglo para la tabla (mide n filas * n columnas)
        String[][] tabla = new String[n][n];

        // Con esto se llena toda la tabla con puntos
        for (int f = 0; f < n; f++) { 
            for (int c = 0; c < n; c++) { 
                tabla[f][c] = " . "; 
            }
        }

        // Aquí se hace el mapeo
        // Con los for´s vamos recorriendo hasta que choquen dos números en una coordenada
        for (int f = 0; f < n; f++) {
            String numeroFila = Fila[f]; // Número de la fila
            
            for (int c = 0; c < n; c++) {
                String numeroIn = In[c]; // Número de la columna
                
                // Con este comparamos si los números de la fila y la columna son iguales 
                if (numeroFila.equals(numeroIn)) {
                    // Si son iguales se quita el punto y se pone el número
                    tabla[f][c] = "(" + numeroFila + ")";
                }
            }
        }

        // Aquí se imprime la tabla
        System.out.println("Arbol reconstruido");
        
        // Imprimimos un espacio para que se alineen bien los números
        System.out.print("        "); 
        
        // Imprime el recorrido In hasta arriba
        for (int c = 0; c < n; c++) {
            System.out.printf("%-5s", In[c]); // El %-5s hace que cada número ocupe 5 espacios
        }
        
        System.out.println();
        
        //Este es para que la tabla se vea bonita c:
        System.out.println("-----------------------------------------------------------------------------------");

        // Imprimimos toda la tabla
        for (int f = 0; f < n; f++) {
            // Imprime el otro recorrido a la izqierda (con una rayita para que se vea bien la tabla)
            System.out.printf("%-5s| ", Fila[f]);
            
            // Lmprime lo que hay en las filas
            for (int c = 0; c < n; c++) {
                System.out.printf("%-5s", tabla[f][c]);
            }
            System.out.println(); 
        }
    }
}
