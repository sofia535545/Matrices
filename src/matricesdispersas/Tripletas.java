package matricesdispersas;

import javax.swing.JOptionPane;
import static matricesdispersas.MatricesDispersas.ContarDatos;

public class Tripletas {

    private int Mtri[][];

    //crear constructor 
    public Tripletas(int N) {
        Mtri = new int[N + 1][3];
        Mtri[0][2] = N;//
    }

    //generar getter and setter 
    public int[][] getMtri() {
        return Mtri;
    }

    public void setMtri(int[][] Mtri) {
        this.Mtri = Mtri;
    }

    public int getMtri(int k, int i) {
        return Mtri[k][i];
    }

    public void setMtri(int k, int i, int d) {//k posicion de la tripleta y ya estamosn hablando de lo que debe de ir en en la matriz tripleta
        this.Mtri = Mtri;
    }
    
    
    public void Ajustar() {
        int[][] AuxMtri = new int[Mtri[0][2] + 1][3]; // mismo tamaño que Mtri
        int l = 1;

        for (int k = 1; k <= Mtri[0][2]; k++) { // <= para no perder el ultimo dato
            if (Mtri[k][2] != 0) { // Mtri[k][2] es el dato, no Mtri[0][2]
                AuxMtri[l][0] = Mtri[k][0];
                AuxMtri[l][1] = Mtri[k][1];
                AuxMtri[l][2] = Mtri[k][2];
                l++;
            }
        }

        AuxMtri[0][0] = Mtri[0][0]; // filas
        AuxMtri[0][1] = Mtri[0][1]; // columnas
        AuxMtri[0][2] = l - 1;      // cantidad de datos sin los ceros

        this.Mtri = AuxMtri; // reemplaza Mtri con la nueva sin ceros
    }
    
    public void Mostrar() {
        for (int k = 0; k <= Mtri[0][2]; k++) {
            System.out.println("|" + Mtri[k][0] + "|" + Mtri[k][1] + "|" + Mtri[k][2] + "|");
        }
    }

    public void LlenarTripletas(int Mat[][]) {
        //int[][] MatrizTripleta = new int[N + 1][3]; //se crea la tripleta 
        int k = 1;

        Mtri[0][0] = Mat.length; //filas 
        Mtri[0][1] = Mat[0].length; //columnas 

        for (int i = 0; i < Mat.length; i++) {
            for (int j = 0; j < Mat[0].length; j++) {
                if (Mat[i][j] != 0) {
                    Mtri[k][0] = i; //pasar filas
                    Mtri[k][1] = j; //pasar columanas 
                    Mtri[k][2] = Mat[i][j];
                    k++;
                }
            }
        }
    }

    public void Insertar(int N) { //vector antes para guardar
        int fil = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la fila"));
        int col = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la columna"));
        int dat = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato"));

        int[] vec = {fil, col, dat};

        int op2 = 0;

        //casos
        //1 busca si ya existe 
        for (int k = 1; k <= N; k++) {
            if (Mtri[k][0] == vec[0] && Mtri[k][1] == vec[1]) {
                int salir = 1;//tener en cuenta
                do {
                    op2 = menu2();

                    switch (op2) {
                        case 1:
                            Mtri[k][2] = dat;
                             break;

                        case 2:
                            Mtri[k][2] += dat;
                            break;

                        case 0:
                            System.out.println("Regresar al menu principal");
                            salir = 0;
                            break;

                        default:
                            System.out.println("opcion incorrecta");
                    }
                } while (salir != 0);
            } 
        }
        
        //2. no existe 
        int[][] Nmtri = new int[N + 2][3];
        Nmtri[0][0] = Mtri[0][0];
        Nmtri[0][1] = Mtri[0][1];
        Nmtri[0][2] = N + 1;
        
         int pos = N + 1; // por defecto al final
    
        for (int k = 1; k <= N; k++) {

        int filAC = Mtri[k][0];
        int colAC = Mtri[k][1];

        //MISMA FILA
        if (filAC == fil) {

            if (colAC > col && pos == N + 1) {
                pos = k;
            }
        }

        //FILA DIFERENTE
        else {

            if (filAC > fil && pos == N + 1) {
                pos = k;
            }
        }
    }
        //int Nk=1;
                   
    //insertar 
    for (int f = 1; f < pos; f++) {
                        Nmtri[f][0] = Mtri[f][0];
                        Nmtri[f][1] = Mtri[f][1];
                        Nmtri[f][2] = Mtri[f][2];
                    }
                    int l = pos;
                    Nmtri[l][0] = vec[0];
                    Nmtri[l][1] = vec[1];
                    Nmtri[l][2] = vec[2];

                    for (int f = l; f <= N; f++) {
                        Nmtri[f + 1][0] = Mtri[f][0];
                        Nmtri[f + 1][1] = Mtri[f][1];
                        Nmtri[f + 1][2] = Mtri[f][2];
                    }
        
    this.Mtri = Nmtri;
    } //cerrar insetar

    public static int menu2() {
        int op2 = Integer.parseInt(JOptionPane.showInputDialog("El dato ya existe, elige una opcion de operacion"
                + "\n1. Reemplazar por el nuevo dato"
                + "\n2. Sumar ambos datos"
                + "\n0. Salir"));
        return op2;
    }
    
        public void Eliminar(int opcion, int dato, int fil, int col) {
        switch (opcion) {
            case 1:
                int contdat = 0;
                int[][] Maux = new int[Mtri[0][2]+1][3];//matriz para guardar datos encontrados 

                for (int k = 1; k <= Mtri[0][2]; k++) {//saber cuantas veces esta el numero repetido
                    if (Mtri[k][2] == dato) {
                        Maux[contdat][0] = Mtri[k][0];
                        Maux[contdat][1] = Mtri[k][1];
                        Maux[contdat][2] = contdat + 1;
                        contdat++;
                    }
                }

                if (contdat == 0) {
                    System.out.println("El dato no fue encontrado");
                } else {
                    for (int m = 0; m < contdat; m++) {
                        System.out.println("Dato " + Maux[m][2] + " | Fila: " + Maux[m][0] + " | Columna: " + Maux[m][1]);
                    }

                    int cuantos = Integer.parseInt(JOptionPane.showInputDialog(
                            "Se encontraron " + contdat + " datos"
                            + "\n¿Cuantos desea eliminar? (1 al " + contdat + ")"
                    ));

                    if (cuantos < 1 || cuantos > contdat) {
                        System.out.println("Numero invalido");
                    } else {
                        // elimina los primeros N que pidio el usuario
                        for (int m = 0; m < cuantos; m++) {
                            for (int l = 1; l <= Mtri[0][2]; l++) {
                                if (Mtri[l][0] == Maux[m][0] && Mtri[l][1] == Maux[m][1]) {
                                    Mtri[l][0] = 0;
                                    Mtri[l][1] = 0;
                                    Mtri[l][2] = 0;
                                }
                            }
                        }
                        System.out.println("Se eliminaron " + cuantos + " datos");
                        Ajustar();
    }
                }
                break;
            case 2:
                int encontrar = 0;
                for (int k = 1; k <= Mtri[0][2]; k++) {
                    if(Mtri[k][0] == fil && Mtri[k][1] == col){
                        Mtri[k][0] = 0;
                        Mtri[k][1] = 0;
                        Mtri[k][2] = 0;
                        encontrar = 1;                       
                    }
                }
                
                if(encontrar == 1){                   
                    System.out.println("Datos eliminador y organizados");
                    Ajustar(); //llamar metodo para quitar los ceros que quedan al eliminar 
                }else{
                    System.out.println("El dato no fue encontrado");
                }
                              
                break;
            case 0:
                System.out.println("Salir del programa");
                break;
            default:
                System.out.println("Opcion incorrecta");
        }

    } 
        
        public void Sumafilas(){
            int[] sumafilas = new int [Mtri[0][0]];//vector para guardar resultados
            for (int k = 1; k <= Mtri[0][2]; k++) {
                for (int f = 0; f < Mtri[0][0]; f++) {
                    if (Mtri[k][0] == f) {  // si el dato pertenece a esa fila
                        sumafilas[f] += Mtri[k][2];
                    }
                }
            }
            
            for (int f = 0; f < Mtri[0][0]; f++) {
                System.out.println("Suma fila " + f + " = " + sumafilas[f]);
            }
            
        }
        
        public void Sumacolumnas(){
            int[] sumacolumnas = new int [Mtri[0][1]];//vector para guardar resultados
            for (int k = 1; k <= Mtri[0][2]; k++) {
                for (int f = 0; f < Mtri[0][1]; f++) {
                    if (Mtri[k][1] == f) {  // si el dato pertenece a esa fila
                        sumacolumnas[f] += Mtri[k][2];
                    }
                }
            }
            
            for (int f = 0; f < Mtri[0][1]; f++) {
                System.out.println("Suma columna " + f + " = " + sumacolumnas[f]);
            }
        }
        
        public void Sumamatrices() {
    int Mat2[][] = MatricesDispersas.generarMatrizDispersa(4, 4, 80);
    
    Tripletas T2 = new Tripletas(ContarDatos(Mat2));
    T2.LlenarTripletas(Mat2);
    System.out.println("Matriz 2");
    MatricesDispersas.mostrarMatriz(Mat2);
    T2.Mostrar();
    
    int i = 1;
    int j = 1;
    int k = 1;
    int Tam = Mtri[0][2] + T2.getMtri(0, 2);
    int[][] Rmat = new int[Tam + 1][3];
    Rmat[0][0] = Mtri[0][0];
    Rmat[0][1] = Mtri[0][1];
    
    while(i <= Mtri[0][2] || j <= T2.getMtri(0, 2)) {
        if(i <= Mtri[0][2] && j <= T2.getMtri(0, 2)) {
            
            if(Mtri[i][0] == T2.getMtri(j, 0) && Mtri[i][1] == T2.getMtri(j, 1)) {
                if(Mtri[i][2] + T2.getMtri(j, 2) != 0) {
                    Rmat[k][0] = Mtri[i][0];
                    Rmat[k][1] = Mtri[i][1];
                    Rmat[k][2] = Mtri[i][2] + T2.getMtri(j, 2); // suma
                    k++;
                }
                i++;
                j++;
                
            } else {
                if(Mtri[i][0] == T2.getMtri(j, 0)) { // misma fila
                    Rmat[k][0] = Mtri[i][0];
                    if(Mtri[i][1] > T2.getMtri(j, 1)) { // columna T2 menor
                        Rmat[k][1] = T2.getMtri(j, 1);
                        Rmat[k][2] = T2.getMtri(j, 2);
                        k++;
                        j++;
                    } else { // columna T1 menor
                        Rmat[k][1] = Mtri[i][1]; // i no j
                        Rmat[k][2] = Mtri[i][2]; // i no j
                        k++;
                        i++;
                    }
                } else { // filas diferentes
                    if(Mtri[i][0] > T2.getMtri(j, 0)) { // fila T2 menor
                        Rmat[k][0] = T2.getMtri(j, 0);
                        Rmat[k][1] = T2.getMtri(j, 1);
                        Rmat[k][2] = T2.getMtri(j, 2);
                        k++;
                        j++;
                    } else { // fila T1 menor
                        Rmat[k][0] = Mtri[i][0]; // i no j
                        Rmat[k][1] = Mtri[i][1]; // i no j
                        Rmat[k][2] = Mtri[i][2]; // i no j
                        k++;
                        i++;
                    }
                }
            }
            
        } else { // una de las dos se acabo
            if(i <= Mtri[0][2]) { // quedan datos en T1
                Rmat[k][0] = Mtri[i][0]; // i no j
                Rmat[k][1] = Mtri[i][1]; // i no j
                Rmat[k][2] = Mtri[i][2]; // i no j
                k++;
                i++;
            } else { // quedan datos en T2
                Rmat[k][0] = T2.getMtri(j, 0);
                Rmat[k][1] = T2.getMtri(j, 1);
                Rmat[k][2] = T2.getMtri(j, 2);
                k++;
                j++;
            }
        }
    }
    
    Rmat[0][2] = k - 1;
    
    System.out.println("--Resultados--");
    for(int m = 0; m <= Rmat[0][2]; m++) { // hasta Rmat[0][2] no Rmat.length
        System.out.println("|" + Rmat[m][0] + "|" + Rmat[m][1] + "|" + Rmat[m][2] + "|");
    }
}
      
        public int[][] convertirAMatrizCompleta() {

    int filas = Mtri[0][0];
    int columnas = Mtri[0][1];
    int datos = Mtri[0][2];

    int[][] matriz = new int[filas][columnas];

    for (int k = 1; k <= datos; k++) {
        int i = Mtri[k][0];
        int j = Mtri[k][1];
        int valor = Mtri[k][2];

        matriz[i][j] = valor;
    }

    return matriz;
}

        public Tripletas Multiplicacionmatrices(Tripletas otra) {
            int Mat2[][] = MatricesDispersas.generarMatrizDispersa(4, 4, 80);
    
    Tripletas T2 = new Tripletas(ContarDatos(Mat2));
    T2.LlenarTripletas(Mat2);
    System.out.println("Matriz 2");
    MatricesDispersas.mostrarMatriz(Mat2);
    T2.Mostrar();

    int filasA = this.Mtri[0][0];
    int columnasA = this.Mtri[0][1];

    int filasB = otra.getMtri(0, 0);
    int columnasB = otra.getMtri(0, 1);

    if (columnasA != filasB) {
        System.out.println("No se pueden multiplicar matrices");
        return null;
    }

    int[][] a = this.convertirAMatrizCompleta();
    int[][] b = otra.convertirAMatrizCompleta();

    int[][] resultado = new int[filasA][columnasB];

    for (int i = 0; i < filasA; i++) {
        for (int j = 0; j < columnasB; j++) {
            int suma = 0;

            for (int k = 0; k < columnasA; k++) {
                suma += a[i][k] * b[k][j];
            }

            resultado[i][j] = suma;
        }
    }

    int cantidad = 0;

    for (int i = 0; i < filasA; i++) {
        for (int j = 0; j < columnasB; j++) {
            if (resultado[i][j] != 0) {
                cantidad++;
            }
        }
    }

    Tripletas res = new Tripletas(cantidad);

    int k = 1;
    res.setMtri(0, 0, filasA);
    res.setMtri(0, 1, columnasB);
    res.setMtri(0, 2, cantidad);

    for (int i = 0; i < filasA; i++) {
        for (int j = 0; j < columnasB; j++) {
            if (resultado[i][j] != 0) {
                res.setMtri(k, 0, i);
                res.setMtri(k, 1, j);
                res.setMtri(k, 2, resultado[i][j]);
                k++;
            }
        }
    }

    return res;
}
        
        /*
    public void Multiplicacionmatrices() {
        int Mat2[][] = MatricesDispersas.generarMatrizDispersa(4, 4, 80);
        Tripletas T2 = new Tripletas(ContarDatos(Mat2));
        T2.LlenarTripletas(Mat2);
        System.out.println("Matriz 2");
        T2.Mostrar();

        int filasA = Mtri[0][0];
        int columnasA = Mtri[0][1];

        int filasB = T2.getMtri(0, 0);
        int columnasB = T2.getMtri(0, 1);

// VALIDACIÓN 
        if (columnasA != filasB) {
            System.out.println("Dimensiones no coinciden, se ajustaran");
        }

// RANGO DE TRABAJO (AJUSTE REAL)
// int n = Math.min(columnasA, filasB);
        int n;

        if (columnasA < filasB) {
            n = columnasA; // recorto B
        } else {
            n = filasB;    // recorto A
        }

// MATRIZ RESULTADO
        int[][] Rmat = new int[filasA + 1][columnasB + 1];

        Rmat[0][0] = filasA;
        Rmat[0][1] = columnasB;

// MULTIPLICACIÓN CON TRIPLETAS
        for (int i = 1; i <= Mtri[0][2]; i++) {

            for (int j = 1; j <= T2.getMtri(0, 2); j++) {

                // condición clave de dispersas
                if (Mtri[i][1] == T2.getMtri(j, 0) && Mtri[i][1] < n && T2.getMtri(j, 0) < n) {

                    int fila = Mtri[i][0];
                    int col = T2.getMtri(j, 1);

                    Rmat[fila][col] += Mtri[i][2] * T2.getMtri(j, 2);
                }
            }
        }
// MOSTRAR RESULTADO
        
        System.out.println("--Resultados--");
    for(int m = 0; m <= Rmat[0][2]; m++) { // hasta Rmat[0][2] no Rmat.length
        System.out.println("|" + Rmat[m][0] + "|" + Rmat[m][1] + "|" + Rmat[m][2] + "|");
    }
    }
       
        */
        
      
}//cerrar clase 

