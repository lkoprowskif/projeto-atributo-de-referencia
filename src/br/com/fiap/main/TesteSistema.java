package br.com.fiap.main;

import br.com.fiap.entities.Cliente;
import br.com.fiap.entities.Endereco;

public class TesteSistema {

    public static void main(String[] args) { //psvm - metodo de execução

        //Instanciar objetos
        Cliente objCliente = new Cliente(); //Importar classe Cliente de entities para o Sistema
        Endereco objEndereco = new Endereco();

        //Entradas
        objCliente.setNome("Larissa Koprowski");
        objCliente.setCpf("123.456.789-10");
        objCliente.setIdade(18);
        objCliente.setAltura(1.73);

        objEndereco.setLogradouro("Rua Fiap");
        objEndereco.setNumero(53);
        objEndereco.setComplemento("Apartamento 323C ");
        objEndereco.setCEP("03447-000");
        objEndereco.setBairro("Santo Amaro");
        objEndereco.setCidade("São Paulo");
        objEndereco.setEstado("São Paulo");

        //Saídas
        System.out.println(
                "Nome: " + objCliente.getNome() +
                "\nCPF: " + objCliente.getCpf() +
                "\nIdade: " + objCliente.getIdade() +
                "\nAltura: " + objCliente.getAltura() +
                "\nLogradouro: " + objEndereco.getLogradouro() +
                "\nNumero: " + objEndereco.getNumero() +
                "\nComplemento: " + objEndereco.getComplemento() +
                "\nCEP: " + objEndereco.getCEP() +
                "\nBairro: " + objEndereco.getBairro() +
                "\nCidade: " + objEndereco.getCidade() +
                "\nEstado: " + objEndereco.getEstado()
        );

    }


}
