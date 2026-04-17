
package matricesdispersas;

import javax.swing.JOptionPane;
import java.util.Random;

public class MatricesDispersas {

    private static Tripletas T2;

    public static void main(String[] args) {

        int opc = 0;
//crear matriz dispersa aleatorio 
        Random rand = new Random();

// tamaños aleatorios
        int filas = rand.nextInt(5) + 2;      // entre 2 y 6
        int columnas = rand.nextInt(5) + 2;   // entre 2 y 6

// dispersión aleatoria
        int porcentaje = rand.nextInt(50) + 50; // entre 50% y 100%

        int Mat[][] = generarMatrizDispersa(filas, columnas, porcentaje);

        int N = ContarDatos(Mat);
        Tripletas T1 = new Tripletas(N);

        //Tripletas T1 = new Tripletas(ContarDatos(Mat))
        T1.LlenarTripletas(Mat);
        T1.Mostrar();
        //T1.Insertar(N);
        
        Forma1 MdF1 = new Forma1();
        MdF1.CrearMd (Mat);
        
        Forma2 MdF2 = new Forma2();
        MdF2.CrearMd(Mat);

        do {

            opc = Menu();

            switch (opc) {
                case 1:
                    System.out.println("Mostrar");
                    System.out.println("");
                    
                    System.out.println("Solucion de tripletas");
                    T1.Mostrar();
                    
                    System.out.println("Solucion con Forma 1");
                    MdF1.Mostrar();
                    
                    System.out.println("Solucion con Forma 2");
                    MdF2.Mostrar();
                    break;

                case 2:
                    System.out.println("Insertar");
                    System.out.println("");
                    
                    System.out.println("Solucion de tripletas");
                    T1.Insertar(N);
                    Menu();
                    
                    System.out.println("Solucion con Forma 1");
                    MdF1.Insertar();
                    
                    System.out.println("Solucion con Forma 2");
                    MdF2.Insertar();
                    break;

                case 3:
                    System.out.println("Eliminar");
                    System.out.println("");
                    
                    int opcion = Integer.parseInt(JOptionPane.showInputDialog(
                            "Elige el metodo por el cual quieres eliminar"
                            + "\n1. Eliminar por dato"
                            + "\n2. Eliminar por posicion"
                            + "\n0. Salir"
                    ));

                    int dato = 0,
                     fil = 0,
                     col = 0;

                    if (opcion == 1) {
                        dato = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato que deseas eliminar"));
                    } else if (opcion == 2) {
                        fil = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la fila"));
                        col = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la columna"));
                    }

                    System.out.println("Solucion de tripletas");
                    T1.Eliminar(opcion, dato, fil, col);

                    System.out.println("Solucion con Forma 1");
                    MdF1.Eliminar(opcion, dato, fil, col);

                    System.out.println("Solucion con Forma 2");
                    MdF2.Eliminar(opcion, dato, fil, col);

                    break;

                case 4:
                    System.out.println("Suma de filas");
                    System.out.println("");
                    
                    System.out.println("Solucion de tripletas");
                    T1.Sumafilas();
                    
                    
                   System.out.println("Solucion con Forma 1");
                   MdF1.Sumafilas();
                   
                   System.out.println("Solucion con Forma 2");
                   MdF2.Sumafilas();

                    break;

                case 5:
                    System.out.println("Suma de columnas");
                    System.out.println("");
                    
                    System.out.println("Solucion de tripletas");
                    T1.Sumacolumnas();
                    
                    System.out.println("Solucion con Forma 1");
                    MdF1.Sumacolumnas();
                    
                    System.out.println("Solucion con Forma 2");
                    MdF2.Sumacolumnas();
                    
                    break;

                case 6:
                    System.out.println("Suma entre matrices");
                    System.out.println("");
                    
                    System.out.println("Solucion de tripletas");
                    T1.Sumamatrices();
                    
                    System.out.println("Solucion con Forma 1");
                    MdF1.Sumamatrices();
                    
                    System.out.println("Solucion con Forma 2");
                    MdF2.Sumamatrices();

                    break;

                case 7:
       
                    System.out.println("Multiplicacion");
                    System.out.println("");

                    System.out.println("Solucion de tripletas");

                    if (T2 != null) {
                        Tripletas resultado = T1.Multiplicacionmatrices(T2);

                        if (resultado != null) {
                            resultado.Mostrar();
                        }
                    } else {
                        System.out.println("Matriz 2 no inicializada");
    }
                    break;
                case 8:

                    break;

                case 0:
                    System.out.println("Salir del programa");
                    System.exit(0);
                    break;

                default:
                    System.out.println("opcion incorrecta");
            }
        } while (true);
    }
    //menu para que el usuario escoja la operacion que desea realiazar

    public static int Menu() {
        int opc = Integer.parseInt(JOptionPane.showInputDialog("***** Menu principal *****"
                + "\n1. Mostrar"
                + "\n2. Insertar"
                + "\n3. Eliminar dato"
                + "\n4. Suma filas"
                + "\n5. suma columnas"
                + "\n6. Sumar dos matrices"
                + "\n7. Multiplicar dos matrices "
                + "\n8. Operacion (T*F2=F1)"
                + "\n0. Salir"
                + "\nIngrese una opcion"));
        return opc;
    }//cierre de menu

    public static int ContarDatos(int[][] Mat) {
        int N = 0;

        for (int i = 0; i < Mat.length; i++) {
            for (int j = 0; j < Mat[0].length; j++) {
                if (Mat[i][j] != 0) {
                    N++;
                }

            }
        }
        return N;
    }
    
    public static int[][] generarMatrizDispersa(int filas, int columnas, int porcentajeCeros) {
    Random rand = new Random();
    int[][] Mat = new int[filas][columnas];

    for (int i = 0; i < filas; i++) {
        for (int j = 0; j < columnas; j++) {

            int prob = rand.nextInt(100);

            if (prob < porcentajeCeros) {
                Mat[i][j] = 0;
            } else {
                Mat[i][j] = rand.nextInt(9) + 1;
            }
        }
    }
    return Mat;
}
    
    public static void mostrarMatriz(int[][] Mat) {
    for (int i = 0; i < Mat.length; i++) {
        for (int j = 0; j < Mat[0].length; j++) {
            System.out.print(Mat[i][j] + " ");
        }
        System.out.println();
    }
}

}//CIERRE DE MATRICES
