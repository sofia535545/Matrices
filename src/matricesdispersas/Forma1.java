
package matricesdispersas;

import javax.swing.JOptionPane;

public class Forma1 {
    //Atributos

    private Nodo Punta;

//Constructor
    public Forma1() {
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

    public void Paso1(int n, int m) {//creacion del nodo punta y de los registros cabeza
        int May = 0;
        Nodo p, x;

        x = new Nodo(n, m, 0);

        if (Punta == null) {
            Punta = x;
            Punta.setLiga(Punta);
        }

        if (n > m) { //para saber cuantos registros cabezas debe de hacer de manera vertical, porque hay que mirar dependiendo de los dos para saber que cantidad poner
            May = n;
        } else {
            May = m;
        }

        p = Punta; //creo nodo para recorrer 

        for (int i = 0; i < May; i++) {//creacion de los nodos con registro de cabeza 
            InsertarFinal(i, i, 0);//llamado 
        }
    }

    public void Paso2(int Mat[][]) {//crea nodos de los datos y enlaza lsa filas
        Nodo p = Punta.getLiga(), q = p, x;

        for (int i = 0; i < Mat.length; i++) {//recorre filas
            for (int j = 0; j < Mat[0].length; j++) {//mira los datos de la fila
                if (Mat[i][j] != 0) {//recorre matriz dispersa debe encontrar un valor diferente de 0
                    x = new Nodo(i, j, Mat[i][j]);//crea nodo con la posicion donde fue encontrado y el dato
                    q.setLf(x); //q enlaza los nodos y p se queda en el encabezado 
                    q = x;

                }
            }
            q.setLf(p); //se enlaza la fila creada de nodos con el registro de cabeza
            p = p.getLiga();// qu avanza al siguiente registro cabeza 
            q = p; //q avanza donde esta p 
        }
    }

    public void Paso3(int Mat[][]) {
    for (int j = 0; j < Mat[0].length; j++) {
        
        // buscar cabecera de columna j
        Nodo cabCol = Punta.getLiga();
        while (cabCol != Punta && cabCol.getC() != j){
            cabCol = cabCol.getLiga();
        }
        
        Nodo ant = cabCol;
        
        // recorrer filas de arriba a abajo
        Nodo Rc = Punta.getLiga();
        while (Rc != Punta) {
            Nodo p = Rc.getLf();
            while (p != Rc) {
                if (p.getC() == j) {
                    ant.setLc(p);
                    ant = p;
                }
                p = p.getLf();
            }
            Rc = Rc.getLiga();
        }
        
        // cerrar circular
        ant.setLc(cabCol);
    }
}

    public void InsertarFinal(int f, int c, int d) {
        Nodo x = new Nodo(f, c, d);  // crear nodo
        Nodo p = Punta;

        while (p.getLiga() != Punta) // llegar al último
        {
            p = p.getLiga();
        }
        p.setLiga(x);      // último apunta al nuevo
        x.setLiga(Punta);  // nuevo apunta a Punta
    }

//operaciones 
    public void Mostrar() {
        String resultado = "";
    
    // mostrar punta
    resultado += "Punta(" + Punta.getF() + "," + Punta.getC() + ")\n";
    
    Nodo Rc = Punta.getLiga();

    while (Rc != Punta) {
        resultado += "Cab(" + Rc.getF() + "," + Rc.getC() + ")->";
        
        Nodo p = Rc.getLf();
        while (p != Rc) {
            resultado += "(" + p.getF() + "," + p.getC() + ")=" + p.getDato();
            p = p.getLf();
        }       
        resultado += "\n";//me da el cierre
        Rc = Rc.getLiga();
    }      
        System.out.println(resultado);
    }

    
    public void Insertar() {
    int fil = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la fila"));
    int col = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la columna"));
    int dat = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato"));

    Nodo Rc = Punta.getLiga();
    while (Rc != Punta) {
        Nodo p = Rc.getLf();
        while (p != Rc) {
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
                        default: JOptionPane.showMessageDialog(null, "Opción incorrecta.");
                    }
                } while (opcion != 1 && opcion != 2 && opcion != 0);
                return;
            }
            p = p.getLf();
            }
            Rc = Rc.getLiga();
        }

        InsertarNodo(fil, col, dat);
    }

    public void InsertarNodo(int fil, int col, int dat) {
        if (dat == 0) {
            return;//evitar insertar basura
        }
        Nodo x = new Nodo(fil, col, dat);
        x.setLf(x);
        x.setLc(x);

        Nodo cabFila = Punta.getLiga();
        while (cabFila != Punta && cabFila.getF() != fil) {
            cabFila = cabFila.getLiga();
        }

        // Si no existe, crearla y enlazarla circularmente
        if (cabFila == Punta) {
            InsertarFinal(fil, fil, 0);
            cabFila = Punta.getLiga();
            while (cabFila.getF() != fil) {
                cabFila = cabFila.getLiga();
            }
            cabFila.setLf(cabFila); // ← cierre circular Lf a sí mismo
            cabFila.setLc(cabFila); // ← cierre circular Lc a sí mismo
        }
        Nodo ant = cabFila;
        Nodo act = cabFila.getLf();
        while (act != cabFila && act.getC() < col) {
            ant = act;
            act = act.getLf();
        }
        ant.setLf(x);
        x.setLf(act);

        Nodo cabCol = Punta.getLiga();
        while (cabCol != Punta && cabCol.getC() != col) {
            cabCol = cabCol.getLiga();
        }
        // Si no existe, crearla y enlazarla circularmente
        if (cabCol == Punta) {
            InsertarFinal(col, col, 0);
            cabCol = Punta.getLiga();
            while (cabCol.getC() != col) {
                cabCol = cabCol.getLiga();
            }
            cabCol.setLf(cabCol); // ← cierre circular Lf a sí mismo
            cabCol.setLc(cabCol); // ← cierre circular Lc a sí mismo
        }
        Nodo antC = cabCol;
        Nodo actC = cabCol.getLc();
        while (actC != cabCol && actC.getF() < fil) {
            antC = actC;
            actC = actC.getLc();
        }
        antC.setLc(x);
        x.setLc(actC);
    }

    public void Eliminar(int opcion, int dato, int fil, int col) {

            switch (opcion) {
                case 1:
                    Nodo Rc = Punta.getLiga();
                    Nodo p = Punta.getLiga();
                    int cont = 0;
                    String Resultado = "Datos encontrados:\n ";

                    while (Rc != Punta) {
                        p = Rc.getLf();

                        while (p != Rc) {
                            //mostrar a el usuario los datos encontrados
                            if (p.getDato() == dato) {
                                cont++;
                                Resultado += "|" + cont + "|   Fila" + p.getF() + ",  Columna " + p.getC() + " Dato  " + p.getDato() + "\n";
                            }
                            p = p.getLf();
                        }//cierre segundo while
                        Rc = Rc.getLiga();
                    }//cierre de while

                    if (cont == 0) {
                        System.out.println("No se encontraron datos");
                    } else {
                        Resultado += "\nSelecciona el dato que deseas eliminar";
                        int Eleccion = Integer.parseInt(JOptionPane.showInputDialog(Resultado));

                        //REcorrer nuevamente para eliminar dato
                        Nodo Rc2 = Punta.getLiga();
                        Nodo q = Punta.getLiga();                       
                        cont = 0;
                        boolean encontrado = false;

                        while (Rc2 != Punta && !encontrado) {
                            Nodo r = Rc2;
                            p = Rc2.getLf();

                            while (p != Rc2 && !encontrado) {
                                if (p.getDato() == dato) {
                                    cont++;
                                    if (cont == Eleccion) {
                                        q = p.getLf();
                                        //liga fila
                                        r.setLf(q);

                                        //liga columna
                                        Nodo Ligc = Punta.getLiga();

                                        while (Ligc != Punta && Ligc.getC() != p.getC()) {
                                            Ligc = Ligc.getLiga();
                                        }
                                        
                                        Nodo rC = Ligc;
                                        q = p.getLc();

                                            while (rC.getLc() != p && rC.getLc() != Ligc) { // recorre HASTA que el siguiente de r sea p
                                            rC = rC.getLc();        // ahi r SI es el anterior de p
                                        }
                                        rC.setLc(q);
                                        
                                        encontrado = true;
                                    }
                                    
                                }
                                r = p;
                                p = p.getLf();
                            }
                            Rc2 = Rc2.getLiga();
                        }
                    }
                    
                    break;
                case 2:
                    
                    Nodo Rcase2 = Punta.getLiga();
                    Nodo p2 = Punta.getLiga();
                    Nodo q2 = Punta.getLiga();
                    boolean encontrado = false;

                    while (Rcase2 != Punta && !encontrado) {
                        Nodo r = Rcase2;
                        p2 = Rcase2.getLf();

                        while (p2 != Rcase2 && !encontrado) {
                            //mostrar a el usuario los datos encontrados
                            if (p2.getF() == fil && p2.getC() == col) {
                                q2 = p2.getLf();
                                //liga fila
                                r.setLf(q2);

                                //liga columna
                                Nodo Ligc = Punta.getLiga();

                                while (Ligc != Punta && Ligc.getC() != p2.getC()) {
                                    Ligc = Ligc.getLiga();
                                }

                                Nodo rC = Ligc;
                                q2 = p2.getLc();

                                while (rC.getLc() != p2 && rC.getLc() != Ligc) { // recorre HASTA que el siguiente de r sea p
                                    rC = rC.getLc();        // ahi r SI es el anterior de p
                                }
                                rC.setLc(q2);

                                encontrado = true;
                            }
                            r = p2;
                            p2 = p2.getLf();
                        }//cierre segundo while
                        Rcase2 = Rcase2.getLiga();
                    }//cierre de while 
                    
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
    Nodo Rc = Punta.getLiga();
    String resultado = "";

    while (Rc != Punta) {

        if (Rc.getF() < Punta.getF()) {

            int suma = 0;
            Nodo p = Rc.getLf();

            if (p != Rc) {
                while (p != Rc) {
                    suma += p.getDato();
                    p = p.getLf();
                }
            }

            resultado += "Fila " + Rc.getF() + " Suma = " + suma + "\n";
        }

        Rc = Rc.getLiga();
    }

    System.out.println(resultado);
}
    public void Sumacolumnas() {
    Nodo Rc = Punta.getLiga();
    String resultado = "";

    while (Rc != Punta) {

        if (Rc.getC() < Punta.getC()) {

            int suma = 0;
            Nodo p = Rc.getLc();

            if (p != Rc) {
                while (p != Rc) {
                    suma += p.getDato();
                    p = p.getLc();
                }
            }

            resultado += "Columna " + Rc.getC() + " Suma = " + suma + "\n";
        }

        Rc = Rc.getLiga();
    }

    System.out.println(resultado);
}

    public void Sumamatrices() {
        int Mat2[][] = MatricesDispersas.generarMatrizDispersa(4, 4, 80);

Forma1 MdF2 = new Forma1();
MdF2.CrearMd(Mat2);

System.out.println("Matriz 2");
MatricesDispersas.mostrarMatriz(Mat2);  
MdF2.Mostrar();        
    
    Nodo Rc1 = this.getPunta().getLiga();
    Nodo Rc2 = MdF2.getPunta().getLiga();
    
    Nodo punt1 = this.getPunta().getLiga();
    Nodo punt2 = MdF2.getPunta().getLiga();
    
    int contA = 0;
    int contB = 0;
    
    //crear nodo resultante
    Forma1 Result = new Forma1();
    
    int filasA = this.getPunta().getF();
    int columnasA = this.getPunta().getC();
    
    int filasB = MdF2.getPunta().getF();
    int columnasB = MdF2.getPunta().getC();
    
    int filasResult = 0;
    int columnasResult = 0;
    
    if(filasA > filasB){
        filasResult = filasA;
    }else{
        filasResult = filasB;
    }
    
    if(columnasA > columnasB){
        columnasResult = columnasA;
    }else{
        columnasResult = columnasB;
    }
    
    Result.Paso1(filasResult, columnasResult);//crea registros cabeza 
    
    //recorrer para saber donde insertar 
    while (Rc1 != this.getPunta() || Rc2 != MdF2.getPunta()) {

        Nodo p1 = Rc1.getLf();
Nodo p2 = Rc2.getLf();

        //misma fila 
        if (Rc1 != this.getPunta() && Rc2 != MdF2.getPunta() && Rc1.getF() == Rc2.getF()) {

            while (p1 != Rc1 || p2 != Rc2) {

                // misma fila y misma columna 
                if (p1 != Rc1 && p2 != Rc2 && p1.getC() == p2.getC()) {
                    int suma = p1.getDato() + p2.getDato();
                    if (suma != 0) {
                        Result.InsertarNodo(p1.getF(), p1.getC(), suma);
                    }
                    p1 = p1.getLf();
                    p2 = p2.getLf();

                // misma fila, columna de A es menor 
                } else if (p1 != Rc1 && (p2 == Rc2 || p1.getC() < p2.getC())) {
                    Result.InsertarNodo(p1.getF(), p1.getC(), p1.getDato());
                    p1 = p1.getLf();

                // misma fila, columna de B es menor 
                } else if (p2 != Rc2 && (p1 == Rc1 || p2.getC() < p1.getC())) {
                    Result.InsertarNodo(p2.getF(), p2.getC(), p2.getDato());
                    p2 = p2.getLf();
                }
            }
            Rc1 = Rc1.getLiga();
            Rc2 = Rc2.getLiga();

        //fila de A es menor
        } else if (Rc1 != this.getPunta() && (Rc2 == MdF2.getPunta() || Rc1.getF() < Rc2.getF())) {
            while (p1 != Rc1) {
                Result.InsertarNodo(p1.getF(), p1.getC(), p1.getDato());
                p1 = p1.getLf();
            }
            Rc1 = Rc1.getLiga();

        //fila de B es menor
        } else if (Rc2 != MdF2.getPunta() && (Rc1 == this.getPunta() || Rc2.getF() < Rc1.getF())) {
            while (p2 != Rc2) {
                Result.InsertarNodo(p2.getF(), p2.getC(), p2.getDato());
                p2 = p2.getLf();
            }
            Rc2 = Rc2.getLiga();
        }
    }

    System.out.println("Resultado Suma");
    Result.Mostrar();
    }
    
}//cierre de clase forma 1


    
