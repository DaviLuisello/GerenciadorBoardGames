package service;

import java.time.LocalDate; 
import java.util.List; 
import java.util.ArrayList; 
import java.util.Optional; 
import java.util.stream.Collectors;
import model.Jogo;
import model.Emprestimo;

public class ColecaoService {
    private List<Jogo> jogos;
    private List<Emprestimo> emprestimos;
    private int proximoIdJogo;

    public ColecaoService(){
        jogos = new ArrayList<>();
        emprestimos = new ArrayList<>();
        this.proximoIdJogo = 1;
    }

    public Jogo cadastrarJogo(String nome, int minJogadores, 
        int maxJogadores, int tempoMedioMinutos){
        
            Jogo novoJogo = new Jogo(proximoIdJogo++, nome, minJogadores, 
            maxJogadores, tempoMedioMinutos);
        
            jogos.add(novoJogo);
        
            return novoJogo;
    }

    public Optional<Jogo> buscarJogoPorId(int id){
        return jogos.stream().filter(j -> j.getId() == id).findFirst();
    }
    
   public List<Jogo> listarTodosJogos() {
    return new ArrayList<>(jogos);
}

}
