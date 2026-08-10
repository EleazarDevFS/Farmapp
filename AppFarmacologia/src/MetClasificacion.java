
import com.jtattoo.plaf.aluminium.AluminiumLookAndFeel;
import java.awt.Color;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class MetClasificacion extends javax.swing.JPanel {

    /**
     * Creates new form MetClasificacion
     */
    public MetClasificacion() {
        try {
                    UIManager.setLookAndFeel(new AluminiumLookAndFeel()); // linea para cambiar LookAndFeel
                } catch (UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(FarmaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
                initComponents();
                jLabel3.setVisible(false);
        FarmaFrame.logic.InicializaListas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pmet = new FondoP();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        t = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        m = new javax.swing.JButton();
        q = new javax.swing.JButton();
        o = new javax.swing.JButton();
        ms = new javax.swing.JButton();

        setMinimumSize(new java.awt.Dimension(419, 547));

        pmet.setPreferredSize(new java.awt.Dimension(719, 547));

        jLabel1.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        jLabel1.setText("Escoge la clasificación que deseas estudiar");

        jLabel2.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        jLabel2.setText("Clasificación por:");

        t.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        t.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/terap.png"))); // NOI18N
        t.setText("Uso Terapéutico");
        t.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        jLabel3.setText("Para cancelar la prueba escriba \"salir\" en la respuesta");

        m.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        m.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/meca.png"))); // NOI18N
        m.setText("Mecanismo de Acción");
        m.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mActionPerformed(evt);
            }
        });

        q.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        q.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/quim.png"))); // NOI18N
        q.setText("Estructura Química");
        q.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                qActionPerformed(evt);
            }
        });

        o.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        o.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/org.png"))); // NOI18N
        o.setText("Sistema Orgánico");
        o.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                oActionPerformed(evt);
            }
        });

        ms.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/Hous.png"))); // NOI18N
        ms.setOpaque(true);
        ms.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                msMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                msMouseExited(evt);
            }
        });
        ms.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                msActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pmetLayout = new javax.swing.GroupLayout(pmet);
        pmet.setLayout(pmetLayout);
        pmetLayout.setHorizontalGroup(
            pmetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pmetLayout.createSequentialGroup()
                .addContainerGap(226, Short.MAX_VALUE)
                .addGroup(pmetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pmetLayout.createSequentialGroup()
                        .addGroup(pmetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pmetLayout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(40, 40, 40))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pmetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(t, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(m, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(q, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(o, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(247, 247, 247))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pmetLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(175, 175, 175))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pmetLayout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(205, 205, 205))
                    .addComponent(ms, javax.swing.GroupLayout.Alignment.TRAILING)))
        );
        pmetLayout.setVerticalGroup(
            pmetLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pmetLayout.createSequentialGroup()
                .addComponent(ms)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGap(60, 60, 60)
                .addComponent(jLabel2)
                .addGap(38, 38, 38)
                .addComponent(t)
                .addGap(57, 57, 57)
                .addComponent(m)
                .addGap(55, 55, 55)
                .addComponent(q)
                .addGap(55, 55, 55)
                .addComponent(o)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pmet, javax.swing.GroupLayout.DEFAULT_SIZE, 731, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pmet, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tActionPerformed
        try{
            FarmaFrame.logic.haceT();
        }catch(Exception e){
              JOptionPane.showMessageDialog(null,"REGRESANDO...","Cancelado",JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_tActionPerformed

    private void mActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mActionPerformed
      try{
        FarmaFrame.logic.haceM();
      }catch(Exception e){
           JOptionPane.showMessageDialog(null,"REGRESANDO...","Cancelado",JOptionPane.INFORMATION_MESSAGE);
      }  
    }//GEN-LAST:event_mActionPerformed

    private void qActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qActionPerformed
      try{
        FarmaFrame.logic.haceQ();
      }catch(Exception e){
           JOptionPane.showMessageDialog(null,"REGRESANDO...","Cancelado",JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_qActionPerformed

    private void oActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_oActionPerformed
       try{
        FarmaFrame.logic.haceO();
       }catch(Exception e){
           JOptionPane.showMessageDialog(null,"REGRESANDO...","Cancelado",JOptionPane.INFORMATION_MESSAGE);
        }  
    }//GEN-LAST:event_oActionPerformed

    private void msActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_msActionPerformed
        ms.setBackground(Color.white);
        int ans=JOptionPane.showConfirmDialog(null, "¿Estas seguro de volver al inicio?","WARNING",JOptionPane.YES_NO_OPTION);
        if(ans==0){
            FarmaFrame.mostrarPanel(FarmaFrame.in);
        }
    }//GEN-LAST:event_msActionPerformed

    private void msMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_msMouseEntered
       ms.setBackground(Color.red);
    }//GEN-LAST:event_msMouseEntered

    private void msMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_msMouseExited
        ms.setBackground(Color.white);
    }//GEN-LAST:event_msMouseExited


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    public static javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    public static javax.swing.JButton m;
    private javax.swing.JButton ms;
    public static javax.swing.JButton o;
    public static javax.swing.JPanel pmet;
    public static javax.swing.JButton q;
    public static javax.swing.JButton t;
    // End of variables declaration//GEN-END:variables
}
