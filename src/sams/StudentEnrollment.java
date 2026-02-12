
package sams;
import java.awt.PopupMenu;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import sams.Dashboard;





public class StudentEnrollment extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StudentEnrollment.class.getName());
    JTextField txtStudentid;
    JPasswordField txtCourseid;
    JButton btnSave;
    private PopupMenu enrollment;
    
    
    
    public StudentEnrollment() {
        setTitle("Student Enrollment");
        setSize(950, 600);
        setLayout(null);
        setLocationRelativeTo(null);


        
        
        initComponents();
         
 

    }

    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        labelstudentid = new javax.swing.JLabel();
        labelcourseid = new javax.swing.JLabel();
        txtstudentid = new javax.swing.JTextField();
        txtcourseid = new javax.swing.JTextField();
        btnback = new javax.swing.JButton();
        btnclear = new javax.swing.JButton();
        btnadd = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        table1 = new javax.swing.JTable();
        btndelete = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtenrollmentdate = new javax.swing.JTextField();
        txtenrollmentid = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();

        jButton1.setText("jButton1");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelstudentid.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelstudentid.setForeground(new java.awt.Color(255, 255, 255));
        labelstudentid.setText("Student ID :");
        getContentPane().add(labelstudentid, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 85, -1));

        labelcourseid.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelcourseid.setForeground(new java.awt.Color(255, 255, 255));
        labelcourseid.setText("Course ID :");
        getContentPane().add(labelcourseid, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, 85, 30));

        txtstudentid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtstudentidActionPerformed(evt);
            }
        });
        getContentPane().add(txtstudentid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 210, 237, -1));

        txtcourseid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcourseidActionPerformed(evt);
            }
        });
        getContentPane().add(txtcourseid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, 237, -1));

        btnback.setBackground(new java.awt.Color(51, 51, 51));
        btnback.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnback.setForeground(new java.awt.Color(255, 255, 255));
        btnback.setText("Back");
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });
        getContentPane().add(btnback, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 410, -1, -1));

        btnclear.setBackground(new java.awt.Color(51, 51, 51));
        btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnclear.setForeground(new java.awt.Color(255, 255, 255));
        btnclear.setText("Clear");
        btnclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclearActionPerformed(evt);
            }
        });
        getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 410, 80, -1));

        btnadd.setBackground(new java.awt.Color(51, 51, 51));
        btnadd.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnadd.setForeground(new java.awt.Color(255, 255, 255));
        btnadd.setText("Add");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });
        getContentPane().add(btnadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 410, 80, -1));

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "1", "1", "2026-02-01"},
                {"2", "2", "2", "2026-02-02"},
                {"3", "3", "3", "2026-02-03"},
                {"4", "4", "4", "2026-02-04"},
                {"5", "5", "5", "2026-02-05"},
                {"6", "6", "6", "2026-02-06"}
            },
            new String [] {
                "EnrollmentID", "StudentID", "CourseID", "EnrollmentDate"
            }
        ));
        table1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(table1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 90, -1, 330));

        btndelete.setBackground(new java.awt.Color(0, 51, 102));
        btndelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btndelete.setForeground(new java.awt.Color(255, 255, 255));
        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });
        getContentPane().add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 40, 100, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Student Enrollment");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 240, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Enrollment ID :");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Enrollment Date :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 330, -1, -1));

        txtenrollmentdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtenrollmentdateActionPerformed(evt);
            }
        });
        getContentPane().add(txtenrollmentdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 330, 240, -1));

        txtenrollmentid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtenrollmentidActionPerformed(evt);
            }
        });
        getContentPane().add(txtenrollmentid, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, 230, -1));

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));
        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 970, 510));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtstudentidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtstudentidActionPerformed
        JLabel l1 = new JLabel("Student ID");
        l1.setBounds(30, 40, 100, 30);
        add(l1);

        
        txtstudentid.setBounds(140, 40, 150, 30);
        add(txtstudentid);

    }//GEN-LAST:event_txtstudentidActionPerformed

    private void txtcourseidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcourseidActionPerformed
       JLabel l2 = new JLabel("Course ID");
        l2.setBounds(30, 90, 100, 30);
        add(l2);

       
        txtcourseid.setBounds(140, 90, 150, 30);
        add(txtcourseid);


    }//GEN-LAST:event_txtcourseidActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
    Dashboard d = new Dashboard();
    d.setVisible(true);
    this.dispose();

    
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclearActionPerformed
       clear();
       
    }//GEN-LAST:event_btnclearActionPerformed

    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
      String EnrollmentID = txtenrollmentid.getText().trim();
    String studentID = txtstudentid.getText().trim();
    String courseID = txtcourseid.getText().trim();
    String enrollmentDate = txtenrollmentdate.getText().trim();

    // Validation
    if (EnrollmentID.isEmpty() || studentID.isEmpty() ||courseID.isEmpty() || enrollmentDate.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all the fields");
        return;
    }

    // Use table1, not jTable1
    DefaultTableModel model = (DefaultTableModel) table1.getModel();
    model.addRow(new Object[]{EnrollmentID,studentID, courseID,enrollmentDate});

    add(); // success message + clear fields

    
    }//GEN-LAST:event_btnaddActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
          DefaultTableModel model = (DefaultTableModel) table1.getModel();
    int selectedRow = table1.getSelectedRow();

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
    }
 // TODO add your handling code here:
    }//GEN-LAST:event_btndeleteActionPerformed

    private void txtenrollmentidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtenrollmentidActionPerformed
        JLabel l3 = new JLabel("Enrollment ID");
        l3.setBounds(30, 40, 100, 30);
        add(l3);

        
        txtstudentid.setBounds(140, 40, 150, 30);
        add(txtstudentid);        // TODO add your handling code here:
    }//GEN-LAST:event_txtenrollmentidActionPerformed

    private void txtenrollmentdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtenrollmentdateActionPerformed
        JLabel l4 = new JLabel("Enrollment Date");
        l4.setBounds(30, 40, 100, 30);
        add(l4);

        
        txtstudentid.setBounds(140, 40, 150, 30);
        add(txtstudentid);  // TODO add your handling code here:
    }//GEN-LAST:event_txtenrollmentdateActionPerformed

    private void table1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table1MouseClicked
 
      
      
    }//GEN-LAST:event_table1MouseClicked
 private void add() {
    JOptionPane.showMessageDialog(this, "Enrollment Success");
    txtenrollmentid.setText("");
    txtstudentid.setText("");
    txtcourseid.setText("");
    txtenrollmentdate.setText("");
}
    
    
    private void clear() {
        txtenrollmentid.setText("");
        txtstudentid.setText("");
         txtcourseid.setText("");
        txtenrollmentdate.setText("");
        
    }
    public static void main(String args[]) {
       new StudentEnrollment();
        
        
        
        java.awt.EventQueue.invokeLater(() -> new StudentEnrollment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnclear;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel labelcourseid;
    private javax.swing.JLabel labelstudentid;
    private javax.swing.JTable table1;
    private javax.swing.JTextField txtcourseid;
    private javax.swing.JTextField txtenrollmentdate;
    private javax.swing.JTextField txtenrollmentid;
    private javax.swing.JTextField txtstudentid;
    // End of variables declaration//GEN-END:variables

}