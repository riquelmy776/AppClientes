package br.senai.appclientes;


public class ClienteValidador {
    public static void validar(String nome, String tel) throws DadosInvalidosException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("Informe o nome");
        }
        if (tel == null || !tel.matches("\\d{10,11}")) {
            throw new DadosInvalidosException("Telefone: 10 ou 11 números");
        }
    }
}
