
package view;

import java.util.Scanner;

public class ConsoleView {
    private Scanner scanner;

    public ConsoleView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void exibirMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Cadastrar usuário");
        System.out.println("2. Cadastrar evento");
        System.out.println("3. Listar todos os eventos");
        System.out.println("4. Participar de evento");
        System.out.println("5. Cancelar participação");
        System.out.println("6. Ver eventos confirmados");
        System.out.println("7. Ver eventos ocorrendo agora");
        System.out.println("8. Ver eventos que já ocorreram");
        System.out.println("9. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String lerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
