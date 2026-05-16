package Tarea1;

import java.util.Scanner;

public class Tarea1 {
    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);

        int Opcion;
        System.out.println("========= MENU PRINCIPAL =========");

        System.out.println("1. Calculadora basica");
        System.out.println("2. Numero par o impar");
        System.out.println("3. Tabla de multiplicar");
        System.out.println("4. Contador de vocales");
        System.out.println("5. Promedio de notas");
        System.out.println("6. Clase Estudiante");
        System.out.println("7. Cuenta bancaria");
        System.out.println("8. Herencia de vehiculos");
        System.out.println("9. Matriz 3x3");
        System.out.println("10. Sistema basico de inventario");
        System.out.println("11. Salir de la aplicacion");

        System.out.println("Seleccione una opcion:");
        Opcion = Scan.nextInt();

        switch (Opcion) {
            case 1:
                Calculador p1 = new Calculador();
                p1.calculadora();

                break;

            case 2:
                NumeroParOImpar p2 = new NumeroParOImpar();
                p2.ParOImpar();

                break;
            case 3:
                TablaMultiplicion p3 = new TablaMultiplicion();
                p3.Muliplicacion();

                break;

            case 4:
                Vocales p4 = new Vocales();
                p4.Vocal();

                break;
            case 5:
                Promedio p5 = new Promedio();
                p5.promedio();

                break;

            case 6:
                Estudiante p6 = new Estudiante("Euwin", 21, "2023-0591");
                p6.estudiante();
                break;
            case 7:
                Banco p7 = new Banco("Euwin", "202578924", "20,000$");
                p7.Banco();

                break;

            case 8:
                Coductor p8 = new Coductor("Kia", "4 Cilindro", "azul", "Juan");
                p8.vehiculo();
                p8.pasajero();
                break;
            case 9:
                Matriz p9 = new Matriz();
                p9.matriz();

                break;

            case 10:
                Inventario p10 = new Inventario("CocaCola", 20, 2);
                p10.MostrarInventario();
                break;
            case 11:
                System.out.println("Cerrando el programa");
                break;

            default:
                System.out.println("Opcion no reconocido ");

        }

        Scan.close();

    }

}

// ---------------------------------------
// calculadora

class Calculador {

    void calculadora() {
        Scanner Leer = new Scanner(System.in);
        int opcion;
        System.out.println("===== CALCULADORA =====");
        System.out.println("Ingrese Dos numero");

        int Numero1 = Leer.nextInt();
        int Numero2 = Leer.nextInt();
        System.out.println("Seleccione una opcion:");
        System.out.println("---------------------------");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
        opcion = Leer.nextInt();

        switch (opcion) {
            case 1:
                int suma = Numero1 + Numero2;
                System.out.println("El Resultador es : " + suma);
                break;
            case 2:
                int Resta = Numero1 - Numero2;
                System.out.println("El resultado es : " + Resta);
                break;
            case 3:
                int Multiplicacion = Numero1 * Numero2;
                System.out.println("El resultador es: " + Multiplicacion);
                break;

            case 4:
                int Dividir = Numero1 / Numero2;
                if (Numero1 < Numero2) {
                    System.out.println("No se puede dividir");
                } else {
                    System.out.println("El resultado es : " + Dividir);
                }
                break;

            default:
                System.out.println("opcion Incorrecto");

        }
        Leer.close();

    }
}

// -------------------------------------------------------------
// Clase de numero si son Par o Impar

class NumeroParOImpar {

    void ParOImpar() {
        Scanner Escaneo = new Scanner(System.in);
        System.out.println("Ingrese un Numero ");

        int numero = Escaneo.nextInt();

        if (numero % 2 == 0) {

            System.out.println(" Es Par");
        } else {
            System.out.println(" Es Impar");
        }
        ;
        
        Escaneo.close();
    }

}
// -----------------------------------
// clase de primedio de notas
// -------------------------------------------------------
// clase de Mutiplicion

class TablaMultiplicion {

    void Muliplicacion() {
        System.out.println("Ingrese una Numero Para ver tabla de Multiplicacion");

        Scanner Escaneo = new Scanner(System.in);

        int numero = Escaneo.nextInt();
        for (int i = 1; i < 11; i++) {
            System.out.println(numero + "*" + i + "=" + (numero * i));
        }
        Escaneo.close();
    }
}

class Vocales {

    void Vocal() {
        Scanner Escaneo = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String Palabra = Escaneo.nextLine();
        int Contar = 0;
        for (int i = 0; i < Palabra.length(); i++) {
            char letra = Palabra.charAt(i);
            if (letra == 'A' || letra == 'E' || letra == 'i' || letra == 'O' || letra == 'U') {

                Contar++;
            }

        }
        System.out.print("El numero de vocales son: " + Contar);
        Escaneo.close();

    }

}

class Promedio {

    void promedio() {

        Scanner Escaniar = new Scanner(System.in);
        System.out.print("Ingrese la Primera Nota: ");
        int Nota1 = Escaniar.nextInt();
        System.out.print("Ingrese la Segunda Nota: ");
        int Nota2 = Escaniar.nextInt();

        double Promedio = (Nota1 + Nota2) / 2;
        System.out.print("El promedio es :" + Promedio);

        Escaniar.close();

    }

}

class Estudiante {

    String Nombre;
    int Edad;
    String Matricula;

    Estudiante(String N, int E, String M) {
        Nombre = N;
        Edad = E;
        Matricula = M;

    }

    void estudiante() {

        Estudiante E = new Estudiante("Euwin", 21, "2023-0591");
        System.out.println("Nombre : " + E.Nombre);
        System.out.println("Edad : " + E.Edad);
        System.out.println("Matricula : " + E.Matricula);
    }
}
// ----------------------------------------------------------
// Cuenta de banco

class Banco {

    String Nombre;
    String Cuenta;
    String Monto;

    Banco(String n, String C, String m) {
        Nombre = n;
        Cuenta = C;
        Monto = m;
    }

    void Banco() {
        Banco p1 = new Banco("Euwin", "202578924", "20,000$");

        System.out.println("Nombre : " + p1.Nombre);
        System.out.println("Numero de cuenta : " + p1.Cuenta);
        System.out.println("Monto : " + p1.Monto);

    }

}

// Clase Herencia
class Vehiculo {

    String Marca;
    String Cilindraje;
    String Color;

    Vehiculo(String M, String C, String Co) {

        Marca = M;
        Cilindraje = C;
        Color = Co;
    }

}

class Coductor extends Vehiculo {

    String Pasajero;

    Coductor(String M, String C, String Co, String p) {
        super(M, C, Co);
        Pasajero = p;
    }

    void vehiculo() {

        Vehiculo p1 = new Vehiculo("Kia ", "4 Cilindro", "azul");
        System.out.println(Marca);
        System.out.println(Color);
        System.out.println(p1.Cilindraje);
    }

    void pasajero() {

        System.out.println("Pasajero Montado");
    }

}

// -----------------------------------------
// Matriz
class Matriz {
    void matriz() {
        int[][] Matriz = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        for (int i = 0; i < Matriz.length; i++) {

            for (int j = 0; j < Matriz[i].length; j++) {

                System.out.print(Matriz[i][j]);
            }
            System.out.println();

        }
    }

}
// ------------------------
// Inventario

class Inventario {

    String Producto;
    int Precio;
    int Cantidad;

    Inventario(String P, int Pr, int C) {
        Producto = P;
        Precio = Pr;
        Cantidad = C;

    }

    void MostrarInventario() {
        Inventario p1 = new Inventario("CocaCola", 20, 2);
        System.out.println("Nombre del producto : " + p1.Producto);
        System.out.println("Precio : " + p1.Precio + "$");
        System.out.println("Cantidad Disponible : " + p1.Cantidad);

    }

}
