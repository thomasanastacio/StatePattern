package estado;

import model.Chamado;

public class EstadoEmAtendimento implements EstadoChamado {

    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("-> Chamado #" + chamado.getCodigo() + " já está EM ATENDIMENTO.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("-> Colocando chamado #" + chamado.getCodigo() + " como AGUARDANDO CLIENTE");
        chamado.setEstado(new EstadoAguardandoCliente());
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("-> Chamado #" + chamado.getCodigo() + " já está EM ATENDIMENTO. Não há resposta pendente de cliente.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("-> Resolvendo chamado #" + chamado.getCodigo());
        chamado.setEstado(new EstadoResolvido());
    }

    @Override
    public void cancelar(Chamado chamado) {
        System.out.println("-> Cancelando chamado #" + chamado.getCodigo());
        chamado.setEstado(new EstadoCancelado());
    }

    @Override
    public String toString() {
        return "Em Atendimento";
    }
}