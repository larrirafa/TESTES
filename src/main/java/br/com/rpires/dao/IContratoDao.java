package br.com.rpires.dao;

/**
 * @author rodrigo.pires
 */
public interface IContratoDao {
    void salvar();

    void buscar(Long id);

    void excluir(Long id);

    void atualizar(Long id);
}
