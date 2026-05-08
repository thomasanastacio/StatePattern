import model.Chamado;

public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("SISTEMA DE GERENCIAMENTO DE CHAMADOS TÉCNICOS");
        System.out.println();


        System.out.println("------------------CHAMADOS-------------------");
        System.out.println();

        System.out.println(" Criando chamado #90: 'Problema no sistema' - Solicitante: Thomás Alves");
        Chamado chamado1 = new Chamado(90, "Problema no sistema", "Thomás Alves");
        chamado1.exibirStatus();
        System.out.println();


        System.out.println("Tentando resolver o chamado ainda aberto:");
        chamado1.resolver();
        chamado1.exibirStatus();
        System.out.println();

        System.out.println("Iniciando atendimento:");
        chamado1.iniciarAtendimento();
        chamado1.exibirStatus();
        System.out.println();


        System.out.println("Colocando chamado como aguardando cliente:");
        chamado1.aguardarCliente();
        chamado1.exibirStatus();
        System.out.println();

        System.out.println("Tentando resolver enquanto aguarda o cliente:");
        chamado1.resolver();
        chamado1.exibirStatus();
        System.out.println();


        System.out.println("Registrando a resposta do cliente:");
        chamado1.responderCliente();
        chamado1.exibirStatus();
        System.out.println();

        System.out.println("Resolvendo o chamado:");
        chamado1.resolver();
        chamado1.exibirStatus();
        System.out.println();

        System.out.println(" Tentando cancelar depois de resolvido:");
        chamado1.cancelar();
        chamado1.exibirStatus();
        System.out.println();

        System.out.println("-".repeat(60));
        System.out.println();

        System.out.println("Criando segundo chamado #91: 'Problema de rede' - Solicitante: Tiger Woods");
        Chamado chamado2 = new Chamado(91, "Problema de rede", "Tiger Woods");
        chamado2.exibirStatus();
        System.out.println();

        System.out.println("Cancelando o segundo chamado ainda aberto:");
        chamado2.cancelar();
        chamado2.exibirStatus();
        System.out.println();

        System.out.println("Tentando iniciar atendimento no chamado cancelado:");
        chamado2.iniciarAtendimento();
        chamado2.exibirStatus();
        System.out.println();


        System.out.println("Fim do Sistema!");
    }
}