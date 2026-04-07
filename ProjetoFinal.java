/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projetofinal;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author MOISESSILVASANTOSBAR
 */
public class ProjetoFinal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    boolean sair = false;
    
    List<Funcionario> listaFuncionarios = new ArrayList<>();
    
    Scanner leitor = new Scanner(System.in);
    
    
    System.out.println("==  Sistema de Gestão de Capital Humano  ==");
    do {
        
        System.out.println("1- contratar médico/infermeiro");
        System.out.println("2- Consulta via cpf");
        System.out.println("3- demititr funcionario via cpf");
        System.out.println("4- Relatório geral");
        System.out.println("-0- sair");
        
        int opcaoDigitada = leitor.nextInt();
        
        
        switch (opcaoDigitada) {
    case 1:
        // Código se variavel == valor1
        System.out.println("Digite a sua profisão(1- médico / 2- enfermeiro:)");
        int profissao = leitor.nextInt();
        
        if(profissao == 1){
            while(!sair){
                
                System.out.println("== CADASTRO MÉDICO ==");                
                try{  //Código que pode gerar uma excessão

                    System.out.println();
                    System.out.println("nome do médico  :");                    
                    String nome = leitor.nextLine();
                } catch(ValidadorException e){
                    System.out.print(e.getMessage());
                }
                
                try{  //Código que pode gerar uma excessão

                    System.out.println();
                    System.out.println("idade do médico  :");                    
                    String idade = leitor.nextLine();
                } catch(ValidadorException e){
                    System.out.print(e.getMessage());
                }
                try{  //Código que pode gerar uma excessão

                    System.out.println();
                    System.out.println("CPF do médico  :");                    
                    String cpf = leitor.nextLine();
                } catch(ValidadorException e){
                    System.out.print(e.getMessage());
                }
                try{  //Código que pode gerar uma excessão

                    System.out.println();
                    System.out.println("Salário do médico  :");                    
                    double salario = leitor.nextDouble();
                } catch(ValidadorException e){
                    System.out.print(e.getMessage());
                }
                
                try{
                    System.out.println();
                    System.out.println("Crm do médico  :");                    
                    String crm = leitor.nextLine();
                } catch(ValidadorException e){
                    System.out.print(e.getMessage());
                }
                
                Funcionario novoMedico = new Medico (nome, idade, cpf, salario, crm);
                
                listaFuncionarios.add(novoMedico);
                
                
            }
        }
        break; // Sai do switch
        
    case 2:
        // Código se variavel == valor2
        break;
    case 3:
        // Código se variavel == valor3
        
        break;
    case 4:
        // Código se variavel == valor4
        break;
        
    case 0:
        // Código se variavel == valor0
      sair = true;
        break;
        
    default:
        // Código se nenhum case acima for atendido
        System.out.println("ERRO: Opção Inválida, tente novamente");
        break;
        } 
        
    } while(!sair);        
    }
}
