public class Exercicio {
    private String titulo;
    private String enunciado;
    private String dica;
    private String respostaEsperada;

    public Exercicio(String titulo, String enunciado, String dica, String respostaEsperada) {
        this.titulo = titulo;
        this.enunciado = enunciado;
        this.dica = dica;
        this.respostaEsperada = respostaEsperada;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getDica() {
        return dica;
    }

    public String getRespostaEsperada() {
        return respostaEsperada;
    }
}