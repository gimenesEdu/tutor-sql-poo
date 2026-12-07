public class Main {
    public static void main(String[] args) {
        SessaoTutor sessao = new SessaoTutor();

        Exercicio ex1 = new Exercicio(
            "Listar todos os clientes",
            "Escreva uma consulta para buscar todas as colunas da tabela clientes.",
            "Use SELECT * FROM seguido do nome da tabela.",
            "SELECT * FROM clientes;"
        );

        sessao.adicionarExercicio(ex1);

        Exercicio atual = sessao.obterExercicio(0);
        System.out.println("Exercício: " + atual.getTitulo());
        System.out.println("Enunciado: " + atual.getEnunciado());

        ResultadoValidacao resultado = sessao.avaliar(0, "select * from clientes;");
        System.out.println("Resultado: " + resultado.getMensagem());
    }
}