import java.util.Scanner;

public class Contador {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Olá! Digite um número inteiro: ");
        int parametroUm = scanner.nextInt();
        System.out.println("Agora, digite um segundo número inteiro: ");
        int parametroDois = scanner.nextInt();

      
        try {

            contar(parametroUm, parametroDois);

        }catch (ParametrosInvalidosException e) {
   
         System.out.println(e.getMessage());

        }
        }

    static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro.");
        }
        else {
            int quantInteracoes = parametroDois - parametroUm;
            for (int i = 1; i <= quantInteracoes; i++) {
                System.out.println("Imprimindo o número: " + i);
            }
        }
    }
}
   