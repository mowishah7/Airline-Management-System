package airline;

public class BookingsFrame extends javax.swing.JFrame {

    public BookingsFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblAvailable = new javax.swing.JLabel();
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
        lblBookingId = new javax.swing.JLabel();
        txtBookingId = new javax.swing.JTextField();
        lblPassenger = new javax.swing.JLabel();
        cmbPassenger = new javax.swing.JComboBox<>();
        lblFlight = new javax.swing.JLabel();
        cmbFlight = new javax.swing.JComboBox<>();
        lblBookingDate = new javax.swing.JLabel();
        txtBookingDate = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        txtStatus = new javax.swing.JTextField();
        txtAvailable = new javax.swing.JTextField();
        btnCreate = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        lblListTitle = new javax.swing.JLabel();
        lblCount = new javax.swing.JLabel();
        scrollTable = new javax.swing.JScrollPane();
        tblBookings = new javax.swing.JTable();

        lblAvailable.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAvailable.setForeground(new java.awt.Color(34, 34, 34));
        lblAvailable.setText("Available Seats");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Airline Management System - Bookings");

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

        btnTabFlights.setBackground(new java.awt.Color(228, 228, 228));
        btnTabFlights.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTabFlights.setForeground(new java.awt.Color(34, 34, 34));
        btnTabFlights.setText("Flights");
        btnTabFlights.setFocusPainted(false);
        btnTabFlights.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTabFlightsActionPerformed(evt);
            }
        });
        pnlRoot.add(btnTabFlights);
        btnTabFlights.setBounds(20, 60, 130, 32);

        btnTabPassengers.setBackground(new java.awt.Color(228, 228, 228));
        btnTabPassengers.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTabPassengers.setForeground(new java.awt.Color(34, 34, 34));
        btnTabPassengers.setText("Passengers");
        btnTabPassengers.setFocusPainted(false);
        btnTabPassengers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTabPassengersActionPerformed(evt);
            }
        });
        pnlRoot.add(btnTabPassengers);
        btnTabPassengers.setBounds(155, 60, 130, 32);

        btnTabBookings.setText("Bookings");
        btnTabBookings.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTabBookings.setForeground(new java.awt.Color(27, 107, 58));
        btnTabBookings.setFocusPainted(false);
        pnlRoot.add(btnTabBookings);
        btnTabBookings.setBounds(290, 60, 130, 32);

        lblPageTitle.setText("Bookings Management");
        lblPageTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblPageTitle.setForeground(new java.awt.Color(34, 34, 34));
        pnlRoot.add(lblPageTitle);
        lblPageTitle.setBounds(20, 100, 500, 32);

        lblSubtitle.setText("Create new flight bookings, review reservation records, and cancel existing bookings.");
        lblSubtitle.setForeground(new java.awt.Color(107, 107, 107));
        pnlRoot.add(lblSubtitle);
        lblSubtitle.setBounds(20, 132, 600, 22);

        lblSearch.setText("Search by Booking ID:");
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

        lblBookingId.setText("Booking ID (auto)");
        lblBookingId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBookingId.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblBookingId);
        lblBookingId.setBounds(15, 34, 130, 20);

        txtBookingId.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBookingId.setEditable(false);
        txtBookingId.setBackground(new java.awt.Color(236, 236, 236));
        pnlForm.add(txtBookingId);
        txtBookingId.setBounds(15, 58, 130, 30);

        lblPassenger.setText("Passenger");
        lblPassenger.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPassenger.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblPassenger);
        lblPassenger.setBounds(157, 34, 230, 20);

        cmbPassenger.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(cmbPassenger);
        cmbPassenger.setBounds(157, 58, 230, 30);

        lblFlight.setText("Flight");
        lblFlight.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFlight.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblFlight);
        lblFlight.setBounds(399, 34, 280, 20);

        cmbFlight.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(cmbFlight);
        cmbFlight.setBounds(399, 58, 280, 30);

        lblBookingDate.setText("Booking Date");
        lblBookingDate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBookingDate.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblBookingDate);
        lblBookingDate.setBounds(691, 34, 120, 20);

        txtBookingDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBookingDate.setEditable(false);
        txtBookingDate.setBackground(new java.awt.Color(236, 236, 236));
        pnlForm.add(txtBookingDate);
        txtBookingDate.setBounds(691, 58, 120, 30);

        lblStatus.setText("Booking Status");
        lblStatus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblStatus);
        lblStatus.setBounds(823, 34, 110, 20);

        txtStatus.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStatus.setEditable(false);
        txtStatus.setBackground(new java.awt.Color(236, 236, 236));
        pnlForm.add(txtStatus);
        txtStatus.setBounds(823, 58, 110, 30);

        txtAvailable.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtAvailable.setEditable(false);
        txtAvailable.setBackground(new java.awt.Color(236, 236, 236));
        pnlForm.add(txtAvailable);
        txtAvailable.setBounds(945, 58, 110, 30);

        btnCreate.setText("Create Booking");
        btnCreate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCreate.setBackground(new java.awt.Color(27, 107, 58));
        btnCreate.setForeground(new java.awt.Color(255, 255, 255));
        btnCreate.setFocusPainted(false);
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });
        pnlForm.add(btnCreate);
        btnCreate.setBounds(640, 100, 140, 34);

        btnCancel.setText("Cancel Booking");
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setBackground(new java.awt.Color(192, 57, 43));
        btnCancel.setForeground(new java.awt.Color(255, 255, 255));
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });
        pnlForm.add(btnCancel);
        btnCancel.setBounds(790, 100, 140, 34);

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
        btnClear.setBounds(940, 100, 105, 34);

        pnlRoot.add(pnlForm);
        pnlForm.setBounds(20, 170, 1060, 150);

        lblListTitle.setText("Bookings List (JTable)");
        lblListTitle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblListTitle.setForeground(new java.awt.Color(34, 34, 34));
        pnlRoot.add(lblListTitle);
        lblListTitle.setBounds(20, 330, 500, 22);

        lblCount.setText("0 Records Found");
        lblCount.setForeground(new java.awt.Color(107, 107, 107));
        lblCount.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pnlRoot.add(lblCount);
        lblCount.setBounds(880, 330, 200, 22);

        tblBookings.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblBookings.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking ID", "Passenger ID", "Flight Number", "Booking Date", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblBookings.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollTable.setViewportView(tblBookings);

        pnlRoot.add(scrollTable);
        scrollTable.setBounds(20, 358, 1060, 330);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTabFlightsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTabFlightsActionPerformed
        new FlightsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTabFlightsActionPerformed

    private void btnTabPassengersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTabPassengersActionPerformed
        new PassengersFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTabPassengersActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed

    }//GEN-LAST:event_btnCreateActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed

    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed

    }//GEN-LAST:event_btnClearActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnTabBookings;
    private javax.swing.JButton btnTabFlights;
    private javax.swing.JButton btnTabPassengers;
    private javax.swing.JComboBox<String> cmbFlight;
    private javax.swing.JComboBox<String> cmbPassenger;
    private javax.swing.JLabel lblAppTitle;
    private javax.swing.JLabel lblAvailable;
    private javax.swing.JLabel lblBookingDate;
    private javax.swing.JLabel lblBookingId;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblFlight;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblListTitle;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblPassenger;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JScrollPane scrollTable;
    private javax.swing.JTable tblBookings;
    private javax.swing.JTextField txtAvailable;
    private javax.swing.JTextField txtBookingDate;
    private javax.swing.JTextField txtBookingId;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtStatus;
    // End of variables declaration//GEN-END:variables
}
