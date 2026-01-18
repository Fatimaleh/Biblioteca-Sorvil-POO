package biblioteca;

import java.util.Scanner;

public class Sistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaBiblioteca biblioteca = new SistemaBiblioteca();
        
        System.out.println("=== SISTEMA DE BIBLIOTECA POO ===");
        System.out.println("Sistema iniciado VAZIO. Cadastre seus dados!\n");
        
        boolean executando = true;
        
        while (executando) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar Revista");
            System.out.println("3. Cadastrar Aluno");
            System.out.println("4. Cadastrar Funcionário");
            System.out.println("5. Listar Todos os Itens");
            System.out.println("6. Listar Todos os Usuários");
            System.out.println("7. Fazer Empréstimo");
            System.out.println("8. Listar Empréstimos");
            System.out.println("9. Devolver Empréstimo");
            System.out.println("10. DEMONSTRAR POLIMORFISMO");
            System.out.println("11. Gerar Relatório Completo");
            System.out.println("12. Estatísticas");
            System.out.println("13. Sair");
            
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    System.out.print("Título do livro: ");
                    String tituloLivro = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autorLivro = scanner.nextLine();
                    System.out.print("Editora: ");
                    String editora = scanner.nextLine();
                    biblioteca.adicionarItem(new MostrarLivro(tituloLivro, autorLivro, editora));
                    break;
                    
                case 2:
                    System.out.print("Título da revista: ");
                    String tituloRevista = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autorRevista = scanner.nextLine();
                    System.out.print("Edição: ");
                    int edicao = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Mês de publicação: ");
                    String mes = scanner.nextLine();
                    biblioteca.adicionarItem(new MostrarRevista(tituloRevista, autorRevista, edicao, mes));
                    break;
                    
                case 3:
                    System.out.print("Nome do aluno(a): ");
                    String nomeAluno = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matriculaAluno = scanner.nextLine();
                    System.out.print("Curso: ");
                    String curso = scanner.nextLine();
                    biblioteca.cadastrarUsuario(new Aluno(nomeAluno, matriculaAluno, curso));
                    break;
                    
                case 4:
                    System.out.print("Nome do funcionário(a): ");
                    String nomeFunc = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String matriculaFunc = scanner.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();
                    biblioteca.cadastrarUsuario(new Funcionario(nomeFunc, matriculaFunc, cargo));
                    break;
                    
                case 5:
                    System.out.println("\n=== ITENS CADASTRADOS ===");
                    if (biblioteca.getItens().isEmpty()) {
                        System.out.println("Nenhum item cadastrado.");
                    } else {
                        for (Item item : biblioteca.getItens()) {
                            System.out.println("- " + item.obterInformacoes());
                        }
                    }
                    break;
                    
                case 6:
                    System.out.println("\n=== USUÁRIOS CADASTRADOS ===");
                    if (biblioteca.getUsuarios().isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                    } else {
                        for (Usuario usuario : biblioteca.getUsuarios()) {
                            System.out.println("- " + usuario.getNome() + 
                                             " (" + usuario.getTipoUsuario() + ")");
                        }
                    }
                    break;
                    
                case 7:
                    if (biblioteca.getUsuarios().isEmpty() || biblioteca.getItens().isEmpty()) {
                        System.out.println("É necessário ter pelo menos 1 usuário e 1 item cadastrado no sistema.");
                        break;
                    }
                    
                    System.out.println("\n=== FAZER EMPRÉSTIMO ===");
                    
                    System.out.println("Escolha um usuário:");
                    for (int i = 0; i < biblioteca.getUsuarios().size(); i++) {
                        System.out.println(i + ". " + biblioteca.getUsuarios().get(i).getNome());
                    }
                    System.out.print("Número do usuário: ");
                    int idxUsuario = scanner.nextInt();
                    
                    System.out.println("\nEscolha um item:");
                    for (int i = 0; i < biblioteca.getItens().size(); i++) {
                        System.out.println(i + ". " + biblioteca.getItens().get(i).getTitulo());
                    }
                    System.out.print("Número do item: ");
                    int idxItem = scanner.nextInt();
                    
                    System.out.print("Dias para devolução: ");
                    int dias = scanner.nextInt();
                    scanner.nextLine();
                    
                    Usuario usuarioEscolhido = biblioteca.getUsuarios().get(idxUsuario);
                    Item itemEscolhido = biblioteca.getItens().get(idxItem);
                    
                    biblioteca.fazerEmprestimo(usuarioEscolhido, itemEscolhido, dias);
                    break;
                    
                case 8:
                    System.out.println("\n=== EMPRÉSTIMOS ATIVOS ===");
                    if (biblioteca.getEmprestimos().isEmpty()) {
                        System.out.println("Nenhum empréstimo realizado.");
                    } else {
                        for (Emprestimo emp : biblioteca.getEmprestimos()) {
                            if (!emp.isDevolvido()) {
                                emp.exibirInfo();
                            }
                        }
                    }
                    break;
                    
                case 9:
                    if (biblioteca.getEmprestimos().isEmpty()) {
                        System.out.println("Nenhum empréstimo para devolução no momento.");
                        break;
                    }
                    
                    System.out.println("\n=== DEVOLVER EMPRÉSTIMO ===");
                    System.out.println("Escolha um empréstimo para realizar a devolução:");
                    int contador = 0;
                    for (Emprestimo emp : biblioteca.getEmprestimos()) {
                        if (!emp.isDevolvido()) {
                            System.out.println(contador + ". " + emp.getItem().getTitulo() + 
                                             " para " + emp.getUsuario().getNome());
                            contador++;
                        }
                    }
                    
                    if (contador == 0) {
                        System.out.println("Todos os empréstimos foram devolvidos, você não possui nenhuma pendência em nossa biblioteca.");
                        break;
                    }
                    
                    System.out.print("Número do empréstimo: ");
                    int idxEmprestimo = scanner.nextInt();
                    scanner.nextLine();
                    
                    int encontrados = 0;
                    for (Emprestimo emp : biblioteca.getEmprestimos()) {
                        if (!emp.isDevolvido()) {
                            if (encontrados == idxEmprestimo) {
                                biblioteca.devolverEmprestimo(emp);
                                break;
                            }
                            encontrados++;
                        }
                    }
                    break;
                    
                case 10:
                    System.out.println("\n=== DEMONSTRAÇÃO DE POLIMORFISMO ===");
                    
                    if (biblioteca.getItens().isEmpty() || biblioteca.getUsuarios().isEmpty()) {
                        System.out.println("Cadastre pelo menos 1 item e 1 usuário primeiro!");
                        break;
                    }
                    
                    System.out.println("\n1️⃣ POLIMORFISMO: Processando diferentes tipos de Item");
                    System.out.println("   (Chamada polimórfica de obterInformacoes())");
                    
                    Item[] arrayItens = biblioteca.getItens().toArray(new Item[0]);
                    for (Item item : arrayItens) {
                        System.out.println("   Tipo: " + item.getClass().getSimpleName());
                        System.out.println("   Info: " + item.obterInformacoes());
                        System.out.println();
                    }
                    
                    System.out.println("\n2️⃣ POLIMORFISMO: Processando diferentes tipos de Usuário");
                    System.out.println("   (Chamada polimórfica de getTipoUsuario())");
                    
                    Usuario[] arrayUsuarios = biblioteca.getUsuarios().toArray(new Usuario[0]);
                    for (Usuario usuario : arrayUsuarios) {
                        System.out.println("   Nome: " + usuario.getNome());
                        System.out.println("   Tipo: " + usuario.getTipoUsuario()); 
                        System.out.println();
                    }
                    
                    System.out.println("\n3️⃣ POLIMORFISMO: Usando interface para processar empréstimos");
                    System.out.println("   (Polimorfismo através de herança e métodos comuns)");
                    
                    if (!biblioteca.getEmprestimos().isEmpty()) {
                        for (Emprestimo emp : biblioteca.getEmprestimos()) {
                            System.out.println("   Empréstimo: " + emp.getItem().getTitulo());
                            System.out.println("   Usuário: " + emp.getUsuario().getNome() + 
                                             " (" + emp.getUsuario().getClass().getSimpleName() + ")");
                            System.out.println("   Item: " + emp.getItem().getClass().getSimpleName());
                            System.out.println();
                        }
                    } else {
                        System.out.println("(Faça um empréstimo primeiro para ver esta demonstração)");
                    }
                    
                    System.out.println("✓ POLIMORFISMO DEMONSTRADO COM SEUS DADOS");
                    break;
                    
                case 11:
                    System.out.println("\n=== RELATÓRIO COMPLETO ===");
                    System.out.println("Total de itens: " + biblioteca.getItens().size());
                    System.out.println("Total de usuários: " + biblioteca.getUsuarios().size());
                    System.out.println("Total de empréstimos: " + biblioteca.getEmprestimos().size());
                    
                    int emprestimosAtivos = 0;
                    for (Emprestimo emp : biblioteca.getEmprestimos()) {
                        if (!emp.isDevolvido()) emprestimosAtivos++;
                    }
                    System.out.println("Empréstimos ativos: " + emprestimosAtivos);
                    System.out.println("Total de funcionários: " + Funcionario.getTotalFuncionarios());
                    break;
                    
                case 12:
                    System.out.println("\n=== ESTATÍSTICAS DO SISTEMA ===");
                    System.out.println("Total de operações realizadas: " + SistemaBiblioteca.getTotalOperacoes());
                    System.out.println("Total de funcionários cadastrados: " + Funcionario.getTotalFuncionarios());
                    System.out.println("Itens cadastrados: " + biblioteca.getItens().size());
                    System.out.println("Usuários cadastrados: " + biblioteca.getUsuarios().size());
                    break;
                    
                case 13:
                    System.out.println("Encerrando sistema. Obrigada pela atenção, Dr. Gilvan.");
                    executando = false;
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
        
        scanner.close();
    }
}