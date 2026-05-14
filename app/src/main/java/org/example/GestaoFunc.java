package org.example;

import java.time.LocalDate;
import java.util.Scanner;

public class GestaoFunc {

    Funcionario f = new Funcionario();
    Funcionario[] func = new Funcionario[50];
    int i = 0;

    public static void main(String[] args){
        GestaoFunc g = new GestaoFunc();
        g.menu();
    }

    public void criar(Scanner input) {

        if (i < 50){

            Long id = (long) i;
            System.out.println("Insira o Nome: ");
            String nome = input.nextLine();
            System.out.println("Insira a Matricula: ");
            String matricula = input.nextLine();
            System.out.println("Insira a data de Admissao: ");
            String admissao = input.nextLine();
            System.out.println("Insira a data de Demissão: ");
            String demissao = input.nextLine();
            System.out.println("Insira o Salario: ");
            String salario = input.nextLine();
            System.out.println("Insira o horario: ");
            String horario = input.nextLine();

            f.setId(id);
            f.setNome(nome);
            f.setMatricula(matricula);
            f.setAdmissao(LocalDate.parse(admissao));
            f.setDemissao(LocalDate.parse(demissao));
            f.setSalario(Float.parseFloat(salario));
            f.setHorario(horario);

            func[i] = f;
            i++;

        } else {

            System.out.println("Cadastros Indisponíveis...");

        }

    }

    public void atualizar(Scanner input) {

        System.out.println("Qual Matricula deseja procurar: ");

        String search = input.nextLine();

        for (int j=0; j < func.length; j++) {

            if(func[j] != null && search.equals(func[j].getMatricula())){

                System.out.println("Insira o Nome: ");
                String nome = input.nextLine();
                System.out.println("Insira a Matricula: ");
                String matricula = input.nextLine();
                System.out.println("Insira a data de Admissao: ");
                String admissao = input.nextLine();
                System.out.println("Insira a data de Demissão: ");
                String demissao = input.nextLine();
                System.out.println("Insira o Salario: ");
                String salario = input.nextLine();
                System.out.println("Insira o horario: ");
                String horario = input.nextLine();

                f.setNome(nome);
                f.setMatricula(matricula);
                f.setAdmissao(LocalDate.parse(admissao));
                f.setDemissao(LocalDate.parse(demissao));
                f.setSalario(Float.parseFloat(salario));
                f.setHorario(horario);

                func[j] = f;
                return;

            }
        }
    }

    public void excluir(Scanner input) {

        System.out.println("Qual Matricula deseja procurar: ");
        
        String search = input.nextLine();

        for (int j=0; j < 50; j++) {

            if(func[j] != null && search.equals(func[j].getMatricula())){

                func[j] = null;

            }
        }
    }

    public void exibir() {
        for(int j=0; j < func.length; j++){
            if(func[j] != null){
                System.out.println(func);
            }
        }
    }

    public void sair() {
        System.out.println("Encerrando...");
        System.exit(0);
    }

    public void menu() {

        String menu = "C - Criar | E - Exibir | R - Remover | A - Atualizar | S - Sair";

        try (Scanner input = new Scanner(System.in)) {
            while(true){
                System.out.println(menu);
                String digitado = input.nextLine();
                switch(digitado.toUpperCase().charAt(0)){
                    case 'C' : {criar(input); break;}
                    case 'A' : {atualizar(input); break;}
                    case 'X' : {excluir(input); break;}
                    case 'E' : {exibir(); break;}
                    case 'S' : {sair(); break;}
                    default : System.out.println("Opção Inválida");
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

}