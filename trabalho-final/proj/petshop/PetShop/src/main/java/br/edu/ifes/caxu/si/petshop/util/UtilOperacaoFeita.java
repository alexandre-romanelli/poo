package br.edu.ifes.caxu.si.petshop.util;

/**
 *
 * @author alexr
 */
public class UtilOperacaoFeita {

  private boolean operacaoFeita;

  public UtilOperacaoFeita() {
    operacaoFeita = false;
  }

  public void setValue(boolean operacaoFeita) {
    this.operacaoFeita = operacaoFeita;
  }

  public boolean getOperacaoFeita() {
    return operacaoFeita;
  }
}
