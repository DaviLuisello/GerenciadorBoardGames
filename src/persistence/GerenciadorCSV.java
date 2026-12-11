package persistence;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Emprestimo;
import model.Jogo;

public class GerenciadorCSV {
    private static final Path ARQUIVO_JOGOS = Paths.get("jogos.csv");
    private static final Path ARQUIVO_EMPRESTIMOS = Paths.get("emprestimos.csv");

    public void salvarJogos(List<Jogo> jogos) {
        try (BufferedWriter writer = Files.newBufferedWriter(ARQUIVO_JOGOS, StandardCharsets.UTF_8)) {
            for (Jogo jogo : jogos) {
                writer.write(jogo.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar jogos no CSV: " + e.getMessage());
        }
    }

    public List<Jogo> carregarJogos() {
        List<Jogo> jogos = new ArrayList<>();
        if (!Files.exists(ARQUIVO_JOGOS)) {
            return jogos; // Na primeira execução o arquivo ainda não existe; retorna lista vazia
        }

        try (BufferedReader reader = Files.newBufferedReader(ARQUIVO_JOGOS, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) continue;
                String[] partes = linha.split(";");
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                int minJogadores = Integer.parseInt(partes[2]);
                int maxJogadores = Integer.parseInt(partes[3]);
                int tempoMedio = Integer.parseInt(partes[4]);
                boolean emprestado = Boolean.parseBoolean(partes[5]);

                jogos.add(new Jogo(id, nome, minJogadores, maxJogadores, tempoMedio, emprestado));
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar jogos do CSV: " + e.getMessage());
        }
        return jogos;
    }

    public void salvarEmprestimos(List<Emprestimo> emprestimos) {
        try (BufferedWriter writer = Files.newBufferedWriter(ARQUIVO_EMPRESTIMOS, StandardCharsets.UTF_8)) {
            for (Emprestimo emp : emprestimos) {
                writer.write(emp.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar empréstimos no CSV: " + e.getMessage());
        }
    }

    public List<Emprestimo> carregarEmprestimos() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        if (!Files.exists(ARQUIVO_EMPRESTIMOS)) {
            return emprestimos;
        }

        try (BufferedReader reader = Files.newBufferedReader(ARQUIVO_EMPRESTIMOS, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) continue;
                String[] partes = linha.split(";");
                int idJogo = Integer.parseInt(partes[0]);
                String nomeAmigo = partes[1];
                LocalDate dataEmprestimo = LocalDate.parse(partes[2]);
                LocalDate dataDevolucao = partes[3].equals("null") ? null : LocalDate.parse(partes[3]);

                emprestimos.add(new Emprestimo(idJogo, nomeAmigo, dataEmprestimo, dataDevolucao));
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar empréstimos do CSV: " + e.getMessage());
        }
        return emprestimos;
    }
}
}
