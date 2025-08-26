package Lista1;
import java.util.Scanner;
public class exercício9 {
	
	

		public static void main(String[] args) {
	    
			Scanner entrada = new Scanner(System.in);

	        double R, área, P;

	        System.out.println("## Calculadora de área e perímetro de Esfera ##");
	        System.out.print("Informe o valor do raio: ");
	        R = entrada.nextDouble();

	        área = Math.PI * R * R;

	        P = 2 * Math.PI * R;

	        System.out.printf("O raio da esfera de: %.2f  tem a área de: %.2f  e o perímetro de: %.2f", R, área, P);
	    }
	}


