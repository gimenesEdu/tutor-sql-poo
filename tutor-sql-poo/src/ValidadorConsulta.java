public class ValidadorConsulta {

    public ResultadoValidacao validar(Exercicio exercicio, String consultaUsuario) {
        if (consultaUsuario == null || consultaUsuario.trim().isEmpty()) {
            return new ResultadoValidacao(false, "Digite uma consulta SQL antes de validar.");
        }

        String limpoUsuario = consultaUsuario.trim().replaceAll("\\s+", " ");
        String limpoEsperado = exercicio.getRespostaEsperada().trim().replaceAll("\\s+", " ");

        if (limpoUsuario.equalsIgnoreCase(limpoEsperado)) {
            return new ResultadoValidacao(true, "Boa! Sua consulta bateu com o esperado.");
        }

        return new ResultadoValidacao(
            false,
            "Ainda não bateu. Dica: " + exercicio.getDica()
        );
    }
}