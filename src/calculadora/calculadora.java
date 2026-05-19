package calculadora;

import java.awt.desktop.OpenFilesEvent;
import java.util.Scanner;

public class calculadora {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       //declaracion de variables;
		int num1,num2,resultado;
		Scanner sc = new Scanner(System.in);
		System.out.println("*****operaciones*****");
		System.out.println("1.suma");
		System.out.println("2.resta");
		System.out.println("3.multiplicacion");
		System.out.println("4.division");
		System.out.println("ingrese el numero de la operaccion a operar");
		int op = sc.nextInt();
		
		switch(op) {
		
		case 1:
			System.out.println("ingrese el primer numero");
			num1 = sc.nextInt();
			System.out.println("ingrese el segundo numero");
			num2 = sc.nextInt();
			resultado = num1 + num2;
			System.out.println("el resultado de la suma es: " + resultado);
			break;
			
			case 2:
				System.out.println("ingrese el primer numero");
				num1 = sc.nextInt();
				System.out.println("ingrese el segundo numero");
				num2 = sc.nextInt();
				resultado = num1 - num2;
				System.out.println("el resultado de la resta es: " + resultado);
				break;
				
				case 3:
					System.out.println("ingrese el primer numero");
					num1 = sc.nextInt();
					System.out.println("ingrese el segundo numero");
					num2 = sc.nextInt();
					resultado = num1 * num2;
					System.out.println("el resultado de la multiplicacion es: " + resultado);
					break;
					
					
					case 4:
						System.out.println("ingrese el primer numero");
						num1 = sc.nextInt();
						System.out.println("ingrese el segundo numero");
						num2 = sc.nextInt();
						if(num2 == 0) {
							System.out.println("no se puede dividir entre cero");
						}else {
							resultado = num1 / num2;
							System.out.println("el resultado de la division es: " + resultado);
						}
						break;
						
						
						
							
							default:
								System.out.println("opcion no valida");
								break;
								
		}
		
		
		
							
				}
				
						
	}


