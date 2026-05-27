import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArvoreMusica biblioteca = new ArvoreMusica();

        // MÚSICAS DE TESTE
        biblioteca.inserir(new Musica(26, "Moça da Chácara", "Ana Castela",3.26));
        biblioteca.inserir(new Musica(13,"Latitude do Amor","Jorge & Mateus",3.19));
        biblioteca.inserir(new Musica(7,"Chuva de Vaquejada","Vitor Fernandes",3.04));
        biblioteca.inserir(new Musica(4,"Cowboy Fora da Lei 2.0","Gusttavo Lima",3.33));
        biblioteca.inserir(new Musica(2,"Caminhonete Branca","Zé Neto & Cristiano",3.21));
        biblioteca.inserir(new Musica(1,"Revoada na Rota","Ana Castela & Luan Pereira",2.98));
        biblioteca.inserir(new Musica(3,"Batidão Rural","Pedro Sampaio & AgroPlay",2.67));

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("MENU");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Buscar");
            System.out.println("3 - Remover");
            System.out.println("4 - Mostrar");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Digite o ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Musica musica =
                        new Musica(id, "Musica " + id, "Artista", 3.0);

                    biblioteca.inserir(musica);

                    System.out.println("Música cadastrada com sucesso!");
                    break;

                case 2:

                    System.out.print("Digite o ID para buscar: ");
                    int busca = scanner.nextInt();

                    Musica encontrada = biblioteca.buscar(busca);

                    if (encontrada != null) {
                        System.out.println(encontrada);
                    } else {
                        System.out.println("Música não encontrada.");
                    }

                    break;

                case 3:

                    System.out.print("Digite o ID para remover: ");
                    int remover = scanner.nextInt();

                    biblioteca.remover(remover);

                    System.out.println("Música removida.");
                    break;

                case 4:

                    biblioteca.exibirEmOrdem();
                    break;

                case 0:

                    System.out.println("Encerrando...");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}