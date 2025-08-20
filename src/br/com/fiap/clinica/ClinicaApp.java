package br.com.fiap.clinica;

import br.com.fiap.clinica.model.Paciente;

public class ClinicaApp {

    public static void main(String[] args) {
        System.out.println("Clinica do Programa");

        Paciente paciente1 = new Paciente();
        paciente1.nome = "Pedro";
        paciente1.altura = 178;
        paciente1.peso = 76;
        paciente1.exibirDadosPaciente();

        Paciente paciente2 = new Paciente();
        paciente2.nome = "Ana Maria";
        paciente2.altura = 172;
        paciente2.peso = 84;
        paciente2.exibirDadosPaciente();

        Paciente paciente3 = paciente1;
        paciente3.exibirDadosPaciente();

        new Paciente();

        System.out.println(paciente1);
        System.out.println(paciente2);
        System.out.println(paciente3);

        String cidade = "Osasco";
        System.out.println(cidade.toUpperCase());

        int valor = 10;
        Integer valor2 = 10;

        double valor3 = 10.0;
        Double valor4 = 10.0;

        System.out.println(valor);
        System.out.println(valor2.doubleValue());



    }

}
