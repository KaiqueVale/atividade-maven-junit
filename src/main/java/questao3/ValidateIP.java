package questao3;

public class ValidateIP {

    public boolean validate(String ip) {

        if (ip == null || ip.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O endereço IP não pode ser nulo ou vazio.");
        }

        String bloco = "(\\d{1,2}|1\\d{2}|2[0-4]\\d|25[0-5])";

        String regexCompleta = "^" + bloco + "\\." + bloco + "\\." + bloco + "\\." + bloco + "$";

        return ip.matches(regexCompleta);
    }
}
