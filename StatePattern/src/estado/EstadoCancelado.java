package estado;

import model.Chamado;

public class EstadoCancelado implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("-> Não é possível atender um chamado CANCELADO.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("-> Não é possível aguardar cliente: chamado está CANCELADO.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("-> Não é possível responder cliente: chamado está CANCELADO.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("-> Não é possível resolver: chamado está CANCELADO.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("-> Chamado #" + chamado.getCodigo() + " já está CANCELADO.");
    }

    @Override
    public String toString() {
        return "Cancelado";
    }
}