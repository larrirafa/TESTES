package br.com.rpires.dao;

/**
 * @author rodrigo.pires
 */
public class ContratoDao implements IContratoDao {

    @Override
    public void salvar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public void buscar(Long id) {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public void excluir(Long id) {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public void atualizar(Long id) {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }
}
