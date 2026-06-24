package com.portifolio.sistemamilhas;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class DestinoController {

    @GetMapping("/destinos")
    public List<Destino> ListarDestinos() {
        List<Destino> catalogo = new ArrayList<>();
        catalogo.add(new Destino("Cancún", "LATAM", 40000));
        catalogo.add(new Destino("Paris", "Air France", 80000));
        catalogo.add(new Destino("Nova York", "American Airlines", 60000));
        catalogo.add(new Destino("São Paulo", "Gol", 25000));
        return catalogo;
    }

    @GetMapping("/testeKaio")
    public List<Cliente> testeKaio(){
        List<Cliente> catalogo2 = new ArrayList<>();
        catalogo2.add(new Cliente("Kaio",260000000));
        return catalogo2;
    }
}
//
//    public static void main(String[] args) {
//
//        System.out.println("==========================================");
//        System.out.println("   Bem-vindo ao Sistema de Milhas V1.3!   ");
//        System.out.println("==========================================");
//
//        Scanner leitor = new Scanner(System.in);
//
//
//        System.out.print("Para começar, digite o seu primeiro nome: ");
//        String nomeDigitado = leitor.next();
//        Cliente usuarioLogado = new Cliente(nomeDigitado, 100000);
//        System.out.println(">>> Conta criada com sucesso! Olá, " + usuarioLogado.getNome() + "!");
//
//
//       List<Destino> destinosDisponiveis = new ArrayList<>();
//       destinosDisponiveis.add(new Destino("Cancún", "LATAM", 40000));
//      destinosDisponiveis.add(new Destino("Paris", "Air France", 80000));
//       destinosDisponiveis.add(new Destino("Nova York", "American Airlines", 60000));
//      destinosDisponiveis.add(new Destino("São Paulo", "Gol", 25000));
//
//
//        while (true) {
//            System.out.println("\n--- MENU PRINCIPAL ---");
//            System.out.println("1. Consultar Saldo");
//            System.out.println("2. Ver destinos disponíveis");
//            System.out.println("3. Comprar Passagens");
//            System.out.println("4. Ver minhas Viagens");
//            System.out.println("5. Sair do Sistema");
//            System.out.print("Escolha uma opção digitando o número: ");
//
//            int opcaoEscolhida = leitor.nextInt();
//
//
//            if (opcaoEscolhida == 1) {
//                System.out.println("Saldo atual: " + usuarioLogado.getSaldoDeMilhas() + " Milhas.\n");
//
//            } else if (opcaoEscolhida == 2) {
//                exibirCatalogo(destinosDisponiveis);
//
//            } else if (opcaoEscolhida == 3) {
//                exibirCatalogo(destinosDisponiveis);
//                System.out.println("Escolha qual deseja comprar: ");
//                int escolha = leitor.nextInt();
//
//                if (escolha >= 1 && escolha <= destinosDisponiveis.size()) {
//                    Destino destinoSelecionado = destinosDisponiveis.get(escolha - 1);
//                    usuarioLogado.comprarPassagem(destinoSelecionado);
//                } else {
//                    System.out.println("Opção escolhiva inválida.");
//                }
//
//
//            } else if (opcaoEscolhida == 4) {
//                usuarioLogado.exibirMinhasViagens();
//
//
//            } else if (opcaoEscolhida == 5) {
//                System.out.println("Saindo do sistema.");
//                break;
//
//            } else {
//
//                System.out.println("Opção inválida. Tente Novamente.");
//            }
//
//
//        }
//        leitor.close();
//
//    }
//}








