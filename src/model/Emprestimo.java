package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private int idJogo;
    private String nomeAmigo;
    private LocalDate dataEmprestimo, dataDevolucao;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Emprestimo(int idJogo, String nomeAmigo, LocalDate dataEmprestimo) {
        this.idJogo = idJogo;
        this.nomeAmigo = nomeAmigo;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = null;
    }

    public Emprestimo(int idJogo, String nomeAmigo, LocalDate dataEmprestimo, LocalDate dataDevolucao) {
    this.idJogo = idJogo;
    this.nomeAmigo = nomeAmigo;
    this.dataEmprestimo = dataEmprestimo;
    this.dataDevolucao = dataDevolucao;
}

    public void registrarDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }

    public long getDiasEmprestado(){
        LocalDate fim = isAtivo() ? LocalDate.now() : dataDevolucao;

        return ChronoUnit.DAYS.between(dataEmprestimo, fim);
    }

    public int getIdJogo() {
        return idJogo;
    }

    public String getNomeAmigo() {
        return nomeAmigo;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public String toCsv(){
        String dev = (dataDevolucao != null) ? dataDevolucao.toString() : "ATIVO";
        return idJogo + ";" + nomeAmigo + ";" + dataEmprestimo.toString() + ";" + dev; 
    }

    public String toCSV() {
    String dev = (dataDevolucao != null) ? dataDevolucao.toString() : "null";
    return idJogo + ";" + nomeAmigo + ";" + dataEmprestimo.toString() + ";" + dev;
}

    @Override public String toString(){
        String situacao = isAtivo()
        ? "Em andamento (" + getDiasEmprestado() + " dias)"
        : "Devolvido em " + dataDevolucao.format(formatter);

        return String.format("Jogo #%d -> Amigo: %-15s | Retirada: %s | %s",
        idJogo, nomeAmigo, dataEmprestimo.format(formatter), situacao);
}

}