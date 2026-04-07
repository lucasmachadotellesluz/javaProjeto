/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetofinal;

/**
 *
 * @author MOISESSILVASANTOSBAR
 */
abstract class Funcionario {
    protected String nome;
    protected int idade;
    protected String cpf;
    protected double salario;

    public Funcionario(String nome, int idade, String cpf, double salario) {
        this.setNome(nome);
        this.setIdade(idade);
        this.setCpf(cpf);
        this.setSalario(salario);
    }

    public String getNome() { return nome; }
    public final void setNome(String nome) {
        Validacoes.stringValida(nome, "Nome");
        this.nome = nome;
    }

    public int getIdade() { return idade; }
    public final void setIdade(int idade) {
        Validacoes.idadeMenor(idade, "Idade");
        this.idade = idade;
    }

    public String getCpf() { return cpf; }
    public final void setCpf(String cpf) {
        Validacoes.cpfValido(cpf);
        this.cpf = cpf;
    }

    public double getSalario() { return salario; }
    public final void setSalario(double salario) {
        Validacoes.salarioValido(salario);
        this.salario = salario;
    }
}
