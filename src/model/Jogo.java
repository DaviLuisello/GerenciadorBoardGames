package model;

public class Jogo{
    private int id, minjogadores, maxjogadores, 
    tempomediominutos;
    private String nome;
    private boolean emprestado;

    public Jogo(int id, String nome, int minjogadores, 
        int maxjogadores, int tempomediominutos){
            
            if(minjogadores <= 0){
            new IllegalArgumentException("Intervalo de jogadores invalido.");
        }
        
            this.id = id;
            this.nome = nome;
            this.minjogadores = minjogadores;
            this.maxjogadores = maxjogadores;
            this.tempomediominutos = tempomediominutos;
            this.emprestado = false;
        }
    
    public Jogo(int id, String nome, int minJogadores, int maxJogadores, int tempoMedioMinutos, boolean emprestado) {
    this.id = id;
    this.nome = nome;
    this.minjogadores = minJogadores;
    this.maxjogadores = maxJogadores;
    this.tempomediominutos = tempoMedioMinutos;
    this.emprestado = emprestado;
}

public boolean suportaJogadores(int quantidade){
    if(quantidade <= maxjogadores && quantidade >= minjogadores){
        return true;
    } else{
        return false;
    }
}

public int getId() {
    return id;
}
public String getNome() {
    return nome;
}
public int getMinjogadores() {
    return minjogadores;
}
public int getMaxjogadores() {
    return maxjogadores;
}
public int getTempomediominutos() {
    return tempomediominutos;
}
public boolean isEmprestado() {
    return emprestado;
}

public void setEmprestado(boolean emprestado) {
    this.emprestado = emprestado;
}

public String toCsv(){
    String resposta = id + ";" + nome + ";" + minjogadores + ";" + maxjogadores + ";" 
    + tempomediominutos + ";" + emprestado ;
    return resposta; 
}

public String toCSV() {
    return id + ";" + nome + ";" + minjogadores + ";" + maxjogadores + ";" + tempomediominutos 
    + ";" + emprestado;
}

@Override public String toString(){
    String status = emprestado ? "[EMPRESTADO]" : "[DISPONIVEL]";
    return String.format("#%d | %-25s | %d-%d jogadores | ~%d min | %s",
        id, nome, minjogadores, maxjogadores, tempomediominutos, status );
}
}