package airline;

public class PassengersFrame extends javax.swing.JFrame {

    public PassengersFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRoot = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblAppTitle = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        btnTabFlights = new javax.swing.JButton();
        btnTabPassengers = new javax.swing.JButton();
        btnTabBookings = new javax.swing.JButton();
        lblPageTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        pnlForm = new javax.swing.JPanel();
        lblFormTitle = new javax.swing.JLabel();
        lblPassengerId = new javax.swing.JLabel();
        txtPassengerId = new javax.swing.JTextField();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblPassport = new javax.swing.JLabel();
        txtPassport = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        lblListTitle = new javax.swing.JLabel();
        lblCount = new javax.swing.JLabel();
        scrollTable = new javax.swing.JScrollPane();
        tblPassengers = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Airline Management System - Passengers");

        pnlRoot.setBackground(new java.awt.Color(245, 245, 245));
        pnlRoot.setPreferredSize(new java.awt.Dimension(1100, 680));
        pnlRoot.setLayout(null);

        pnlHeader.setBackground(new java.awt.Color(255, 255, 255));
        pnlHeader.setLayout(null);

        lblAppTitle.setText("Airline Management System");
        lblAppTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblAppTitle.setForeground(new java.awt.Color(27, 107, 58));
        pnlHeader.add(lblAppTitle);
        lblAppTitle.setBounds(20, 10, 400, 30);

        lblUser.setText("Logged in as:");
        lblUser.setForeground(new java.awt.Color(107, 107, 107));
        lblUser.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pnlHeader.add(lblUser);
        lblUser.setBounds(700, 14, 260, 22);

        btnLogout.setText("Logout");
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(34, 34, 34));
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        pnlHeader.add(btnLogout);
        btnLogout.setBounds(975, 10, 105, 30);

        pnlRoot.add(pnlHeader);
        pnlHeader.setBounds(0, 0, 1100, 50);

        btnTabFlights.setText("Flights");
        btnTabFlights.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTabFlights.setBackground(new java.awt.Color(228, 228, 228));
        btnTabFlights.setForeground(new java.awt.Color(34, 34, 34));
        btnTabFlights.setFocusPainted(false);
        btnTabFlights.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTabFlightsActionPerformed(evt);
            }
        });
        pnlRoot.add(btnTabFlights);
        btnTabFlights.setBounds(20, 60, 130, 32);

        btnTabPassengers.setText("Passengers");
        btnTabPassengers.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTabPassengers.setForeground(new java.awt.Color(27, 107, 58));
        btnTabPassengers.setFocusPainted(false);
        pnlRoot.add(btnTabPassengers);
        btnTabPassengers.setBounds(155, 60, 130, 32);

        btnTabBookings.setText("Bookings");
        btnTabBookings.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTabBookings.setBackground(new java.awt.Color(228, 228, 228));
        btnTabBookings.setForeground(new java.awt.Color(34, 34, 34));
        btnTabBookings.setFocusPainted(false);
        btnTabBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTabBookingsActionPerformed(evt);
            }
        });
        pnlRoot.add(btnTabBookings);
        btnTabBookings.setBounds(290, 60, 130, 32);

        lblPageTitle.setText("Passengers Management");
        lblPageTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblPageTitle.setForeground(new java.awt.Color(34, 34, 34));
        pnlRoot.add(lblPageTitle);
        lblPageTitle.setBounds(20, 100, 500, 32);

        lblSubtitle.setText("Register passenger profiles, update contact details, and review passenger records.");
        lblSubtitle.setForeground(new java.awt.Color(107, 107, 107));
        pnlRoot.add(lblSubtitle);
        lblSubtitle.setBounds(20, 132, 600, 22);

        lblSearch.setText("Quick Search:");
        lblSearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSearch.setForeground(new java.awt.Color(34, 34, 34));
        lblSearch.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pnlRoot.add(lblSearch);
        lblSearch.setBounds(640, 106, 150, 22);

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlRoot.add(txtSearch);
        txtSearch.setBounds(800, 102, 280, 30);

        pnlForm.setBackground(new java.awt.Color(244, 248, 245));
        pnlForm.setLayout(null);

        lblFormTitle.setText("DETAILS ENTRY FORM");
        lblFormTitle.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblFormTitle.setForeground(new java.awt.Color(27, 107, 58));
        pnlForm.add(lblFormTitle);
        lblFormTitle.setBounds(15, 8, 400, 20);

        lblPassengerId.setText("Passenger ID (auto)");
        lblPassengerId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPassengerId.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblPassengerId);
        lblPassengerId.setBounds(15, 34, 250, 20);

        txtPassengerId.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPassengerId.setEditable(false);
        txtPassengerId.setBackground(new java.awt.Color(236, 236, 236));
        pnlForm.add(txtPassengerId);
        txtPassengerId.setBounds(15, 58, 250, 30);

        lblFullName.setText("Full Name");
        lblFullName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFullName.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblFullName);
        lblFullName.setBounds(277, 34, 250, 20);

        txtFullName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtFullName);
        txtFullName.setBounds(277, 58, 250, 30);

        lblPassport.setText("Passport Number");
        lblPassport.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPassport.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblPassport);
        lblPassport.setBounds(539, 34, 250, 20);

        txtPassport.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtPassport);
        txtPassport.setBounds(539, 58, 250, 30);

        lblPhone.setText("Phone Number");
        lblPhone.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPhone.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblPhone);
        lblPhone.setBounds(801, 34, 250, 20);

        txtPhone.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtPhone);
        txtPhone.setBounds(801, 58, 250, 30);

        btnAdd.setText("Add Passenger");
        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAdd.setBackground(new java.awt.Color(27, 107, 58));
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        pnlForm.add(btnAdd);
        btnAdd.setBounds(545, 100, 130, 34);

        btnUpdate.setText("Update Passenger");
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnUpdate.setBackground(new java.awt.Color(44, 125, 160));
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        pnlForm.add(btnUpdate);
        btnUpdate.setBounds(685, 100, 140, 34);

        btnDelete.setText("Delete Passenger");
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDelete.setBackground(new java.awt.Color(192, 57, 43));
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        pnlForm.add(btnDelete);
        btnDelete.setBounds(835, 100, 130, 34);

        btnClear.setText("Clear");
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClear.setBackground(new java.awt.Color(127, 140, 141));
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        pnlForm.add(btnClear);
        btnClear.setBounds(975, 100, 70, 34);

        pnlRoot.add(pnlForm);
        pnlForm.setBounds(20, 170, 1060, 150);

        lblListTitle.setText("Passengers List (JTable)");
        lblListTitle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblListTitle.setForeground(new java.awt.Color(34, 34, 34));
        pnlRoot.add(lblListTitle);
        lblListTitle.setBounds(20, 330, 500, 22);

        lblCount.setText("0 Records Found");
        lblCount.setForeground(new java.awt.Color(107, 107, 107));
        lblCount.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pnlRoot.add(lblCount);
        lblCount.setBounds(880, 330, 200, 22);

        tblPassengers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Passenger ID", "Full Name", "Passport Number", "Phone Number"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPassengers.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblPassengers.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollTable.setViewportView(tblPassengers);

        pnlRoot.add(scrollTable);
        scrollTable.setBounds(20, 358, 1060, 295);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTabFlightsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTabFlightsActionPerformed
        new FlightsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTabFlightsActionPerformed

    private void btnTabBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTabBookingsActionPerformed
        new BookingsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTabBookingsActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed

    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed

    }//GEN-LAST:event_btnClearActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnTabBookings;
    private javax.swing.JButton btnTabFlights;
    private javax.swing.JButton btnTabPassengers;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel lblAppTitle;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblListTitle;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblPassengerId;
    private javax.swing.JLabel lblPassport;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JScrollPane scrollTable;
    private javax.swing.JTable tblPassengers;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtPassengerId;
    private javax.swing.JTextField txtPassport;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
