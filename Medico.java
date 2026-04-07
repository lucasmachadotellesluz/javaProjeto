/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetofinal;

/**
 *
 * @author MOISESSILVASANTOSBAR
 */
public class Medico extends Funcionario{
    private String crm;
    private static int qtdConsulta;

    public Medico(String nome, int idade, String cpf, double salario, String crm) {
        super(nome, idade, cpf, salario);
        this.setCrm(crm);
    }    
    
    public double salarioFinal() { return getSalario() + (qtdConsulta * 150); }
    
    public String getCrm() { return crm; }
    public void setCrm(String crm) {
        Validacoes.stringValida(crm, "CRM");
        this.crm = crm;
    }

    public int getConsulta() { return qtdConsulta; }
    
    @Override
    public double getSalario() { return super.getSalario(); }

    @Override
    public String getCpf() { return super.getCpf(); }

    @Override
    public int getIdade() { return super.getIdade(); }

    @Override
    public String getNome() { return super.getNome(); }

    @Override
    public String toString() {
        return "--- Médico ---\nNome: " + super.getNome() + "\nIdade: " + super.getIdade() + "\nCPF: " + super.getCpf() + "\nSalario: " + super.getSalario() + "\nCRM: " + getCrm() + "\nQtd Consultas: " + qtdConsulta;
    }
}
