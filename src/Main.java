import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("digite o numero de eleitores: ");
        int totalEleitores = teclado.nextInt();

        System.out.println("Digite o numero de votos em branco: ");
        int votosBrancos = teclado.nextInt();

        System.out.println("Digite o numero de votos nulos: ");
        int votosNulos = teclado.nextInt();

        System.out.println("Digite o numero de votos validos: ");
        int votosValidos = teclado.nextInt();

        int somaVotos = votosBrancos + votosNulos + votosValidos;
        if (somaVotos > totalEleitores) {
            System.out.println("Erro: a soma dos votos excede o numero total de eleitores.");
        }
          else {


            double percentualBrancos = (votosBrancos * 100.0) / totalEleitores;
            double percentualNulos = (votosNulos * 100.0) / totalEleitores;
            double percentualValidos = (votosValidos * 100.0) / totalEleitores;

            System.out.printf("Percentual de votos brancos: %.2f%%\n", percentualBrancos);
            System.out.printf("Percentual de votos nulos: %.2f%%\n", percentualNulos);
            System.out.printf("Percentual de votos válidos: %.2f%%\n", percentualValidos);

           }

        teclado.close();
    }
}