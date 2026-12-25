import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine();
        
        boolean operacaoValida = false;
        
        if(operacao.equals("SAQUE") || operacao.equals("DEPOSITO") || operacao.equals("TRANSFERENCIA")) {
            operacaoValida = true;
        } 
        
         System.out.println(operacaoValida ? "VALID" : "INVALID");

        scanner.close();
    }
}
