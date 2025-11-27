package org.example;

import java.util.Scanner;

public class Main { public static void main() {

        //paso 1 simulando el cliente para pedir datos

    Scanner leer = new Scanner(System.in);

    System.out.print("Digita el nombre completo del empleado 💁‍♂️💁‍♀️: ");
    String nombres = leer.nextLine();

    System.out.print("Digite documento del empleado 📄: ");
    String documento = leer.nextLine();

    System.out.print("Digite el correo electronico del empleado 📧: ");
    String correo = leer.nextLine();

    System.out.print("Digite la dirección del empleado 🗺️: ");
    String direccion = leer.nextLine();

    System.out.print("Digiti el numero de cuenta del empleado 💳: ");
    String cuenta = leer.nextLine();

    System.out.print("Salario mensual del empleado 💵: ");
    Double salarioMensual = leer.nextDouble();

    System.out.print("Valor hora extra 🪙: ");
    Double valorHoraExtra = leer.nextDouble();

    System.out.print("Cantidad horas extra 🧮: ");
    Integer cantidadHorasExtra = leer.nextInt();

    //llamando o subscribiendo contratos con las funciones

    Double cesantias = calcular_cesantias(salarioMensual, 360);
    Double intereses = calcular_intereces_cesantias(salarioMensual);
    Double primaServicios = calcular_prima(salarioMensual, 360);
    Double vacaciones = calcular_vacaciones(salarioMensual);

    System.out.println("Cesantias: $" + cesantias);
    System.out.println("Intereses de cesanticas: $" + intereses);
    System.out.println("Prima de servicio: $" + primaServicios);
    System.out.println("Vacaciones: $" + vacaciones);

    Double totalLiquidacion = cesantias + intereses + primaServicios + vacaciones;
    System.out.println("\ntotal: $" + totalLiquidacion);

    }
    //Fabrica de funciones
     public static Double calcular_cesantias(Double salarioMensual, Integer diasTrabajados){
        Double cesantias = salarioMensual * (diasTrabajados/360);
         return cesantias;
     }

     public static Double calcular_intereces_cesantias(Double salarioMensual){
        Double intereses = salarioMensual*0.12;
        return intereses;
     }

     public static Double calcular_prima(Double salarioMensual, Integer diasTrabajados){
        Double primaServicios = salarioMensual * (diasTrabajados/360);
        return  primaServicios;
     }

     public static Double calcular_vacaciones(Double salarioMensual){
        Double vacaciones = salarioMensual * 0.5;
        return  vacaciones;

     }
}