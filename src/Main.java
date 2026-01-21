import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ejercicio9();
    }

    public static void ejercicio1() {
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }
    }

    public static void ejercicio2() {
        int i = 10;
        while (i >= 1) {
            System.out.println(i);
            i--;
        }
    }

    public static void ejercicio3() {
        int i = 1;
        int suma = 0;
        while (i <= 10) {
            suma += i;
            i++;
        }
        System.out.println(suma);
    }

    public static void ejercicio4() {
        int i = 1;
        while (i <= 20) {
            System.out.println(i);
            i += 2;
        }
    }

    public static void ejercicio5() {
        int i = 8;
        int fact = 1;
        while (i > 0) {
            fact *= i;
            i--;
        }
        System.out.println(fact);
    }

    public static void ejercicio6() {
        int aleatorio = new Random().nextInt(10) + 1;
        boolean acertado;
        Scanner sc = new Scanner(System.in);
        while (!acertado) {
            System.out.println("Introduce número");
            int num = sc.nextInt();
            if (num == aleatorio) {
                acertado = true;
                System.out.println("Correcto");
            } else {
                System.out.println("Incorrecto");
            }
        }
    }

    public static void ejercicio7() {
        int i = 1;
        while (i <= 50) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
            i++;
        }
    }

    public static void ejercicio8() {
        String usuario = "pepito";
        String contra = "1234";
        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduce usuario");
            String usu = sc.nextLine();
            System.out.println("Introduce contraseña");
            String psw = sc.nextLine();
            if (usu.equals(usuario) && psw.equals(contra)) {
                System.out.println("Login correcto");
                break;
            } else {
                System.out.println("Login incorrecto");
            }
        }
    }

    public static void ejercicio9() {
        String usuario = "pepito";
        String contra = "1234";
        int intentosRestantes = 3;
        while (intentosRestantes > 0) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduce usuario");
            String usu = sc.nextLine();
            System.out.println("Introduce contraseña");
            String psw = sc.nextLine();
            if (usu.equals(usuario) && psw.equals(contra)) {
                System.out.println("Login correcto");
                break;
            } else {
                System.out.println("Login incorrecto");
                intentosRestantes--;
                if (intentosRestantes == 0) {
                    System.out.println("Demasiados intentos");
                }
            }
        }
    }
}