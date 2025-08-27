/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea2;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class TAREA2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        boolean continuarPrograma = true;
        
        while (continuarPrograma) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Calculadora");
            System.out.println("2. Meses del Ano");
            System.out.println("3. Descuento de un producto");
            System.out.println("4. Calculos de Geometria");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (opcion) {
                case 1:
                    calculadora(scanner);
                    break;
                case 2:
                    mesesDelAnio(scanner);
                    break;
                case 3:
                    descuentoProducto(scanner);
                    break;
                case 4:
                    calculosGeometria(scanner);
                    break;
                case 5:
                    continuarPrograma = false;
                    System.out.println("¡Gracias por usar el programa!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
        scanner.close();
    }
    
    // OPCIÓN 1: CALCULADORA
    private static void calculadora(Scanner scanner) {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("Operaciones disponibles:");
            System.out.println("S/s - Suma");
            System.out.println("R/r - Resta");
            System.out.println("P/p/M/m - Multiplicación");
            System.out.println("D/d - División");
            System.out.print("Seleccione la operación: ");
            
            char operacion = scanner.next().charAt(0);
            System.out.print("Ingrese primer número: ");
            int num1 = scanner.nextInt();
            System.out.print("Ingrese segundo número: ");
            int num2 = scanner.nextInt();
            
            double resultado = 0;
            boolean operacionValida = true;
            
            switch (Character.toLowerCase(operacion)) {
                case 's':
                    resultado = num1 + num2;
                    System.out.println("Resultado: " + num1 + " + " + num2 + " = " + resultado);
                    break;
                case 'r':
                    resultado = num1 - num2;
                    System.out.println("Resultado: " + num1 + " - " + num2 + " = " + resultado);
                    break;
                case 'p':
                case 'm':
                    resultado = num1 * num2;
                    System.out.println("Resultado: " + num1 + " * " + num2 + " = " + resultado);
                    break;
                case 'd':
                    if (num2 != 0) {
                        resultado = (double) num1 / num2;
                        System.out.println("Resultado: " + num1 + " / " + num2 + " = " + resultado);
                    } else {
                        System.out.println("Error: No se puede dividir por cero");
                    }
                    break;
                default:
                    System.out.println("Operación no válida");
                    operacionValida = false;
            }
            
            if (operacionValida) {
                System.out.print("¿Desea realizar otra operación? (si/no): ");
                String respuesta = scanner.next();
                continuar = respuesta.equalsIgnoreCase("si");
            }
        }
    }
    
    // OPCIÓN 2: MESES DEL AÑO
    private static void mesesDelAnio(Scanner scanner) {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n=== MESES DEL ANO ===");
            System.out.print("Ingrese el mes (1-12): ");
            int mes = scanner.nextInt();
            System.out.print("Ingrese el año: ");
            int anio = scanner.nextInt();
            
            String nombreMes = "";
            int dias = 0;
            
            switch (mes) {
                case 1:
                    nombreMes = "enero";
                    dias = 31;
                    break;
                case 2:
                    nombreMes = "febrero";
                    
                    if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                        dias = 29;
                    } else {
                        dias = 28;
                    }
                    break;
                case 3:
                    nombreMes = "marzo";
                    dias = 31;
                    break;
                case 4:
                    nombreMes = "abril";
                    dias = 30;
                    break;
                case 5:
                    nombreMes = "mayo";
                    dias = 31;
                    break;
                case 6:
                    nombreMes = "junio";
                    dias = 30;
                    break;
                case 7:
                    nombreMes = "julio";
                    dias = 31;
                    break;
                case 8:
                    nombreMes = "agosto";
                    dias = 31;
                    break;
                case 9:
                    nombreMes = "septiembre";
                    dias = 30;
                    break;
                case 10:
                    nombreMes = "octubre";
                    dias = 31;
                    break;
                case 11:
                    nombreMes = "noviembre";
                    dias = 30;
                    break;
                case 12:
                    nombreMes = "diciembre";
                    dias = 31;
                    break;
                default:
                    System.out.println("Mes no válido");
                    nombreMes = "inválido";
                    dias = 0;
            }
            
            if (dias > 0) {
                System.out.println(nombreMes + " tiene " + dias + " días");
            }
            
            System.out.print("¿Desea consultar otro mes? (si/no): ");
            String respuesta = scanner.next();
            continuar = respuesta.equalsIgnoreCase("si");
        }
    }
    
    // OPCIÓN 3: DESCUENTO DE PRODUCTO
    private static void descuentoProducto(Scanner scanner) {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n=== DESCUENTO DE PRODUCTO ===");
            System.out.print("Ingrese el monto de la compra: Q");
            double monto = scanner.nextDouble();
            
            double descuento = 0;
            double porcentaje = 0;
            
            if (monto < 500) {
                descuento = 0;
                porcentaje = 0;
            } else if (monto <= 1000) {
                porcentaje = 5;
                descuento = monto * 0.05;
            } else if (monto <= 7000) {
                porcentaje = 11;
                descuento = monto * 0.11;
            } else if (monto <= 15000) {
                porcentaje = 18;
                descuento = monto * 0.18;
            } else {
                porcentaje = 25;
                descuento = monto * 0.25;
            }
            
            double precioFinal = monto - descuento;
            
            System.out.println("Monto original: Q" + monto);
            System.out.println("Descuento (" + porcentaje + "%): Q" + descuento);
            System.out.println("Precio final: Q" + precioFinal);
            
            System.out.print("¿Desea calcular otro descuento? (si/no): ");
            String respuesta = scanner.next();
            continuar = respuesta.equalsIgnoreCase("si");
        }
    }
    
    // OPCIÓN 4: CÁLCULOS DE GEOMETRÍA
    private static void calculosGeometria(Scanner scanner) {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n=== CALCULOS DE GEOMETRIA ===");
            System.out.println("Figuras disponibles: cuadrado, rectángulo, triángulo");
            System.out.print("Ingrese el nombre de la figura: ");
            String figura = scanner.next().toLowerCase();
            
            switch (figura) {
                case "cuadrado":
                    System.out.print("Ingrese el lado del cuadrado: ");
                    double lado = scanner.nextDouble();
                    double perimetroCuadrado = 4 * lado;
                    double areaCuadrado = lado * lado;
                    System.out.println("Perímetro del cuadrado: " + perimetroCuadrado);
                    System.out.println("Área del cuadrado: " + areaCuadrado);
                    break;
                    
                case "rectangulo":
                case "rectángulo":
                    System.out.print("Ingrese la base del rectángulo: ");
                    double baseRect = scanner.nextDouble();
                    System.out.print("Ingrese la altura del rectángulo: ");
                    double alturaRect = scanner.nextDouble();
                    double perimetroRect = 2 * (baseRect + alturaRect);
                    double areaRect = baseRect * alturaRect;
                    System.out.println("Perímetro del rectángulo: " + perimetroRect);
                    System.out.println("Área del rectángulo: " + areaRect);
                    break;
                    
                case "triangulo":
                case "triángulo":
                    System.out.print("Ingrese la base del triángulo: ");
                    double baseTri = scanner.nextDouble();
                    System.out.print("Ingrese la altura del triángulo: ");
                    double alturaTri = scanner.nextDouble();
                    double areaTri = (baseTri * alturaTri) / 2;
                    System.out.println("Área del triángulo: " + areaTri);
                    break;
                    
                default:
                    System.out.println("Figura no válida. Solo se permiten: cuadrado, rectángulo, triángulo");
            }
            
            System.out.print("¿Desea calcular otra figura? (si/no): ");
            String respuesta = scanner.next();
            continuar = respuesta.equalsIgnoreCase("si");
        }
    }
}
