package airline;

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRoot = new javax.swing.JPanel();
        pnlTop = new javax.swing.JPanel();
        lblAppTitle = new javax.swing.JLabel();
        pnlCard = new javax.swing.JPanel();
        lblIcon = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblHint = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        lblFooter = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Airline Management System - Login");

        pnlRoot.setBackground(new java.awt.Color(245, 245, 245));
        pnlRoot.setPreferredSize(new java.awt.Dimension(900, 560));
        pnlRoot.setLayout(null);

        pnlTop.setBackground(new java.awt.Color(255, 255, 255));
        pnlTop.setLayout(null);

        lblAppTitle.setText("Airline Management System");
        lblAppTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblAppTitle.setForeground(new java.awt.Color(27, 107, 58));
        pnlTop.add(lblAppTitle);
        lblAppTitle.setBounds(20, 10, 400, 30);

        pnlRoot.add(pnlTop);
        pnlTop.setBounds(0, 0, 900, 50);

        pnlCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlCard.setLayout(null);

        lblIcon.setText("AMS");
        lblIcon.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblIcon.setForeground(new java.awt.Color(27, 107, 58));
        lblIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlCard.add(lblIcon);
        lblIcon.setBounds(0, 22, 350, 40);

        lblTitle.setText("Employee Login");
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(34, 34, 34));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlCard.add(lblTitle);
        lblTitle.setBounds(0, 72, 350, 28);

        lblHint.setText("Please enter your credentials to access the system.");
        lblHint.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblHint.setForeground(new java.awt.Color(107, 107, 107));
        lblHint.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pnlCard.add(lblHint);
        lblHint.setBounds(0, 102, 350, 20);

        lblUsername.setText("Username");
        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUsername.setForeground(new java.awt.Color(34, 34, 34));
        pnlCard.add(lblUsername);
        lblUsername.setBounds(30, 145, 290, 20);

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlCard.add(txtUsername);
        txtUsername.setBounds(30, 168, 290, 34);

        lblPassword.setText("Password");
        lblPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPassword.setForeground(new java.awt.Color(34, 34, 34));
        pnlCard.add(lblPassword);
        lblPassword.setBounds(30, 215, 290, 20);

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlCard.add(txtPassword);
        txtPassword.setBounds(30, 238, 290, 34);

        btnLogin.setText("LOGIN");
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogin.setBackground(new java.awt.Color(27, 107, 58));
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        pnlCard.add(btnLogin);
        btnLogin.setBounds(30, 295, 290, 40);

        pnlRoot.add(pnlCard);
        pnlCard.setBounds(275, 90, 350, 360);

        lblFooter.setText("Airline Management System");
        lblFooter.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblFooter.setForeground(new java.awt.Color(27, 107, 58));
        pnlRoot.add(lblFooter);
        lblFooter.setBounds(20, 520, 300, 20);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        new FlightsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLoginActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblAppTitle;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblHint;
    private javax.swing.JLabel lblIcon;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlCard;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
