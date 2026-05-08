package estado;

import model.Chamado;

public class EstadoAberto implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("-> Iniciando atendimento do chamado #" + chamado.getCodigo());
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("-> Não é possível aguardar cliente: chamado ainda está ABERTO. Inicie o atendimento primeiro.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("-> Não é possível responder cliente: chamado ainda está ABERTO. Inicie o atendimento primeiro.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("-> Não é possível resolver um chamado que ainda está ABERTO. Inicie o atendimento primeiro.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("-> Cancelando chamado #" + chamado.getCodigo());
        chamado.setEstado(new EstadoCancelado());
    }

    @Override
    public String toString() {
        return "Aberto";
    }
}