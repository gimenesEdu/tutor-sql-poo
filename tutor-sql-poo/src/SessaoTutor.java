import java.util.ArrayList;
import java.util.List;

public class SessaoTutor {
    private List<Exercicio> exercicios;
    private ValidadorConsulta validador;

    public SessaoTutor() {
        this.exercicios = new ArrayList<>();
        this.validador = new ValidadorConsulta();
    }

    public void adicionarExercicio(Exercicio exercicio) {
        exercicios.add(exercicio);
    }

    public ResultadoValidacao avaliar(int indice, String respostaUsuario) {
        if (indice < 0 || indice >= exercicios.size()) {
            return new ResultadoValidacao(false, "Exercício não encontrado.");
        }
        Exercicio atual = exercicios.get(indice);
        return validador.validar(atual, respostaUsuario);
    }

    public Exercicio obterExercicio(int indice) {
        if (indice < 0 || indice >= exercicios.size()) {
            return null;
        }
        return exercicios.get(indice);
    }
}