package Aplication;

import entidades.Funcionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Funcionario> list = new ArrayList<>();

        System.out.println("How many employees will be registered? ");
        int N = sc.nextInt();

        for (int i = 0; i < N; i++ ) {
            System.out.println("Emplyooes #" + ( i + 1) + ":");
            System.out.print("Id: ");
            int id = sc.nextInt();

            System.out.print("nome: ");
            sc.nextLine();
            String nome = sc.nextLine();

            System.out.print("salario: ");
            double salario = sc.nextDouble();

            Funcionario fun = new Funcionario(id, nome, salario);
            list.add(fun);
        }

        System.out.print("Insira o ID do funcionário que receberá o aumento salarial:");
        int idsalary = sc.nextInt();
        Integer pos = position(list, idsalary);
        if (pos == null) {
            System.out.println("Este id does not exist!");
        } else {
            System.out.println("Enter the percetage");
            double porcentagem = sc.nextDouble();
            list.get(pos).aumentarSalario(porcentagem);
        }

        System.out.println();
        System.out.println("Lista dos funcionarios: ");
        for (Funcionario emp : list) {
            System.out.println(emp);
        }



        sc.close();
    }

    public static  Integer position(List<Funcionario> list, int id) {
         for (int i = 0; i < list.size(); i++) {
             if (list.get(i).getId() == id) {
                 return i;
             }
         }
        return -1;
    }
}
