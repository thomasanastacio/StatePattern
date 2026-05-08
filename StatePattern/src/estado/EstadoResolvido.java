package estado;

import model.Chamado;

public class EstadoResolvido implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("-> Não é possível iniciar atendimento: o chamado já está RESOLVIDO.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("-> Não é possível aguardar cliente: o chamado já está RESOLVIDO.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("-> Não é possível responder cliente: o chamado já está RESOLVIDO.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("-> Chamado #" + chamado.getCodigo() + " já está RESOLVIDO.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("-> Não é possível cancelar um chamado já RESOLVIDO.");
    }

    @Override
    public String toString() {
        return "Resolvido";
    }
}