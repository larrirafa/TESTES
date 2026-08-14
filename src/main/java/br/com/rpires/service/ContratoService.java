package br.com.rpires.service;

import br.com.rpires.dao.IContratoDao;

/**
 * @author rodrigo.pires
 */
public class ContratoService implements IContratoService {

    private IContratoDao contratoDao;

    public ContratoService(IContratoDao dao) {
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }

    @Override
    public String buscar(Long id) {
        contratoDao.buscar(id);
        return "Sucesso";
    }

    @Override
    public String excluir(Long id) {
        contratoDao.excluir(id);
        return "Sucesso";
    }

    @Override
    public String atualizar(Long id) {
        contratoDao.atualizar(id);
        return "Sucesso";
    }
}
