package util;

import dao.ChamadoDAO;
import dao.UsuarioDAO;
import model.Chamado;
import model.Usuario;

import java.util.List;
import java.util.Scanner;

public class Menu {

    public static void iniciar() {

        Scanner sc = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        ChamadoDAO chamadoDAO = new ChamadoDAO();

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE SUPORTE TÉCNICO =====");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Abrir chamado");
            System.out.println("3 - Listar chamados");
            System.out.println("4 - Fechar chamado");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("\n=== CADASTRAR USUÁRIO ===");
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Usuario usuario = new Usuario(nome, email);
                    usuarioDAO.inserir(usuario);
                    break;

                case 2:
                    System.out.println("\n=== ABRIR CHAMADO ===");
                    sc.nextLine();

                    System.out.print("Título do chamado: ");
                    String titulo = sc.nextLine();

                    System.out.print("Descrição do problema: ");
                    String descricao = sc.nextLine();

                    System.out.print("ID do usuário: ");
                    int idUsuario = sc.nextInt();

                    Chamado chamado = new Chamado(titulo, descricao, idUsuario);
                    chamadoDAO.abrirChamado(chamado);
                    break;

                case 3:
                    System.out.println("\n=== LISTA DE CHAMADOS ===");

                    List<Chamado> chamados = chamadoDAO.listarChamados();

                    for (Chamado c : chamados) {
                        System.out.println("-----------------------------");
                        System.out.println("ID: " + c.getId());
                        System.out.println("Título: " + c.getTitulo());
                        System.out.println("Status: " + c.getStatus());
                        System.out.println("Usuário ID: " + c.getIdUsuario());
                        System.out.println("Abertura: " + c.getDataAbertura());
                    }
                    break;

                case 4:
                    System.out.println("\n=== FECHAR CHAMADO ===");

                    System.out.print("ID do chamado: ");
                    int idChamado = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Solução aplicada: ");
                    String solucao = sc.nextLine();

                    chamadoDAO.registrarSolucao(idChamado, solucao);
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
