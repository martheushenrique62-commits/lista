package Lista1;
import java.util.Scanner;
public class Exercicio1{

	public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        java.lang.String nomeMarido, sobrenomeMarido, nomeEsposa, sobrenomeEsposa;
        int anoAtual, tempoCasados, anoCasamento;

        anoAtual = 2025;
        
         System.out.print("Informe o nome do marido: ");
        nomeMarido = entrada.nextLine();
        System.out.print("Informe o sobrenome do marido: ");
        sobrenomeMarido = entrada.nextLine();

        System.out.print("Informe o nome da esposa: ");
        nomeEsposa = entrada.nextLine();
        System.out.print("Informe o sobrenome da esposa:");
        sobrenomeEsposa = entrada.nextLine();

        System.out.print("Informe o ano de casamento: ");
        anoCasamento  = entrada.nextInt();

        tempoCasados = anoAtual - anoCasamento;

        System.out.println(
            nomeMarido + sobrenomeMarido + " é casado com " +
            nomeEsposa + sobrenomeEsposa + " desde " + anoCasamento +
            " e são casados há " + tempoCasados + " anos.");

        
    }
}
