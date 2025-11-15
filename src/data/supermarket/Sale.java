
package data.supermarket;

import database.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Fathima
 */
public class Sale extends javax.swing.JFrame {

    /**
     * Creates new form Insertdata
     */
    public Sale() {
        initComponents();
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lbltransaction = new javax.swing.JLabel();
        txttransaction = new javax.swing.JTextField();
        lblcusid = new javax.swing.JLabel();
        txtcus = new javax.swing.JTextField();
        lblproductid = new javax.swing.JLabel();
        txtproid = new javax.swing.JTextField();
        lblquantity = new javax.swing.JLabel();
        txtquantity = new javax.swing.JTextField();
        lbldate = new javax.swing.JLabel();
        date = new com.toedter.calendar.JDateChooser();
        lblregion = new javax.swing.JLabel();
        radcmb = new javax.swing.JRadioButton();
        radkalu = new javax.swing.JRadioButton();
        radmatara = new javax.swing.JRadioButton();
        lblpp = new javax.swing.JLabel();
        txtpp = new javax.swing.JTextField();
        btnback = new javax.swing.JButton();
        btnclear = new javax.swing.JButton();
        btnaddsale = new javax.swing.JButton();
        lblproname = new javax.swing.JLabel();
        txtproname = new javax.swing.JTextField();
        lblprounit = new javax.swing.JLabel();
        txtprounit = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setText("Insert Sales");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(614, 614, 614)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(21, 21, 21))
        );

        lbltransaction.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lbltransaction.setForeground(new java.awt.Color(255, 255, 255));
        lbltransaction.setText("Transaction Id");

        txttransaction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttransactionActionPerformed(evt);
            }
        });

        lblcusid.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblcusid.setForeground(new java.awt.Color(255, 255, 255));
        lblcusid.setText("Customer Id");

        lblproductid.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblproductid.setForeground(new java.awt.Color(255, 255, 255));
        lblproductid.setText("Product Id");

        txtproid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtproidActionPerformed(evt);
            }
        });

        lblquantity.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblquantity.setForeground(new java.awt.Color(255, 255, 255));
        lblquantity.setText("Quantity");

        txtquantity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtquantityActionPerformed(evt);
            }
        });

        lbldate.setBackground(new java.awt.Color(0, 153, 153));
        lbldate.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lbldate.setForeground(new java.awt.Color(255, 255, 255));
        lbldate.setText("Date Of Sale");

        lblregion.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblregion.setForeground(new java.awt.Color(255, 255, 255));
        lblregion.setText("Region");

        radcmb.setText("Colombo");

        radkalu.setText("Kalutara");

        radmatara.setText("Matara");

        lblpp.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblpp.setForeground(new java.awt.Color(255, 255, 255));
        lblpp.setText("Total Price");

        btnback.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnback.setText("Back");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });

        btnclear.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnclear.setText("Clear");
        btnclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclearActionPerformed(evt);
            }
        });

        btnaddsale.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnaddsale.setText("Add Sales");
        btnaddsale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddsaleActionPerformed(evt);
            }
        });

        lblproname.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblproname.setForeground(new java.awt.Color(255, 255, 255));
        lblproname.setText("Product Name");

        lblprounit.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblprounit.setForeground(new java.awt.Color(255, 255, 255));
        lblprounit.setText("Product Per Unit");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(81, 81, 81)
                .addComponent(btnback, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(116, 116, 116)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblproductid)
                    .addComponent(lbldate)
                    .addComponent(lblprounit))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtprounit)
                    .addComponent(date, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtproid, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(84, 84, 84)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnclear, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72)
                        .addComponent(btnaddsale, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbltransaction, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblcusid)
                                    .addComponent(lblquantity))
                                .addGap(46, 46, 46)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txttransaction, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtquantity)
                                        .addComponent(txtcus, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(63, 63, 63)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(lblproname)
                                    .addGap(29, 29, 29)
                                    .addComponent(txtproname))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(lblpp)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtpp, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblregion)
                                .addGap(100, 100, 100)
                                .addComponent(radkalu)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(radcmb)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(radmatara)))
                        .addGap(236, 236, 236))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(162, 162, 162)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtproid, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txttransaction, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtproname, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblproname)
                    .addComponent(lbltransaction)
                    .addComponent(lblproductid))
                .addGap(56, 56, 56)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtcus, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblcusid)
                        .addComponent(lblregion)
                        .addComponent(radkalu)
                        .addComponent(radcmb)
                        .addComponent(radmatara))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(date, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbldate, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(62, 62, 62)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtpp, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblpp)
                    .addComponent(txtquantity, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblquantity)
                    .addComponent(txtprounit, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblprounit))
                .addGap(113, 113, 113)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnclear)
                    .addComponent(btnaddsale))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 180, Short.MAX_VALUE)
                .addComponent(btnback)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txttransactionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttransactionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttransactionActionPerformed

    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclearActionPerformed
 txtcus.setText("");
        txtpp.setText("");
        txtproid.setText("");
        txtproname.setText("");
        txtprounit.setText("");
        txtquantity.setText("");
        txttransaction.setText("");

        // Clear date chooser
        date.setDate(null);

        // Clear radio button selections
        radcmb.setSelected(false);
        radkalu.setSelected(false);
        radmatara.setSelected(false);

        // TODO add your handling code here:
        
        
    }//GEN-LAST:event_btnclearActionPerformed

    private void btnaddsaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddsaleActionPerformed

        String lblproid = txtproid.getText();
        String lbltransaction = txttransaction.getText();
        String lblproname = txtproname.getText();
        String lblprounit = txtprounit.getText();
        String lblpp = txtpp.getText(); // Price per unit
        String lblquantity = txtquantity.getText();
        Date lbldate = date.getDate(); // Assuming a JDateChooser is used
        String lblcus = txtcus.getText();
        boolean role = radkalu.isSelected() ? true : radcmb.isSelected() ? true : radmatara.isSelected();

        // Check if required fields are filled
        if (!lblproid.equals("") && !lbltransaction.equals("") && lbldate != null
                && !lblcus.equals("") && !lblquantity.equals("")) {
            try {
                // Convert input values to appropriate types
                int productId = Integer.parseInt(lblproid);
                int transactionId = Integer.parseInt(lbltransaction);
                int customerId = Integer.parseInt(lblcus);
                int quantity = Integer.parseInt(lblquantity);
                double pricePerUnit = Double.parseDouble(lblpp);
                double totalPrice = quantity * pricePerUnit; // Calculate total price
                String region = role ? (radkalu.isSelected() ? "Kalutara" : "Colombo") : "Matara";

                // Format date to match the database format
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String formattedDate = sdf.format(lbldate);

                // Insert the data into the database
                Connection con = database.getConnection();
                String query = "INSERT INTO Sales (ProductId, TransactionId, ProductName, DateofSale, Customerid, Region, Quantity, TotalPrice) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setInt(1, productId);
                pst.setInt(2, transactionId);
                pst.setString(3, lblproname);
                pst.setString(4, formattedDate);
                pst.setInt(5, customerId);
                pst.setString(6, region);
                pst.setInt(7, quantity);
                pst.setDouble(8, totalPrice);

                int result = pst.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Sale record added successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to add sale record.");
                }

            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter valid numbers for Product ID, Transaction ID, Quantity, and Price.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please fill in all the required fields.");
        }

    }//GEN-LAST:event_btnaddsaleActionPerformed

    private void txtproidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtproidActionPerformed
        // TODO add your handling code here:
        String productId = txtproid.getText();
        if (!productId.equals("")) {
            try {
                Connection con = database.getConnection();
                String query = "SELECT ProductName, PriceOfaproduct FROM product WHERE ProductId = ?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, Integer.parseInt(productId));
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    txtproname.setText(rs.getString("ProductName"));
                    txtpp.setText(String.valueOf(rs.getDouble("PriceOfaproduct")));
                } else {
                    JOptionPane.showMessageDialog(null, "Product ID not found.");
                }

            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Invalid Product ID. Please enter a valid number.");
            }
        }
    }//GEN-LAST:event_txtproidActionPerformed

    private void txtquantityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtquantityActionPerformed
        // TODO add your handling code here:
        String quantityText = txtquantity.getText();
        String priceText = txtpp.getText();

        if (!quantityText.equals("") && !priceText.equals("")) {
            try {
                int quantity = Integer.parseInt(quantityText);
                double pricePerUnit = Double.parseDouble(priceText);
                double totalPrice = quantity * pricePerUnit;

                txtpp.setText(String.valueOf(totalPrice)); // Assuming txttotalprice is a field to display the total price
            } catch (NumberFormatException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Invalid Quantity or Price. Please enter valid numbers.");
            }
        }
    }//GEN-LAST:event_txtquantityActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
        // TODO add your handling code here:
        
        Admindashboard adminDashboard = new Admindashboard(); // Assuming this class exists
        adminDashboard.setVisible(true);
    }//GEN-LAST:event_btnbackActionPerformed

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
            java.util.logging.Logger.getLogger(Sale.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Sale.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Sale.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Sale.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Sale().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnaddsale;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnclear;
    private com.toedter.calendar.JDateChooser date;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblcusid;
    private javax.swing.JLabel lbldate;
    private javax.swing.JLabel lblpp;
    private javax.swing.JLabel lblproductid;
    private javax.swing.JLabel lblproname;
    private javax.swing.JLabel lblprounit;
    private javax.swing.JLabel lblquantity;
    private javax.swing.JLabel lblregion;
    private javax.swing.JLabel lbltransaction;
    private javax.swing.JRadioButton radcmb;
    private javax.swing.JRadioButton radkalu;
    private javax.swing.JRadioButton radmatara;
    private javax.swing.JTextField txtcus;
    private javax.swing.JTextField txtpp;
    private javax.swing.JTextField txtproid;
    private javax.swing.JTextField txtproname;
    private javax.swing.JTextField txtprounit;
    private javax.swing.JTextField txtquantity;
    private javax.swing.JTextField txttransaction;
    // End of variables declaration//GEN-END:variables
}
