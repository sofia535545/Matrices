
package matricesdispersas;

import javax.swing.JOptionPane;


public class Forma2 {
    
    //Atributos
    private Nodo Punta;

//Constructor
    public Forma2() {
        this.Punta = null;
    }

    public Nodo getPunta() {
        return Punta;
    }

    public void setPunta(Nodo Punta) {
        this.Punta = Punta;
    }

    public void CrearMd(int[][] Mat) {
        Paso1(Mat.length, Mat[0].length); //cuenta las filas y luego cuenta la cantidad de datos que hay en las filas(columnas)
        Paso2(Mat);
        Paso3(Mat);
    }

    public void Paso1(int n, int m) {//creacion del nodo punta 
        Nodo p, x;

        x = new Nodo(n, m, 0);

        if (Punta == null) {//creacion de punta
            Punta = x;
        }
    }

    public void Paso2(int Mat[][]) {//crea nodos de los datos y enlaza lsa filas
        Nodo p = getPunta(), x;

        for (int i = 0; i < Mat.length; i++) {//recorre filas
            for (int j = 0; j < Mat[0].length; j++) {//mira los datos de la fila para simular las columnas
                if (Mat[i][j] != 0) {//recorre matriz dispersa debe encontrar un valor diferente de 0
                    x = new Nodo(i, j, Mat[i][j]);//crea nodo con la posicion donde fue encontrado y el dato
                    p.setLf(x); //q enlaza los nodos y p se queda en el encabezado 
                    p = x;
                }
            }
        }
        p.setLf(Punta);
    }

    public void Paso3(int Mat[][]) {//liga columna
        Nodo pC = Punta; // para ir enlazando columnas

        for (int j = 0; j < Mat[0].length; j++) { // por cada columna
            Nodo p = Punta.getLf(); // recorrer todos los nodos
            while (p != Punta) {
                if (p.getC() == j) {  // si pertenece a esta columna
                    pC.setLc(p); // enlazar
                    pC = p;      // avanzar
                }
                p = p.getLf();
            }
        }
        pC.setLc(Punta); // cerrar circular
    }

    public void InsertarFinal(int f, int c, int d) {
        Nodo x = new Nodo(f, c, d);  // crear nodo
        Nodo p = Punta;

        while (p.getLf() != Punta) // llegar al último
        {
            p = p.getLf();
        }

        p.setLf(x);      // último apunta al nuevo
        x.setLiga(Punta);  // nuevo apunta a Punta
    }

//operaciones 
    public void Mostrar() {
        String resultado = "";

        // mostrar punta
        resultado += "Punta(" + Punta.getF() + "," + Punta.getC() + "\n";

        Nodo p = Punta.getLf();
        while (p != Punta) {
            resultado += "(" + p.getF() + "," + p.getC() + ")=" + p.getDato();
            p = p.getLf();
        }
        resultado += "\n";
        resultado += ""; // cierre circular    
        System.out.println(resultado);
    }

public void Insertar() {
    int fil = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la fila"));
    int col = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la columna"));
    int dat = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato"));
    
        Nodo p = Punta.getLf();
        while (p != Punta) {
            if (p.getF() == fil && p.getC() == col) {
                int opcion;
                do {
                    opcion = Integer.parseInt(JOptionPane.showInputDialog("El dato ya existe, elige una opcion de operacion"                             
                        + "\n1. Reemplazar el dato"
                        + "\n2. Sumar los datos"
                        + "\n0. Salir"));
                    switch (opcion) {
                        case 1: p.setDato(dat); 
                        break;
                        case 2: p.setDato(p.getDato() + dat); 
                        break;
                        case 0: 
                            return;
                        default: 
                            JOptionPane.showMessageDialog(null, "Opción incorrecta.");
                    }
                } while (opcion != 1 && opcion != 2 && opcion != 0);
                return;
            }
            p = p.getLf();
        }         
    InsertarNodo(fil, col, dat); 
}
    
    public void InsertarNodo(int fil, int col, int dat) {
  Nodo x = new Nodo(fil, col, dat);

  // LIGA FILA: recorrer toda la lista en orden (fila, luego columna)
  Nodo ant = Punta;
  Nodo act = Punta.getLf();

  // avanzar mientras el nodo actual va ANTES que (fil,col)
  while (act != Punta &&
        (act.getF() < fil ||
        (act.getF() == fil && act.getC() < col))) {
    ant = act;
    act = act.getLf();
  }

  // insertar entre ant y act
  ant.setLf(x);
  x.setLf(act);

    // LIGA COLUMNA: recorrer por Lc buscando el lugar correcto en esa columna
  Nodo antC = Punta;
  Nodo actC = Punta.getLc();

  // avanzar mientras el nodo de columna va ANTES que fil
  while (actC != Punta &&
        (actC.getC() < col ||
        (actC.getC() == col && actC.getF() < fil))) {
    antC = actC;
    actC = actC.getLc();
  }

  // insertar en la liga columna
  antC.setLc(x);
  x.setLc(actC);
}


    public void Eliminar(int opcion, int dato, int fil, int col) {
       
            switch (opcion) {
                case 1:                   

                    Nodo p = Punta.getLf();
                    int cont = 0;
                    String Resultado = "Datos encontrados:\n ";

                    while (p != Punta) {
                        //mostrar a el usuario los datos encontrados
                        if (p.getDato() == dato) {
                            cont++;
                            Resultado += "|" + cont + "|   Fila" + p.getF() + ",  Columna " + p.getC() + " Dato  " + p.getDato() + "\n";
                        }
                        p = p.getLf();
                    }//cierre segundo while

                    if (cont == 0) {
                        System.out.println("No se encontraron datos");
                    } else {
                        Resultado += "\nSelecciona el dato que deseas eliminar";
                        int Eleccion = Integer.parseInt(JOptionPane.showInputDialog(Resultado));

                        //REcorrer nuevamente para eliminar dato                        
                        p = Punta.getLf();
                        Nodo r = Punta;
                        cont = 0;
                        boolean encontrado = false;

                        while (p != Punta && !encontrado) {
                            if (p.getDato() == dato) {
                                cont++;
                                if (cont == Eleccion) {

                                    //liga fila
                                    r.setLf(p.getLf());

                                    //liga columna
                                    Nodo Ligc = Punta.getLf();

                                    while (Ligc != Punta && Ligc.getC() != p.getC()) {
                                        Ligc = Ligc.getLf();
                                    }

                                    Nodo rC = Ligc;
                                    Nodo actC = Punta.getLc();

                                    while (actC != p && actC != Punta) {
                                        rC = actC;
                                        actC = actC.getLc();
                                    }
                                    rC.setLc(p.getLf());

                                    encontrado = true;
                                }
                            }
                            r = p;
                            p = p.getLf();
                        }
                    }
                    break;
                case 2:                   

                    Nodo p2 = Punta.getLf();
                    Nodo r = Punta;
                    boolean encontrado = false;

                    while (p2 != Punta && !encontrado) {
                        //mostrar a el usuario los datos encontrados
                        if (p2.getF() == fil && p2.getC() == col) {

                            //liga fila
                            r.setLf(p2.getLf());

                            //liga columna
                            Nodo rC = Punta;
                            Nodo actC = Punta.getLc();
                            while (actC != p2 && actC != Punta) {
                                rC = actC;
                                actC = actC.getLc();
                            }
                            rC.setLc(p2.getLc());

                            encontrado = true;
                        }
                        r = p2;
                        p2 = p2.getLf();
                    }//cierre segundo while                        

                    if (!encontrado) {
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

    public void Sumafilas() {
        int totalFilas = Punta.getF(); // la punta guarda n filas
        int[] sumas = new int[totalFilas];

        Nodo p = Punta.getLf();

        while (p != Punta) {

            sumas[p.getF()] += p.getDato();
            p = p.getLf();
        }
        String resultado = "";
        for (int i = 0; i < totalFilas; i++) {
            resultado += "Fila " + i + " Suma = " + sumas[i] + "\n";
        }
        System.out.println(resultado);
    }
    
    public void Sumacolumnas() {
    int totalColumnas = Punta.getC(); // la punta guarda n filas
        int[] sumas = new int[totalColumnas];

        Nodo p = Punta.getLc();

        while (p != Punta) {

            sumas[p.getC()] += p.getDato();
            p = p.getLc();
        }
        String resultado = "";
        for (int i = 0; i < totalColumnas; i++) {
            resultado += "Columna " + i + " Suma = " + sumas[i] + "\n";
        }
        System.out.println(resultado);
}

public void Sumamatrices() {
    int Mat2[][] = MatricesDispersas.generarMatrizDispersa(4, 4, 80);
    Forma2 MdF2 = new Forma2();        
    MdF2.CrearMd(Mat2);
    System.out.println("Matriz 2");
    MatricesDispersas.mostrarMatriz(Mat2);  
    MdF2.Mostrar();        

    Nodo punt1 = this.getPunta().getLf();   
    Nodo punt2 = MdF2.getPunta().getLf();   

    int filasA     = this.getPunta().getF();
    int columnasA  = this.getPunta().getC();
    int filasB     = MdF2.getPunta().getF();
    int columnasB  = MdF2.getPunta().getC();

    int filasResult    = 0;
    int columnasResult = 0;

    if (filasA > filasB) {
        filasResult = filasA;
    } else {
        filasResult = filasB;
    }

    if (columnasA > columnasB) {
        columnasResult = columnasA;
    } else {
        columnasResult = columnasB;
    }

    Forma2 Result = new Forma2();          
    Result.Paso1(filasResult, columnasResult);

    Nodo p1 = this.getPunta().getLf();     
    Nodo p2 = MdF2.getPunta().getLf();     

    while (p1 != this.getPunta() || p2 != MdF2.getPunta()) {

        // misma fila y misma columna
        if (p1 != this.getPunta() && p2 != MdF2.getPunta()
                && p1.getF() == p2.getF() && p1.getC() == p2.getC()) {
            int suma = p1.getDato() + p2.getDato();
            if (suma != 0) {
                Result.InsertarNodo(p1.getF(), p1.getC(), suma);
            }
            p1 = p1.getLf();               
            p2 = p2.getLf();               

       
        } else if (p1 != this.getPunta() && (p2 == MdF2.getPunta()
                || p1.getF() < p2.getF()
                || (p1.getF() == p2.getF() && p1.getC() < p2.getC()))) {
            Result.InsertarNodo(p1.getF(), p1.getC(), p1.getDato());
            p1 = p1.getLf();               

        
        } else if (p2 != MdF2.getPunta() && (p1 == this.getPunta()
                || p2.getF() < p1.getF()
                || (p2.getF() == p1.getF() && p2.getC() < p1.getC()))) {
            Result.InsertarNodo(p2.getF(), p2.getC(), p2.getDato());
            p2 = p2.getLf();               
        }
    }

    System.out.println("Resultado Suma");
    Result.Mostrar();
}   

}//cerrar clase forma 2