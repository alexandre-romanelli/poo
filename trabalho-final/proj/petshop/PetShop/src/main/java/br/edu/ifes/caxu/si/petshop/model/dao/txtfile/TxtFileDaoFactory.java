package br.edu.ifes.caxu.si.petshop.model.dao.txtfile;

import br.edu.ifes.caxu.si.petshop.model.dao.DaoFactory;
import br.edu.ifes.caxu.si.petshop.model.dao.EspecieDao;
import br.edu.ifes.caxu.si.petshop.model.dao.PetDao;
import br.edu.ifes.caxu.si.petshop.model.dao.RacaDao;
import br.edu.ifes.caxu.si.petshop.model.dao.ResponsavelDao;

/**
 *
 * @author alexandre
 */
public class TxtFileDaoFactory extends DaoFactory {
  @Override
  public ResponsavelDao getResponsavelDao() {
    return  new TxtFileResponsavelDao();
  }
  @Override
  public EspecieDao getEspecieDao() {
    return new TxtFileEspecieDao();
  }
  @Override
  public RacaDao getRacaDao() {
    return new TxtFileRacaDao();
  }
  @Override
  public PetDao getPetDao() {
    return new TxtFilePetDao();
  }
}
