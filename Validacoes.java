/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetofinal;

/**
 *
 * @author MOISESSILVASANTOSBAR
 */
public class Validacoes {
    public static void stringValida(String valor, String nomeCampo) {
        if (valor == null || valor.isBlank()) {
            throw new ValidadorException("ERRO: O campo " + nomeCampo + " deve ser válido.");
        }
    }
    
    public static void idadeMenor(int valor, String nomeCampo) {
        if (valor <= 18) {
            throw new ValidadorException("ERRO: O campo " + nomeCampo + " deve ser maior que dezoito.");
        }
    }
    
    public static void cpfValido(String valor) {
        if (valor == null || valor.length() != 11) {
            throw new ValidadorException("ERRO: O CPF deve ser válido.");
        }
    }
    
    public static void salarioValido(Double valor) {
        if (valor <= 0 || valor < 1621.00) {
            throw new ValidadorException("ERRO: O Salário deve ser válido");
        }
    }
}
