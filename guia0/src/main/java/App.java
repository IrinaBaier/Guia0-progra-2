import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        ///16
        //ejercicio16(teclado);
        ///17
        //ejercicio17(teclado);
        ///18
        //ejercicio18(teclado);
        ///19

        ///20
        //int total = ejercicio20(teclado);
        //System.out.println("La suma de todos los naturales hasta tu número es: " + total);
        ///21

    }

    /*
    16. Realizar un programa que lea tres números enteros H, M, S que
    contienen hora, minutos y segundos respectivamente, y comprueba si la
    hora que indican es una hora válida.
     */
    public static void  ejercicio16(Scanner teclado){
        int H, M, S;
        do{
            System.out.println("Ingrese la hora:");
            H = teclado.nextInt();
            System.out.println("Ingrese los minutos:");
            M = teclado.nextInt();
            System.out.println("Ingrese los segundos:");
            S = teclado.nextInt();
            if(H > 24 || H < 0 || M > 59 || M < 0 || S > 59 || S < 0) System.out.println("No has ingresado una hora válida :(");
        }while(H > 24 || H < 0 || M > 59 || M < 0 || S > 59 || S < 0);

        System.out.println(H + " hs " + M + " minutos " + S + " segundos, es una hora válida");

    }

    /*
    17. Realizar un programa Java que pida por teclado el nombre, edad y
    salario de una persona, y muestra el salario dependiendo de:
    ● Si es menor de 16 no tiene edad para trabajar
    ● Entre 19 y 50 años el salario es un 5 por ciento más
    ● Entre 51 y 60 años el salario es un 10 por ciento más
    ● Si es mayor de 60 el salario es un 15 por ciento más
     */

    public static void ejercicio17(Scanner teclado){
        String nombre;
        int edad, salario;
        System.out.println("ingresá tu nombre");
        nombre = teclado.nextLine();
        do {
            System.out.println("ingresá tu edad");
            edad = teclado.nextInt();
            if(edad <0 || edad > 125) {
                System.out.println("Ups, te equivocaste");
            }
        }while(edad <0 || edad > 125);
        do{
            System.out.println("ingrese su salario");
            salario = teclado.nextInt();
            if(salario < 1) System.out.println("Ups, te equivocaste");
        }while (salario < 1);

        if(edad < 16){
            System.out.println("No tenés edad para trabajar, " + nombre + ", andá a jugar a la Play");
        } else if (edad <= 50 && edad >19) {
            System.out.println(nombre + " tu salario no es $" + salario + " sino, $" + (salario * 1.05));
        } else if (edad <= 60 && edad >50) {
            System.out.println(nombre + " tu salario no es $" + salario + " sino, $" + (salario * 1.1));
        } else if (edad > 60) {
            System.out.println(nombre + " tu salario no es $" + salario + " sino, $" + (salario * 1.15));
        }else {
            System.out.println(nombre + " efectivamente su salario es de " + salario);
        }
    }

    /*
    18. Crea un programa que pida al usuario su altura y su peso, y muestre por
    pantalla su índice de masa corporal y si se encuentra en un rango
    saludable peso / altura en mts al cuadrado
     */

    public static void ejercicio18(Scanner teclado){
        double peso, altura, imc;

        System.out.println("ingresa tu peso en kg");
        peso = teclado.nextDouble();

        System.out.println("ingresa tu altura em mts");
        altura = teclado.nextDouble();

        imc = peso / (altura * altura);
        imc = (double) Math.round(imc*10) / 10;

        System.out.println("Su índice de masa corporal es de: " + imc);
        if(imc < 18){
            System.out.println("Su peso es bajo");
        }else if(imc > 25 && imc <= 30){
            System.out.println("Está excedido de peso");
        }else if(imc > 30 && imc <= 35){
            System.out.println("Usted tiene obesidad grado I");
        }else if(imc > 35 && imc <= 40){
            System.out.println("Usted tiene obesidad grado II");
        }else if(imc > 40){
            System.out.println("Usted tiene obesidad grado III");
        }else{
            System.out.println("Su peso se encuentra en un rango saludable");
        }
    }

    /*
    19. Realizar un programa Java que calcule el promedio de un arreglo de
    números enteros. Realizar variantes con arreglos ya inicializados e ingreso
    por teclado.
    */
    public static void calcularPromedio(){

    }
    /*
    20. Realizar un programa Java que solicite un número al usuario y calcule la
    suma de todos los números naturales, hasta el número recibido inclusive.
    */
    public static int ejercicio20(Scanner teclado){
      int res=0, num;
        System.out.println("Ingrese un número:");
        num = teclado.nextInt();
        for(int i = 1; i <=num; i++){
            res += i;
        }
        return res;
    };

    /*
    21. Realizar un programa Java que lea 20 temperaturas correspondientes a
    un mes y calcule el maximo, el minimo y el promedio. Utilizar un array
    double
     */
}
