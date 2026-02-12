
package sams;
import sams.StudentManagement;
import sams.Dashboard;

import javax.swing.*;
import model.Student;
import dao.StudentDao;
import javax.swing.table.DefaultTableModel;

public class StudentManagement extends javax.swing.JFrame {
    
    
     
        
     
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StudentManagement.class.getName());
    JTextField txtName;
    JTextField txtEmail;
    JTextField txtBatch;
    JButton btnSave;
    JButton btnClear;
    
     public StudentManagement() {
        
        setTitle("Student Management");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
     
    initComponents();

    
    
    
    
} 
    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnsave = new javax.swing.JButton();
        btnclear = new javax.swing.JButton();
        txtname = new javax.swing.JTextField();
        txtemail = new javax.swing.JTextField();
        txtbatch = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        btndelete = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtstudentid = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        table3 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();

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

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Name :");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 220, 57, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Email :");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 270, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Batch :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 330, 70, -1));

        btnsave.setBackground(new java.awt.Color(51, 51, 51));
        btnsave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsave.setForeground(new java.awt.Color(255, 255, 255));
        btnsave.setText("Save");
        btnsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnsave, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, -1, -1));

        btnclear.setBackground(new java.awt.Color(51, 51, 51));
        btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnclear.setForeground(new java.awt.Color(255, 255, 255));
        btnclear.setText("Clear");
        btnclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnclearActionPerformed(evt);
            }
        });
        getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 410, -1, -1));

        txtname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnameActionPerformed(evt);
            }
        });
        getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 280, -1));

        txtemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtemailActionPerformed(evt);
            }
        });
        getContentPane().add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 270, 280, -1));

        txtbatch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtbatchActionPerformed(evt);
            }
        });
        getContentPane().add(txtbatch, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 330, 280, -1));

        jButton1.setBackground(new java.awt.Color(51, 51, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 410, -1, -1));

        btndelete.setBackground(new java.awt.Color(0, 51, 102));
        btndelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btndelete.setForeground(new java.awt.Color(255, 255, 255));
        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });
        getContentPane().add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 60, 110, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Student Management");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 250, 50));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Student ID :");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, -1, -1));

        txtstudentid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtstudentidActionPerformed(evt);
            }
        });
        getContentPane().add(txtstudentid, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 160, 280, -1));

        table3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Kaml Perera", "kamal.perera@gmail.com", "2023A"},
                {"2", "Nimali Silva", "nimali.silva@gmail.com", "2023A"},
                {"3", "Suresh Fernando", "suresh.fernando@gmail.com", "2023B"},
                {"4", "Tharindu Jayasinghe", "tharindu.j@gmail.com", "2023B"},
                {"5", "Sanduni Rathnayke", "sanduni.r@gmial.com", "2024A"},
                {"6", "Ishara Wickramasinghe", "ishara.w@gmail.com", "2024A"}
            },
            new String [] {
                "StudentID", "Name", "Email", "Batch"
            }
        ));
        jScrollPane3.setViewportView(table3);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 110, -1, 320));

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnameActionPerformed
        JLabel l1 = new JLabel("Name");
        l1.setBounds(30, 30, 100, 30);
        add(l1);
        
        txtname.setBounds(140, 30, 200, 30);
        add(txtname);       
    }//GEN-LAST:event_txtnameActionPerformed

    private void txtemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemailActionPerformed
JLabel l2 = new JLabel("Email");
        l2.setBounds(30, 80, 100, 30);
        add(l2);

        
        txtemail.setBounds(140, 80, 200, 30);
        add(txtemail);        
    }//GEN-LAST:event_txtemailActionPerformed

    private void txtbatchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbatchActionPerformed
        JLabel l3 = new JLabel("Batch");
        l3.setBounds(30, 130, 100, 30);
        add(l3);

        
        txtbatch.setBounds(140, 130, 200, 30);
        add(txtbatch);
    }//GEN-LAST:event_txtbatchActionPerformed

    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
      // Get input values
    String StudentID = txtstudentid.getText().trim();  
    String Name = txtname.getText().trim();
    String Email = txtemail.getText().trim();
    String Batch = txtbatch.getText().trim();

    // Simple validation
    if (StudentID.isEmpty() || Name.isEmpty() || Email.isEmpty() || Batch.isEmpty() ) {
        JOptionPane.showMessageDialog(this, "Please fill all fields");
        return;
    }

    // Add row to table3
    DefaultTableModel model = (DefaultTableModel) table3.getModel();
    model.addRow(new Object[]{StudentID,Name, Email, Batch});

    // Show success message
    JOptionPane.showMessageDialog(this, "Student Details Added");

    // Clear fields
    txtstudentid.setText("");
    txtname.setText("");
    txtemail.setText("");
    txtbatch.setText("");


    
   

            
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclearActionPerformed
         clear();
         

        btnsave.addActionListener(e -> saveStudent());
        btnclear.addActionListener(e -> clear());
        
        setSize(950,600);
        setVisible(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        
    }

    private void saveStudent() {
        Student s = new Student();
        s.setStudentID(txtstudentid.getText());
        s.setName(txtname.getText());
        s.setEmail(txtemail.getText());
        s.setBatch(txtbatch.getText());

        StudentDao dao = new StudentDao();
        if (dao.addStudent(s)) {
            JOptionPane.showMessageDialog(this, "Student Added");
            clear();
        }
    }
private void clear() {
        txtstudentid.setText("");
        txtname.setText("");
        txtemail.setText("");
        txtbatch.setText("");
    }//GEN-LAST:event_btnclearActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
              DefaultTableModel model = (DefaultTableModel) table3.getModel();
    int selectedRow = table3.getSelectedRow();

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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
  Dashboard d = new Dashboard();
    d.setVisible(true);
    this.dispose();     
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtstudentidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtstudentidActionPerformed
        JLabel l4 = new JLabel("Student ID");
        l4.setBounds(30, 30, 100, 30);
        add(l4);
        
        txtstudentid.setBounds(140, 30, 200, 30);
        add(txtstudentid); // TODO add your handling code here:
    }//GEN-LAST:event_txtstudentidActionPerformed


      
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
    java.awt.EventQueue.invokeLater(() -> {
        new StudentManagement().setVisible(true);
    });

    
     
    }  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnclear;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnsave;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable table3;
    private javax.swing.JTextField txtbatch;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtstudentid;
    // End of variables declaration//GEN-END:variables

   
}
