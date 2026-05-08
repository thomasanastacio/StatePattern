package estado;

import model.Chamado;

public class EstadoAguardandoCliente implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("-> Não é possível iniciar atendimento: chamado está AGUARDANDO CLIENTE. Use responderCliente() para retornar ao atendimento.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("-> Chamado #" + chamado.getCodigo() + " já está AGUARDANDO CLIENTE.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("-> Cliente respondeu. Voltando chamado #" + chamado.getCodigo() + " para EM ATENDIMENTO");
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("-> Não é possível resolver enquanto AGUARDA CLIENTE. Aguarde a resposta do cliente primeiro.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("-> Cancelando chamado #" + chamado.getCodigo());
        chamado.setEstado(new EstadoCancelado());
    }

    @Override
    public String toString() {
        return "Aguardando Cliente";
    }
}