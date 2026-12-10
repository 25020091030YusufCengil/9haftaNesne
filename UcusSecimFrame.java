/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Main;

import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

public class UcusSecimFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UcusSecimFrame.class.getName());

    private final UcusSecim us = new UcusSecim();

    private String nereden = "Kocaeli";
    private String nereye = "Ağrı";
    private String tarih = "05.05.2026";
    private String yolcuSinifi = "1 Yolcu - Ekonomi";
    private boolean tabloGuncelleniyor = false;

    public UcusSecimFrame() {
        initComponents();
        setTitle("Felek Jet - Uçuş Seçimi");
        getContentPane().setBackground(new java.awt.Color(244, 247, 252));
        setLocationRelativeTo(null);
        jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        sinifGrubunuAyarla();
        tabloDinleyicisiniEkle();
        guncelleToplamFiyat();
        ustBilgiGuncelle();
    }

    public UcusSecimFrame(String nereden, String nereye, String tarih, String yolcuSinifi) {
        this();
        if (nereden != null && !nereden.isBlank()) {
            this.nereden = nereden.trim();
        }
        if (nereye != null && !nereye.isBlank()) {
            this.nereye = nereye.trim();
        }
        if (tarih != null && !tarih.isBlank()) {
            this.tarih = tarih.trim();
        }
        if (yolcuSinifi != null && !yolcuSinifi.isBlank()) {
            this.yolcuSinifi = yolcuSinifi.trim();
        }

        if (this.yolcuSinifi.toLowerCase().contains("business")) {
            jRadioButton2.setSelected(true);
        } else {
            jRadioButton1.setSelected(true);
        }

        guncelleToplamFiyat();
        ustBilgiGuncelle();
    }

    private void sinifGrubunuAyarla() {
        ButtonGroup grup = new ButtonGroup();
        grup.add(jRadioButton1); // EcoFly
        grup.add(jRadioButton2); // Business
        jRadioButton1.setSelected(true);
    }

    private void tabloDinleyicisiniEkle() {
        jTable1.getModel().addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (tabloGuncelleniyor) {
                    return;
                }
                if (e.getColumn() == 6 && e.getFirstRow() >= 0) {
                    int secilenSatir = e.getFirstRow();
                    if (Boolean.TRUE.equals(jTable1.getValueAt(secilenSatir, 6))) {
                        tabloGuncelleniyor = true;
                        for (int i = 0; i < jTable1.getRowCount(); i++) {
                            if (i != secilenSatir && Boolean.TRUE.equals(jTable1.getValueAt(i, 6))) {
                                jTable1.setValueAt(false, i, 6);
                            }
                        }
                        tabloGuncelleniyor = false;
                    }
                }
                guncelleToplamFiyat();
            }
        });
    }

    private int seciliSatirIndeksi() {
        for (int i = 0; i < jTable1.getRowCount(); i++) {
            if (Boolean.TRUE.equals(jTable1.getValueAt(i, 6))) {
                return i;
            }
        }
        return -1;
    }

    private int seciliToplamHesapla() {
        boolean businessMi = jRadioButton2.isSelected();
        int yolcuSayisi = us.yolcuSayisiniCoz(yolcuSinifi);
        int araToplam = 0;

        for (int i = 0; i < jTable1.getRowCount(); i++) {
            Object seciliKutusu = jTable1.getValueAt(i, 6);
            if (Boolean.TRUE.equals(seciliKutusu)) {
                Object fiyatHucre = jTable1.getValueAt(i, 5);
                if (fiyatHucre != null) {
                    int fiyat = Integer.parseInt(fiyatHucre.toString().trim());
                    araToplam += us.toplamHesap(fiyat, businessMi, yolcuSayisi);
                }
            }
        }
        return araToplam;
    }

    private void guncelleToplamFiyat() {
        int araToplam = seciliToplamHesapla();
        jLabel3.setText("Toplam: " + araToplam + " TL");
        ustBilgiGuncelle();
    }

    private void ustBilgiGuncelle() {
        boolean businessMi = jRadioButton2.isSelected();
        String seciliSefer = "";
        String kalkisSaat = "";
        String varisSaat = "";

        int satir = seciliSatirIndeksi();
        if (satir >= 0) {
            Object seferObj = jTable1.getValueAt(satir, 0);
            Object kObj = jTable1.getValueAt(satir, 1);
            Object vObj = jTable1.getValueAt(satir, 2);

            seciliSefer = (seferObj != null) ? seferObj.toString() : "";
            kalkisSaat = (kObj != null) ? kObj.toString() : "";
            varisSaat = (vObj != null) ? vObj.toString() : "";
        }

        String metin = us.ustBilgiMetniOlustur(
                nereden,
                nereye,
                tarih,
                yolcuSinifi,
                businessMi,
                seciliSefer,
                kalkisSaat,
                varisSaat
        );

        jLabel2.setText(metin);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlHeader.setBackground(new java.awt.Color(15, 42, 74));

        jButton2.setBackground(new java.awt.Color(255, 255, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(15, 42, 74));
        jButton2.setText("Ana Sayfa");
        jButton2.setFocusPainted(false);
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Uçuş Özeti");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"FJ-101", "08:30", "09:45", "1s 15dk", Integer.valueOf(20), Integer.valueOf(2300), Boolean.FALSE},
                {"FJ-102", "12:15", "13:50", "1s 35dk", Integer.valueOf(15), Integer.valueOf(2000), Boolean.FALSE},
                {"FJ-103", "16:45", "18:00", "1s 15dk", Integer.valueOf(9), Integer.valueOf(2200), Boolean.FALSE},
                {"FJ-104", "20:30", "23:30", "3s", Integer.valueOf(30), Integer.valueOf(1700), Boolean.FALSE}
            },
            new String [] {
                "Sefer No", "Kalkış", "Varış", "Süre", "Boş Koltuk", "Fiyat (TL)", "Seçili"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setRowHeight(32);
        jTable1.setSelectionBackground(new java.awt.Color(227, 236, 248));
        jTable1.setSelectionForeground(new java.awt.Color(15, 42, 74));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 210, 225)));

        jRadioButton1.setBackground(new java.awt.Color(255, 255, 255));
        jRadioButton1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jRadioButton1.setText("EcoFly");
        jRadioButton1.addActionListener(this::jRadioButton1ActionPerformed);

        jRadioButton2.setBackground(new java.awt.Color(255, 255, 255));
        jRadioButton2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jRadioButton2.setText("Business (+1000 TL)");
        jRadioButton2.addActionListener(this::jRadioButton2ActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(180, 30, 45));
        jLabel3.setText("Toplam: 0 TL");

        jButton1.setBackground(new java.awt.Color(200, 35, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Koltuk Seçimine Geç");
        jButton1.setFocusPainted(false);
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jRadioButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jRadioButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 120, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton1)
                    .addComponent(jRadioButton2)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        guncelleToplamFiyat();
    }//GEN-LAST:event_jTable1MouseClicked

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        guncelleToplamFiyat();
    }//GEN-LAST:event_jRadioButton1ActionPerformed

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        guncelleToplamFiyat();
    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        AnaSayfaFrame as = new AnaSayfaFrame();
        as.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int satir = seciliSatirIndeksi();
        if (satir < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Lütfen önce tablodan bir uçuş seçiniz (Seçili kutucuğunu işaretleyiniz).",
                    "Uçuş Seçilmedi",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String seferNo = jTable1.getValueAt(satir, 0).toString().trim();
        String kalkisSaat = jTable1.getValueAt(satir, 1).toString().trim();
        String varisSaat = jTable1.getValueAt(satir, 2).toString().trim();
        String saatBilgisi = kalkisSaat + " - " + varisSaat;
        String rota = nereden + " -> " + nereye;
        String aktifSinif = jRadioButton2.isSelected() ? "Business" : "Ekonomi";
        int toplamTutar = seciliToplamHesapla();

        KoltukVeCheckInFrame ck = new KoltukVeCheckInFrame(
                seferNo,
                rota,
                tarih,
                saatBilgisi,
                aktifSinif,
                toplamTutar,
                nereden,
                nereye,
                yolcuSinifi
        );
        ck.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new UcusSecimFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel pnlHeader;
    // End of variables declaration//GEN-END:variables
}
