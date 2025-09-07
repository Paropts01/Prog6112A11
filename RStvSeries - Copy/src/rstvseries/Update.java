package rstvseries;

import javax.swing.JOptionPane;

public class Update extends javax.swing.JFrame {

    public Update() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtSeriesID = new javax.swing.JTextField();
        txtSeriesName = new javax.swing.JTextField();
        txtAgeRestriction = new javax.swing.JTextField();
        txtNumOfEpi = new javax.swing.JTextField();
        lblerrorSeriesID = new javax.swing.JLabel();
        lblerrorSeriesName = new javax.swing.JLabel();
        lblerrorAgeRestriction = new javax.swing.JLabel();
        lblerrorNumOfEpi = new javax.swing.JLabel();
        btnupdate = new javax.swing.JButton();
        lbldone = new javax.swing.JLabel();
        lblerror = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel1.setText("Update your series");

        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 18)); // NOI18N
        jLabel2.setText("Fill in the Information below to update");

        jLabel3.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jLabel3.setText("Series ID");

        jLabel4.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jLabel4.setText("Series Name");

        jLabel5.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jLabel5.setText("Series Age Restriction");

        jLabel6.setFont(new java.awt.Font("Arial Black", 1, 14)); // NOI18N
        jLabel6.setText("Number Of Episodes");

        txtSeriesID.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        txtSeriesID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSeriesIDKeyTyped(evt);
            }
        });

        txtSeriesName.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        txtSeriesName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSeriesNameKeyTyped(evt);
            }
        });

        txtAgeRestriction.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        txtAgeRestriction.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAgeRestrictionKeyTyped(evt);
            }
        });

        txtNumOfEpi.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        txtNumOfEpi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNumOfEpiKeyTyped(evt);
            }
        });

        lblerrorSeriesID.setFont(new java.awt.Font("Arial Black", 3, 12)); // NOI18N
        lblerrorSeriesID.setForeground(java.awt.Color.red);

        lblerrorSeriesName.setFont(new java.awt.Font("Arial Black", 3, 12)); // NOI18N
        lblerrorSeriesName.setForeground(java.awt.Color.red);

        lblerrorAgeRestriction.setFont(new java.awt.Font("Arial Black", 3, 12)); // NOI18N
        lblerrorAgeRestriction.setForeground(java.awt.Color.red);

        lblerrorNumOfEpi.setFont(new java.awt.Font("Arial Black", 3, 12)); // NOI18N
        lblerrorNumOfEpi.setForeground(java.awt.Color.red);

        btnupdate.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        btnupdate.setText("Update");
        btnupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnupdateActionPerformed(evt);
            }
        });

        lbldone.setForeground(java.awt.Color.green);

        lblerror.setForeground(java.awt.Color.red);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblerror, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel2)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGap(67, 67, 67)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtSeriesID)
                                        .addComponent(txtSeriesName)
                                        .addComponent(txtAgeRestriction)
                                        .addComponent(txtNumOfEpi)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(lblerrorAgeRestriction)
                                                .addComponent(lblerrorSeriesID)
                                                .addComponent(lblerrorSeriesName)
                                                .addComponent(lblerrorNumOfEpi))
                                            .addGap(0, 0, Short.MAX_VALUE))))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(lbldone, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnupdate))))))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblerrorSeriesID)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtSeriesID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addComponent(lblerrorSeriesName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtSeriesName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(lblerrorAgeRestriction)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtAgeRestriction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(lblerrorNumOfEpi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtNumOfEpi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnupdate))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lbldone)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblerror)
                .addContainerGap(65, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtSeriesIDKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeriesIDKeyTyped
      lblerrorSeriesID.setText("");
        
        String SeriesID = txtSeriesID.getText().trim();
        
        boolean valid = true;
        
       if(!Valid.isValidSeriesID(SeriesID)) //if loop that checks if the seriesid is valid(if its numbers only)
       {
           lblerrorSeriesID.setText("Series ID must contain numbers only");
       }  
    }//GEN-LAST:event_txtSeriesIDKeyTyped

    private void txtSeriesNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeriesNameKeyTyped
        lblerrorSeriesName.setText("");
        
        String SeriesName = txtSeriesName.getText().trim();
        
        boolean valid = true;
        
       if(!Valid.isValidSeriesName(SeriesName))//if loop that checks if the seriesname is valid(if it has <10 characters)
       {
           lblerrorSeriesName.setText("Series Name must be less than 10");
       }
    }//GEN-LAST:event_txtSeriesNameKeyTyped

    private void txtAgeRestrictionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAgeRestrictionKeyTyped
        lblerrorAgeRestriction.setText("");
        
        String SeriesAgeRestriction = txtAgeRestriction.getText().trim();
        
        boolean valid = true;
        
       if(!Valid.isValidAgeRestriction(SeriesAgeRestriction))//if loop that checks if the agerestriction is valid(if its between 2 and 18)
       {
           lblerrorAgeRestriction.setText("Age must be between 2 and 18!");
       }
    }//GEN-LAST:event_txtAgeRestrictionKeyTyped

    private void txtNumOfEpiKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNumOfEpiKeyTyped
        lblerrorNumOfEpi.setText("");
        
        String NumOfepisodes = txtNumOfEpi.getText().trim();
        
        boolean valid = true;
        
       if(!Valid.isValidNumEpi(NumOfepisodes))
       {
           lblerrorNumOfEpi.setText("Episodes must be numbers only!");
       }
    }//GEN-LAST:event_txtNumOfEpiKeyTyped

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed
       lbldone.setText("");
       lblerror.setText("");
       
        
        try {
        int SeriesID = Integer.parseInt(txtSeriesID.getText().trim());
        String newSeriesName = txtSeriesName.getText().trim();
        int newAgeRestriction = Integer.parseInt(txtAgeRestriction.getText().trim());
        int newEpisodes = Integer.parseInt(txtNumOfEpi.getText().trim());

        
        boolean updated = SeriesModel.updateSeries(SeriesID, newSeriesName,newAgeRestriction, newEpisodes);
        if (updated) {
            lbldone.setText("Series updated successfully.");
        } else {
            lblerror.setText("Series with ID " + SeriesID + " not found.");
        }
    } catch (NumberFormatException ex) {
        lblerror.setText("Series ID, Series Age Restriction and Episodes must be numbers!");
    }
        
        String input = JOptionPane.showInputDialog(
        this,
        "Press 1 to go back to Menu\nPress any other key to Exit");


    if ("1".equals(input)) 
    {
         new Menu().setVisible(true);  // show menu frame
        this.dispose(); // close current frame
     } 
    else 
    {
            System.exit(0);
    }
    }//GEN-LAST:event_btnupdateActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Update.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Update.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Update.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Update.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Update().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnupdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel lbldone;
    private javax.swing.JLabel lblerror;
    private javax.swing.JLabel lblerrorAgeRestriction;
    private javax.swing.JLabel lblerrorNumOfEpi;
    private javax.swing.JLabel lblerrorSeriesID;
    private javax.swing.JLabel lblerrorSeriesName;
    private javax.swing.JTextField txtAgeRestriction;
    private javax.swing.JTextField txtNumOfEpi;
    private javax.swing.JTextField txtSeriesID;
    private javax.swing.JTextField txtSeriesName;
    // End of variables declaration//GEN-END:variables

    public static class Valid {

        public Valid() 
        {
            
        }
        
            public static boolean isValidSeriesID(String id) 
           {
        int i = 0;
        while (i < id.length()) {
            if (!Character.isDigit(id.charAt(i))) {
                return false; // Found a non-digit
            }
            i++;
        }
        return true;
    }

    // 2. Name must be less than 10 characters (for loop)
    public static boolean isValidSeriesName(String name) {
        if (name.length() >= 10) {
            return false; // Too long
        }
        for (int i = 0; i < name.length(); i++) {
            if (!Character.isLetter(name.charAt(i)) && name.charAt(i) != ' ') {
                return false; // Invalid character
            }
        }
        return true;
    }

    // 3. Age restriction between 2 and 18 (if condition)
    public static boolean isValidAgeRestriction(String ageText) {
        try {
            int age = Integer.parseInt(ageText);
            if (age >= 2 && age <= 18) {
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException e) {
            return false; // Not a number
        }
    }

    // 4. Number of episodes must be numbers only (while loop)
    public static boolean isValidNumEpi(String episodes) {
        int i = 0;
        while (i < episodes.length()) {
            if (!Character.isDigit(episodes.charAt(i))) {
                return false;
            }
            i++;
        }
        return !episodes.isEmpty();
     
        }
    }
    
}
