//import com.jtattoo.plaf.aluminium.AluminiumLookAndFeel;
import com.jtattoo.plaf.luna.LunaLookAndFeel;
import java.awt.BorderLayout;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
public class FarmaFrame extends javax.swing.JFrame {

    public static Inicio in= new Inicio();
    public static String name;
    public static Logic logic= new Logic();
    public static Sesion sesion = new Sesion();
    public static Registro register= new Registro();
    public static String pass="", nameusu="";
    
    /**
     * Creates new form FarmaFrame
     */
    public FarmaFrame() {
        
        initComponents();
        ImageIcon icon = new ImageIcon(getClass().getResource("fondos/Images/iconof.png")); 
        setIconImage(icon.getImage());
        this.setLocationRelativeTo(null);
        //mostrarPanel(sesion);
        mostrarPanel(sesion);
        
    }
    public static void mostrarPanel(JPanel p){      
        PanelMuestra.removeAll();
        PanelMuestra.add(p);
        PanelMuestra.revalidate();
        PanelMuestra.repaint();
    
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelMuestra = new FondoP();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Learning Farmacología");
        setIconImage(getIconImage());
        setMinimumSize(new java.awt.Dimension(750, 579));
        setSize(new java.awt.Dimension(750, 547));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        getContentPane().setLayout(new javax.swing.OverlayLayout(getContentPane()));

        PanelMuestra.setMinimumSize(new java.awt.Dimension(719, 547));
        PanelMuestra.setPreferredSize(new java.awt.Dimension(719, 547));
        PanelMuestra.setLayout(new javax.swing.OverlayLayout(PanelMuestra));
        getContentPane().add(PanelMuestra);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        int sure=JOptionPane.showConfirmDialog(null, "¿Estas seguro que deseas cerrar el programa?","¿?",JOptionPane.YES_NO_OPTION);
        if(sure==0){
            System.exit(0);
        }
    }//GEN-LAST:event_formWindowClosing

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                try {
                    UIManager.setLookAndFeel(new LunaLookAndFeel()); // linea para cambiar LookAndFeel
                } catch (UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(FarmaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                new FarmaFrame().setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JPanel PanelMuestra;
    // End of variables declaration//GEN-END:variables
}
