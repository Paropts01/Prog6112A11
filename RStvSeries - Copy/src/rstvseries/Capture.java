package rstvseries;

import javax.swing.JOptionPane;

public class Capture extends javax.swing.JFrame
    {

    public Capture() {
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
        txtSeriesAgeRestriction = new javax.swing.JTextField();
        txtNumOfEpi = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        lblerrorSeriesID = new javax.swing.JLabel();
        lblerrorSeriesName = new javax.swing.JLabel();
        lblerrorAgeRestriction = new javax.swing.JLabel();
        lblerrorNumOfEpi = new javax.swing.JLabel();
        lbldone = new javax.swing.JLabel();
        lblerror = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        jLabel1.setText("Capture Series");

        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 18)); // NOI18N
        jLabel2.setText("Fill in the information below");

        jLabel3.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        jLabel3.setText("Series ID");

        jLabel4.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        jLabel4.setText("Series Age Restriction");

        jLabel5.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        jLabel5.setText("Series Name");

        jLabel6.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        jLabel6.setText("Number of episodes");

        txtSeriesID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSeriesIDKeyTyped(evt);
            }
        });

        txtSeriesName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSeriesNameKeyTyped(evt);
            }
        });

        txtSeriesAgeRestriction.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSeriesAgeRestrictionKeyTyped(evt);
            }
        });

        txtNumOfEpi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNumOfEpiKeyTyped(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        jButton1.setText("Capture");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        lblerrorSeriesID.setForeground(java.awt.Color.red);

        lblerrorSeriesName.setForeground(java.awt.Color.red);

        lblerrorAgeRestriction.setForeground(java.awt.Color.red);

        lblerrorNumOfEpi.setForeground(java.awt.Color.red);

        lbldone.setForeground(java.awt.Color.green);

        lblerror.setForeground(java.awt.Color.red);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel2)
                .addContainerGap(83, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbldone, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6)
                    .addComponent(lblerror, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtSeriesID, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                        .addComponent(txtSeriesName)
                        .addComponent(txtSeriesAgeRestriction)
                        .addComponent(txtNumOfEpi)
                        .addComponent(lblerrorSeriesID, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblerrorSeriesName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblerrorAgeRestriction, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblerrorNumOfEpi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(57, 57, 57))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jLabel3))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblerrorSeriesID)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSeriesID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(4, 4, 4)
                .addComponent(lblerrorSeriesName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtSeriesName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addComponent(lblerrorAgeRestriction)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtSeriesAgeRestriction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblerrorNumOfEpi)
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtNumOfEpi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbldone)
                    .addComponent(jButton1))
                .addGap(18, 18, 18)
                .addComponent(lblerror)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    lbldone.setText(""); //this code sets the labels close to the button empty so they can not be seen    
    lblerror.setText("");

    if (txtSeriesID.getText().isEmpty() || 
        txtSeriesName.getText().isEmpty() || 
        txtSeriesAgeRestriction.getText().isEmpty() || 
        txtNumOfEpi.getText().isEmpty()) 
    {
        
        lblerror.setText(" Please fill in all fields.");
        return;
    }//if loop that will not allow the user to capture series when not all the information is filled in the text fields

    try {
        int SeriesID = Integer.parseInt(txtSeriesID.getText().trim());
        String SeriesName = txtSeriesName.getText().trim();
        int AgeRestriction = Integer.parseInt(txtSeriesAgeRestriction.getText().trim());
        int NumOfEpi = Integer.parseInt(txtNumOfEpi.getText().trim());

        Series s = new Series(SeriesID, SeriesName, AgeRestriction, NumOfEpi  );
        SeriesModel.addSeries(s);

        lbldone.setText(" Series Captured Successfully!");

        txtSeriesID.setText("");
        txtSeriesName.setText("");
        txtSeriesAgeRestriction.setText("");
        txtNumOfEpi.setText("");

    } catch (NumberFormatException ex) {
        lblerror.setText(" Series ID,Series Age Restriction and Episodes must be numbers!");
    }
    
    // exit optin code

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
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtSeriesIDKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeriesIDKeyTyped
       lblerrorSeriesID.setText("");
        
        String SeriesID = txtSeriesID.getText().trim();
        
        boolean valid = false;
        
       if(!Valid.isValidSeriesID(SeriesID))
       {
           lblerrorSeriesID.setText("Series ID must contain numbers only");
       }   
    }//GEN-LAST:event_txtSeriesIDKeyTyped

    private void txtSeriesNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeriesNameKeyTyped
       lblerrorSeriesName.setText("");
        
        String SeriesName = txtSeriesName.getText().trim();
        
        boolean valid = true;
        
       if(!Valid.isValidSeriesName(SeriesName))
       {
           lblerrorSeriesName.setText("Series Name must be less than 10");
       }
    }//GEN-LAST:event_txtSeriesNameKeyTyped

    private void txtSeriesAgeRestrictionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeriesAgeRestrictionKeyTyped
     lblerrorAgeRestriction.setText("");
        
        String SeriesAgeRestriction = txtSeriesAgeRestriction.getText().trim();
        
        boolean valid = false;
        
       if(!Valid.isValidAgeRestriction(SeriesAgeRestriction))
       {
           lblerrorAgeRestriction.setText("Age must be between 2 and 18!");
       }     
    }//GEN-LAST:event_txtSeriesAgeRestrictionKeyTyped

    private void txtNumOfEpiKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNumOfEpiKeyTyped
      lblerrorNumOfEpi.setText("");
        
        String NumOfepisodes = txtNumOfEpi.getText().trim();
        
        boolean valid = true;
        
       if(!Valid.isValidNumEpi(NumOfepisodes))
       {
           lblerrorNumOfEpi.setText("Episodes must be numbers only!");
       }  
    }//GEN-LAST:event_txtNumOfEpiKeyTyped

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
            java.util.logging.Logger.getLogger(Capture.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Capture.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Capture.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Capture.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Capture().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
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
    private javax.swing.JTextField txtNumOfEpi;
    private javax.swing.JTextField txtSeriesAgeRestriction;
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
