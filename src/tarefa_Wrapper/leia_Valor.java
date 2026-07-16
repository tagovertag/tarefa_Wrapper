package tarefa_Wrapper;
import java.util.Scanner;

public class leia_Valor {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Digite um número inteiro: ");
		
		int numeroPrimitivo = teclado.nextInt();
		
		Integer numeroWrapper = numeroPrimitivo;
		
		
		System.out.println("\n------------------------------------");
		System.out.println("Valor lido (Primitivo int): " + numeroPrimitivo);
		System.out.println("Valor convertido (Wrapper Integer) " + numeroWrapper);
		System.out.println("--------------------------------------");
		
		Double wrapperDouble = numeroWrapper.doubleValue();
		System.out.println("Convertido para wrapper Double: " + wrapperDouble);
		
		teclado.close();
	}

}
