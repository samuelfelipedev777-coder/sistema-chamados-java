public class Chamado {

    String titulo;
    String funcionario;
    int prioridade;
    boolean fechado;
    Tecnico tecnicoResponsavel;

    public Chamado(String titulo, String funcionario, int prioridade, 
        boolean fechado,  Tecnico tecnicoResponsavel) {

            this.titulo = titulo;
            this.funcionario = funcionario;
            this.prioridade = prioridade;
            this.fechado = false;
            this.tecnicoResponsavel = null;
        }
}