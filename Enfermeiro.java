/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package projetofinal;


public class Enfermeiro extends Funcionario {
    private String coren;
    private boolean turno;

    public Enfermeiro(String coren, boolean turno, String nome, int idade, String cpf, double salario) {
        super(nome, idade, cpf, salario);
        this.setCoren(coren);
        this.turno = turno;
    }
    
    public String getCoren() { return coren; } 
    public void setCoren(String coren) {
        Validacoes.stringValida(coren, "COREN");
        this.coren = coren;
    }
    
    public String getTurno() {
        if (this.turno) {
            return "Noite";
        }
        return "Dia";
    }
    
    @Override
    public double getSalario() { 
        if (turno) {
            return super.getSalario() + 500;
        }
        return super.getSalario();
    }

    @Override
    public String getCpf() { return super.getCpf(); }

    @Override
    public int getIdade() { return super.getIdade(); }

    @Override
    public String getNome() { return super.getNome(); }
    
    @Override
    public String toString() {
        return "--- Enfermeiro ---\nNome: " + super.getNome() + "\nIdade: " + super.getIdade() + "\nCPF: " + super.getCpf() + "\nSalario: " + super.getSalario() + "\nCOREN: " + getCoren() + "\nQtd Consultas: " + getTurno();
    }
}
