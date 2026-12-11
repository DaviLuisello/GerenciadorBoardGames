package app;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import exception.JogoIndisponivelException;
import model.Emprestimo;
import model.Jogo;
import service.ColecaoService;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ColecaoService service = new ColecaoService();
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcao) {
                    case 1 -> cadastrarJogo(scanner, service);
                    case 2 -> listarJogos(service);
                    case 3 -> filtrarPorJogadores(scanner, service);
                    case 4 -> emprestarJogo(scanner, service);
                    case 5 -> devolverJogo(scanner, service);
                    case 6 -> listarEmprestimosAtivos(service);
                    case 0 -> System.out.println("Encerrando o Gerenciador de Board Games.Até a próxima jogatina!");
                    default -> System.out.println("Opção inválida! Escolha um número entre 0 e 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: digite apenas números para selecionar a opção ou informar valores.");
                scanner.nextLine(); 
            } catch (JogoIndisponivelException e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== GERENCIADOR DE BOARD GAMES ===");
        System.out.println("1. Cadastrar novo jogo");
        System.out.println("2. Listar todos os jogos");
        System.out.println("3. Filtrar jogos disponíveis por nº de jogadores");
        System.out.println("4. Registrar empréstimo");
        System.out.println("5. Registrar devolução");
        System.out.println("6. Listar empréstimos ativos");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void cadastrarJogo(Scanner scanner, ColecaoService service) {
        System.out.print("Nome do jogo: ");
        String nome = scanner.nextLine();
        System.out.print("Mínimo de jogadores: ");
        int min = scanner.nextInt();
        System.out.print("Máximo de jogadores: ");
        int max = scanner.nextInt();
        System.out.print("Tempo médio de partida (minutos): ");
        int tempo = scanner.nextInt();
        scanner.nextLine();

        Jogo jogo = service.cadastrarJogo(nome, min, max, tempo);
        System.out.println("Jogo cadastrado com sucesso! ID: #" + jogo.getId());
    }

    private static void listarJogos(ColecaoService service) {
        List<Jogo> jogos = service.listarTodosJogos();
        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo cadastrado na coleção.");
            return;
        }
        System.out.println("\n--- Coleção de Jogos ---");
        jogos.forEach(System.out::println);
    }

    private static void filtrarPorJogadores(Scanner scanner, ColecaoService service) {
        System.out.print("Quantas pessoas vão jogar? ");
        int qtd = scanner.nextInt();
        scanner.nextLine();

        List<Jogo> disponiveis = service.filtrarDisponiveisParaJogadores(qtd);
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum jogo disponível para " + qtd + " jogadores no momento.");
            return;
        }
        System.out.println("\n--- Jogos Disponíveis para " + qtd + " Jogadores ---");
        disponiveis.forEach(System.out::println);
    }

    private static void emprestarJogo(Scanner scanner, ColecaoService service) throws JogoIndisponivelException {
        System.out.print("ID do jogo a emprestar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nome do amigo: ");
        String amigo = scanner.nextLine();

        Emprestimo emp = service.emprestarJogo(id, amigo);
        System.out.println("Empréstimo registrado com sucesso: " + emp);
    }

    private static void devolverJogo(Scanner scanner, ColecaoService service) throws JogoIndisponivelException {
        System.out.print("ID do jogo devolvido: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        service.devolverJogo(id);
        System.out.println("Devolução registrada! O jogo #" + id + " está disponível novamente.");
    }

    private static void listarEmprestimosAtivos(ColecaoService service) {
        List<Emprestimo> ativos = service.listarEmprestimosAtivos();
        if (ativos.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo no momento.");
            return;
        }
        System.out.println("\n--- Empréstimos Ativos ---");
        ativos.forEach(System.out::println);
    }
}

