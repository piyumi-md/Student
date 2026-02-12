
package sams;
import sams.Dashboard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class CourseManagement extends javax.swing.JFrame {
    public CourseManagement(){
    setTitle("Course Management");
        setSize(950, 600);
        setLayout(null);
        setLocationRelativeTo(null);
    }
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CourseManagement.class.getName());
    JTextField txtCourseName;
    JPasswordField txtCredits;
    JButton btnSave;
    
    
    
    {
        initComponents();
    }

    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        labelcoursename = new javax.swing.JLabel();
        labelcredits = new javax.swing.JLabel();
        txtcoursename = new javax.swing.JTextField();
        txtcredits = new javax.swing.JTextField();
        btnsave = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        btnclear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table2 = new javax.swing.JTable();
        btndelete = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtcourseid = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelcoursename.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelcoursename.setForeground(new java.awt.Color(255, 255, 255));
        labelcoursename.setText("Course Name :");
        getContentPane().add(labelcoursename, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 110, -1));

        labelcredits.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelcredits.setForeground(new java.awt.Color(255, 255, 255));
        labelcredits.setText("Credits :");
        getContentPane().add(labelcredits, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, 92, -1));

        txtcoursename.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcoursenameActionPerformed(evt);
            }
        });
        getContentPane().add(txtcoursename, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 213, -1));

        txtcredits.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcreditsActionPerformed(evt);
            }
        });
        getContentPane().add(txtcredits, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 310, 213, -1));

        btnsave.setBackground(new java.awt.Color(51, 51, 51));
        btnsave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsave.setForeground(new java.awt.Color(255, 255, 255));
        btnsave.setText("Save");
        btnsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnsave, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 400, 90, -1));

        btnback.setBackground(new java.awt.Color(51, 51, 51));
        btnback.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnback.setForeground(new java.awt.Color(255, 255, 255));
        btnback.setText("Back");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });
        getContentPane().add(btnback, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 400, 80, -1));

        btnclear.setBackground(new java.awt.Color(51, 51, 51));
        btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnclear.setForeground(new java.awt.Color(255, 255, 255));
        btnclear.setText("Clear");
        btnclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclearActionPerformed(evt);
            }
        });
        getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 400, 80, -1));

        table2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Java Programming", "3"},
                {"2", "Database System", "4"},
                {"3", "Software Engineering", "3"},
                {"4", "Web Development", "3"},
                {"5", "Data Structure", "4"},
                {"6", "Computer Networks", "3"}
            },
            new String [] {
                "CourseID", "CourseName", "Credits"
            }
        ));
        jScrollPane1.setViewportView(table2);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 130, -1, 320));

        btndelete.setBackground(new java.awt.Color(0, 51, 102));
        btndelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btndelete.setForeground(new java.awt.Color(255, 255, 255));
        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });
        getContentPane().add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 70, 100, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Course Management");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 270, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Course ID :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 250, -1, -1));

        txtcourseid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcourseidActionPerformed(evt);
            }
        });
        getContentPane().add(txtcourseid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 210, -1));

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 970, 570));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtcoursenameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcoursenameActionPerformed
        JLabel l1 = new JLabel("Course Name");
        l1.setBounds(30, 40, 100, 30);
        add(l1);
       
        txtcoursename.setBounds(140, 40, 150, 30);
        add(txtcoursename);


    }//GEN-LAST:event_txtcoursenameActionPerformed

    private void txtcreditsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcreditsActionPerformed
        JLabel l2 = new JLabel("Credits");
        l2.setBounds(30, 90, 100, 30);
        add(l2);

        
        txtcredits.setBounds(140, 90, 150, 30);
        add(txtcredits);


    }//GEN-LAST:event_txtcreditsActionPerformed

    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
       

        setVisible(true);
        JOptionPane.showMessageDialog(this, "Course Details Added");
        
        String Courseid = txtcourseid.getText().trim();
        String Coursename = txtcoursename.getText().trim();
        String Credits = txtcredits.getText().trim();

    // Validation
    if (Courseid.isEmpty() || Coursename.isEmpty()|| Credits.isEmpty ()) {
        JOptionPane.showMessageDialog(this, "Please fill all the fields");
        return;
    }

    // Use table1, not jTable1
    DefaultTableModel model = (DefaultTableModel) table2.getModel();
    model.addRow(new Object[]{Courseid,Coursename, Credits});

     // success message + clear fields

    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
    Dashboard d = new Dashboard();
    d.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclearActionPerformed
       clear();
    }//GEN-LAST:event_btnclearActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
              DefaultTableModel model = (DefaultTableModel) table2.getModel();
    int selectedRow = table2.getSelectedRow();

    if (selectedRow >= 0) {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this row?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            model.removeRow(selectedRow);
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a row to delete.");
    }  // TODO add your handling code here:
    }//GEN-LAST:event_btndeleteActionPerformed

    private void txtcourseidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcourseidActionPerformed
        JLabel l3 = new JLabel("Course ID");
        l3.setBounds(30, 90, 100, 30);
        add(l3);

        
        txtcredits.setBounds(140, 90, 150, 30);
        add(txtcredits);        // TODO add your handling code here:
    }//GEN-LAST:event_txtcourseidActionPerformed
 private void clear() {
        txtcoursename.setText("");
        txtcourseid.setText("");
        txtcredits.setText("");
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
      new CourseManagement();
        java.awt.EventQueue.invokeLater(() -> new CourseManagement().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnclear;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnsave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelcoursename;
    private javax.swing.JLabel labelcredits;
    private javax.swing.JTable table2;
    private javax.swing.JTextField txtcourseid;
    private javax.swing.JTextField txtcoursename;
    private javax.swing.JTextField txtcredits;
    // End of variables declaration//GEN-END:variables
}
