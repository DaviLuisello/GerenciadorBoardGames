package service;

import java.time.LocalDate; 
import java.util.List; 
import java.util.ArrayList; 
import java.util.Optional; 
import java.util.stream.Collectors;
import persistence.GerenciadorCSV;

import exception.JogoIndisponivelException;
import model.Jogo;
import model.Emprestimo;

public class ColecaoService {
    private List<Jogo> jogos;
    private List<Emprestimo> emprestimos;
    private int proximoIdJogo;
    private GerenciadorCSV gerenciadorCSV;

  public ColecaoService() {
    this.gerenciadorCSV = new GerenciadorCSV();
    this.jogos = gerenciadorCSV.carregarJogos();
    this.emprestimos = gerenciadorCSV.carregarEmprestimos();
    this.proximoIdJogo = jogos.stream()
            .mapToInt(Jogo::getId)
            .max()
            .orElse(0) + 1;
}

    public Jogo cadastrarJogo(String nome, int minJogadores, 
        int maxJogadores, int tempoMedioMinutos){
        
            Jogo novoJogo = new Jogo(proximoIdJogo++, nome, minJogadores, 
            maxJogadores, tempoMedioMinutos);
        
            jogos.add(novoJogo);
        
            gerenciadorCSV.salvarJogos(jogos);
            return novoJogo;
    }

    public Optional<Jogo> buscarJogoPorId(int id){
        return jogos.stream().filter(j -> j.getId() == id).findFirst();
    }
    
   public List<Jogo> listarTodosJogos() {
    return new ArrayList<>(jogos);
}

public List<Jogo> filtrarDisponiveisParaJogadores(int qtdJogadores){

    return jogos.stream().filter(j -> !j.isEmprestado())
    .filter(j -> j.suportaJogadores(qtdJogadores)).collect(Collectors.toList());
}

public List<Emprestimo> listarEmprestimosAtivos() {
    return emprestimos.stream()
            .filter(Emprestimo::isAtivo)
            .collect(Collectors.toList());
}

public Emprestimo emprestarJogo(int idJogo, String nomeAmigo) throws JogoIndisponivelException {
    Jogo jogo = buscarJogoPorId(idJogo)
            .orElseThrow(() -> new JogoIndisponivelException("Jogo #" + idJogo + 
            " não encontrado na coleção."));

    if (jogo.isEmprestado()) {
        throw new JogoIndisponivelException("O jogo '" + jogo.getNome() + "' já está emprestado.");
    }

    jogo.setEmprestado(true);
    Emprestimo novoEmprestimo = new Emprestimo(idJogo, nomeAmigo, LocalDate.now());
    emprestimos.add(novoEmprestimo);
    gerenciadorCSV.salvarJogos(jogos);
    gerenciadorCSV.salvarEmprestimos(emprestimos);
    return novoEmprestimo;
}

public void devolverJogo(int idJogo) throws JogoIndisponivelException {
    Jogo jogo = buscarJogoPorId(idJogo)
            .orElseThrow(() -> new JogoIndisponivelException("Jogo #" + idJogo + " não encontrado na coleção."));

    if (!jogo.isEmprestado()) {
        throw new JogoIndisponivelException("O jogo '" + jogo.getNome() + 
        "' não está emprestado no momento.");
    }

    Emprestimo emprestimoAtivo = emprestimos.stream()
            .filter(e -> e.getIdJogo() == idJogo && e.isAtivo())
            .findFirst()
            .orElseThrow(() -> new JogoIndisponivelException(
                "Registro de empréstimo ativo não encontrado."));

    emprestimoAtivo.registrarDevolucao(LocalDate.now());
    jogo.setEmprestado(false);
    gerenciadorCSV.salvarJogos(jogos);
    gerenciadorCSV.salvarEmprestimos(emprestimos);
}

}

