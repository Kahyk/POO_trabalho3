import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("MENU DO LEILÃO ");
            System.out.println("1 - Cadastrar Participante");
            System.out.println("2 - Login Participante");
            System.out.println("3 - Listar Participantes");
            System.out.println("4 - Cadastrar Leilão");
            System.out.println("5 - Consultar Leilão por ID");
            System.out.println("6 - Listar Leilões");
            System.out.println("7 - Cadastrar Item de Leilão");
            System.out.println("8 - Listar Itens de Leilão");
            System.out.println("9 - Registrar Lance");
            System.out.println("10 - Listar Lances");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    cadastrarParticipante(sc);
                    break;
                case 2:
                    loginParticipanteMenu(sc);
                    break;
                case 3:
                    listarParticipantesMenu();
                    break;
                case 4:
                    cadastrarLeilao(sc);
                    break;
                case 5:
                    consultarLeilaoMenu(sc);
                    break;
                case 6:
                    listarLeiloesMenu();
                    break;
                case 7:
                    cadastrarItem(sc);
                    break;
                case 8:
                    listarItensMenu();
                    break;
                case 9:
                    registrarLanceMenu(sc);
                    break;
                case 10:
                    listarLancesMenu();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        }

        sc.close();
    }

   

    private static void cadastrarParticipante(Scanner sc) throws Exception {
        System.out.println("=== Cadastrar Participante ===");
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Login: ");
        String login = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Endereço: ");
        String end = sc.nextLine();
        System.out.print("Telefone: ");
        String tel = sc.nextLine();

        Participante p = new Participante(id, nome, login, senha, email, end, tel);
        p.registrarPart();
    }

    private static void loginParticipanteMenu(Scanner sc) throws Exception {
        System.out.println("Login Participante ");
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

       
        Participante part = new Participante(0, null, null, null, null, null, null);
        part.setEmailPart(email);
        part.setSenhaPart(senha);

        Participante logado = part.loginParticipante();

        if (logado != null) {
            System.out.println("Login realizado com sucesso! Bem-vindo, " + logado.getNomePart());
        } else {
            System.out.println("Email ou senha inválidos.");
        }
    }

    private static void listarParticipantesMenu() throws Exception {
        System.out.println("Listar Participantes");
        Participante temp = new Participante(0, null, null, null, null, null, null);
        ArrayList<Participante> lista = temp.listarParticipantes();

        if (lista.isEmpty()) {
            System.out.println("Nenhum participante cadastrado.");
        } else {
            for (Participante p : lista) {
                p.mostrar();
                System.out.println("--------------------------");
            }
        }
    }

    private static void cadastrarLeilao(Scanner sc) throws Exception {
        System.out.println("Cadastrar Leilão");
        System.out.print("ID Leilão: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Data Início (ex: 10/10/2024): ");
        String dataIni = sc.nextLine();
        System.out.print("Hora Início (ex: 08:00): ");
        String horaIni = sc.nextLine();
        System.out.print("Data Fim (ex: 10/10/2024): ");
        String dataFim = sc.nextLine();
        System.out.print("Hora Fim (ex: 18:00): ");
        String horaFim = sc.nextLine();

        
        Leilao l = new Leilao(id, dataIni, horaIni, dataFim, horaFim, false);
        l.registrarLeilao();
    }

    private static void consultarLeilaoMenu(Scanner sc) throws Exception {
        System.out.println("Consultar Leilão");
        System.out.print("Digite o ID do leilão: ");
        int id = sc.nextInt();
        sc.nextLine();

        Leilao l = new Leilao(id, null, null, null, null, false);
        Leilao resultado = l.consultarLeilao();

        if (resultado != null) {
            resultado.mostrar();
        }
    }

    private static void listarLeiloesMenu() throws Exception {
        System.out.println(" Listar Leilões ");
        Leilao temp = new Leilao(0, null, null, null, null, false);
        ArrayList<Leilao> lista = temp.listarLeiloes();

        if (lista.isEmpty()) {
            System.out.println("Nenhum leilão cadastrado.");
        } else {
            for (Leilao l : lista) {
                l.mostrar();
                System.out.println("--------------------------");
            }
        }
    }


    private static void cadastrarItem(Scanner sc) throws Exception {
        System.out.println(" Cadastrar Item de Leilão");
        System.out.print("ID Item: ");
        int idItem = sc.nextInt();
        sc.nextLine();
        System.out.print("Descrição do Item: ");
        String desc = sc.nextLine();
        System.out.print("Lance mínimo: ");
        double lanceMin = sc.nextDouble();
        sc.nextLine();

        
        ItemLeilao item = new ItemLeilao(idItem, null, desc, lanceMin, false, null);
        item.registrarItem();
    }

    private static void listarItensMenu() throws Exception {
        System.out.println(" Listar Itens de Leilão ");
        ItemLeilao temp = new ItemLeilao(0, null, null, 0.0, false, null);
        ArrayList<ItemLeilao> lista = temp.listarItens();

        if (lista.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
        } else {
            for (ItemLeilao item : lista) {
                item.mostrar();
                System.out.println("--------------------------");
            }
        }
    }

   

    private static void registrarLanceMenu(Scanner sc) throws Exception {
        System.out.println(" Registrar Lance ");
        System.out.print("ID do lance: ");
        int idLance = sc.nextInt();
        sc.nextLine();
        System.out.print("ID do item: ");
        int idItem = sc.nextInt();
        sc.nextLine();
        System.out.print("ID do participante: ");
        int idPart = sc.nextInt();
        sc.nextLine();
        System.out.print("Valor do lance: ");
        double valor = sc.nextDouble();
        sc.nextLine();
        System.out.print("Data do lance: ");
        String data = sc.nextLine();
        System.out.print("Hora do lance: ");
        String hora = sc.nextLine();

        
        ItemLeilao item = new ItemLeilao(idItem, null, null, 0.0, false, null);
        Participante p = new Participante(idPart, null, null, null, null, null, null);

        Lance l = new Lance(idLance, item, valor, data, hora, p);
        l.registrarLance();
    }

    private static void listarLancesMenu() throws Exception {
        System.out.println(" Listar Lances ");
        Lance temp = new Lance(0, null, 0.0, null, null, null);
        ArrayList<Lance> lista = temp.listarLances();

        if (lista.isEmpty()) {
            System.out.println("Nenhum lance registrado.");
        } else {
            for (Lance l : lista) {
                l.mostrar();
                System.out.println("--------------------------");
            }
        }
    }
}
