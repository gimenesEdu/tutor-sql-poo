public class ResultadoValidacao {
    private boolean correta;
    private String mensagem;

    public ResultadoValidacao(boolean correta, String mensagem) {
        this.correta = correta;
        this.mensagem = mensagem;
    }

    public boolean isCorreta() {
        return correta;
    }

    public String getMensagem() {
        return mensagem;
    }
}