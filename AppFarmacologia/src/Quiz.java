
import com.jtattoo.plaf.aluminium.AluminiumLookAndFeel;
import java.awt.Color;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class Quiz extends javax.swing.JPanel {

    public Quiz() {
        try {
                    UIManager.setLookAndFeel(new AluminiumLookAndFeel()); // linea para cambiar LookAndFeel
                } catch (UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(FarmaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new Fqz();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        ms = new javax.swing.JButton();
        Pquiz = new javax.swing.JButton();

        jPanel1.setPreferredSize(new java.awt.Dimension(719, 547));

        jLabel1.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/Exame.png"))); // NOI18N
        jLabel1.setText("Bienvenid@ a tu Quiz de farmacología");

        jLabel2.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/Lib.png"))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/jun.png"))); // NOI18N

        ms.setFont(new java.awt.Font("Reem Kufi", 2, 14)); // NOI18N
        ms.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Images/Hous.png"))); // NOI18N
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

        Pquiz.setText("Iniciar Quiz ");
        Pquiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PquizActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 129, Short.MAX_VALUE)
                .addComponent(ms))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Pquiz, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(296, 296, 296))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(ms)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(141, 141, 141)
                .addComponent(Pquiz, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(272, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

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

    private void PquizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PquizActionPerformed
        //FarmaFrame.logic.ExtraeR();
        cleanSelect();
        FarmaFrame.mostrarPanel(FarmaFrame.logic.qp1);
    }//GEN-LAST:event_PquizActionPerformed
public static void cleanSelect(){
    FarmaFrame.logic.qui5.rr.setVisible(false);
    FarmaFrame.logic.qui1.G1.clearSelection();
    FarmaFrame.logic.qui1.G2.clearSelection();
    FarmaFrame.logic.qui1.G3.clearSelection();
    FarmaFrame.logic.qui1.G4.clearSelection();
    FarmaFrame.logic.qui1.G5.clearSelection();
    FarmaFrame.logic.qui1.G6.clearSelection();
    FarmaFrame.logic.qui1.G7.clearSelection();
    FarmaFrame.logic.qui2.G8.clearSelection();
    FarmaFrame.logic.qui2.G9.clearSelection();
    FarmaFrame.logic.qui2.G10.clearSelection();
    FarmaFrame.logic.qui2.G11.clearSelection();
    FarmaFrame.logic.qui2.G12.clearSelection();
    FarmaFrame.logic.qui2.G13.clearSelection();
    FarmaFrame.logic.qui2.G14.clearSelection();
    FarmaFrame.logic.qui3.G15.clearSelection();
    FarmaFrame.logic.qui3.G16.clearSelection();
    FarmaFrame.logic.qui3.G17.clearSelection();
    FarmaFrame.logic.qui3.G18.clearSelection();
    FarmaFrame.logic.qui3.G19.clearSelection();
    FarmaFrame.logic.qui3.G20.clearSelection();
    FarmaFrame.logic.qui3.G21.clearSelection();
    FarmaFrame.logic.qui4.G22.clearSelection();
    FarmaFrame.logic.qui4.G23.clearSelection();
    FarmaFrame.logic.qui4.G24.clearSelection();
    FarmaFrame.logic.qui4.G25.clearSelection();
    FarmaFrame.logic.qui4.G26.clearSelection();
    FarmaFrame.logic.qui4.G27.clearSelection();
    FarmaFrame.logic.qui4.G28.clearSelection();
    FarmaFrame.logic.qui4.G29.clearSelection();
    FarmaFrame.logic.qui5.G30.clearSelection();
    FarmaFrame.logic.qui5.G31.clearSelection();
    FarmaFrame.logic.qui5.G32.clearSelection();
    FarmaFrame.logic.qui5.G33.clearSelection();
    FarmaFrame.logic.qui5.G34.clearSelection();
    FarmaFrame.logic.qui5.G35.clearSelection();
    FarmaFrame.logic.qui5.G36.clearSelection();
    FarmaFrame.logic.qui5.G37.clearSelection();
    FarmaFrame.logic.qui5.G38.clearSelection();
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton Pquiz;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    public static javax.swing.JPanel jPanel1;
    public static javax.swing.JButton ms;
    // End of variables declaration//GEN-END:variables
}
