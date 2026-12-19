package br.edu.ifes.caxu.si.petshop;

import br.edu.ifes.caxu.si.petshop.model.Entidade;
import br.edu.ifes.caxu.si.petshop.model.Especie;
import br.edu.ifes.caxu.si.petshop.view.FrameTabelaPet;

/**
 *
 * @author alexandre
 */
public class PetShop {

  public static void teste() {
    Especie x = new Especie(1);
    Entidade y = x;
    Especie z = (Especie) y;
  }

  public static void main(String[] args) {
    teste();
    java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrameTabelaPet.class.getName());
    try {
      for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
        if ("Nimbus".equals(info.getName())) {
          javax.swing.UIManager.setLookAndFeel(info.getClassName());
          break;
        }
      }
    } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
      logger.log(java.util.logging.Level.SEVERE, null, ex);
    }
    java.awt.EventQueue.invokeLater(() -> new FrameTabelaPet().setVisible(true));
  }
}
