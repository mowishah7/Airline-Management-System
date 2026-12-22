package airline;

public class FlightsFrame extends javax.swing.JFrame {

    public FlightsFrame() {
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
        lblFlightNumber = new javax.swing.JLabel();
        txtFlightNumber = new javax.swing.JTextField();
        lblOrigin = new javax.swing.JLabel();
        txtOrigin = new javax.swing.JTextField();
        lblDestination = new javax.swing.JLabel();
        txtDestination = new javax.swing.JTextField();
        lblDepDate = new javax.swing.JLabel();
        txtDepDate = new javax.swing.JTextField();
        lblDepTime = new javax.swing.JLabel();
        txtDepTime = new javax.swing.JTextField();
        lblTotalSeats = new javax.swing.JLabel();
        txtTotalSeats = new javax.swing.JTextField();
        lblAvailable = new javax.swing.JLabel();
        txtAvailable = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        lblListTitle = new javax.swing.JLabel();
        lblCount = new javax.swing.JLabel();
        scrollTable = new javax.swing.JScrollPane();
        tblFlights = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Airline Management System - Flights");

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
        btnTabFlights.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTabFlights.setForeground(new java.awt.Color(27, 107, 58));
        btnTabFlights.setFocusPainted(false);
        pnlRoot.add(btnTabFlights);
        btnTabFlights.setBounds(20, 60, 130, 32);

        btnTabPassengers.setText("Passengers");
        btnTabPassengers.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTabPassengers.setBackground(new java.awt.Color(228, 228, 228));
        btnTabPassengers.setForeground(new java.awt.Color(34, 34, 34));
        btnTabPassengers.setFocusPainted(false);
        btnTabPassengers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTabPassengersActionPerformed(evt);
            }
        });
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

        lblPageTitle.setText("Flights Management");
        lblPageTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblPageTitle.setForeground(new java.awt.Color(34, 34, 34));
        pnlRoot.add(lblPageTitle);
        lblPageTitle.setBounds(20, 100, 500, 32);

        lblSubtitle.setText("Register new schedules, manage departure dates, and view active flight records.");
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

        lblFlightNumber.setText("Flight Number");
        lblFlightNumber.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFlightNumber.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblFlightNumber);
        lblFlightNumber.setBounds(15, 34, 138, 20);

        txtFlightNumber.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtFlightNumber);
        txtFlightNumber.setBounds(15, 58, 138, 30);

        lblOrigin.setText("Origin");
        lblOrigin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblOrigin.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblOrigin);
        lblOrigin.setBounds(163, 34, 138, 20);

        txtOrigin.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtOrigin);
        txtOrigin.setBounds(163, 58, 138, 30);

        lblDestination.setText("Destination");
        lblDestination.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDestination.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblDestination);
        lblDestination.setBounds(311, 34, 138, 20);

        txtDestination.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtDestination);
        txtDestination.setBounds(311, 58, 138, 30);

        lblDepDate.setText("Departure Date");
        lblDepDate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDepDate.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblDepDate);
        lblDepDate.setBounds(459, 34, 138, 20);

        txtDepDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtDepDate);
        txtDepDate.setBounds(459, 58, 138, 30);

        lblDepTime.setText("Departure Time");
        lblDepTime.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDepTime.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblDepTime);
        lblDepTime.setBounds(607, 34, 138, 20);

        txtDepTime.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtDepTime);
        txtDepTime.setBounds(607, 58, 138, 30);

        lblTotalSeats.setText("Total Seats");
        lblTotalSeats.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTotalSeats.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblTotalSeats);
        lblTotalSeats.setBounds(755, 34, 138, 20);

        txtTotalSeats.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        pnlForm.add(txtTotalSeats);
        txtTotalSeats.setBounds(755, 58, 138, 30);

        lblAvailable.setText("Available Seats");
        lblAvailable.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAvailable.setForeground(new java.awt.Color(34, 34, 34));
        pnlForm.add(lblAvailable);
        lblAvailable.setBounds(903, 34, 138, 20);

        txtAvailable.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtAvailable.setEditable(false);
        txtAvailable.setBackground(new java.awt.Color(236, 236, 236));
        pnlForm.add(txtAvailable);
        txtAvailable.setBounds(903, 58, 138, 30);

        btnAdd.setText("Add Flight");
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
        btnAdd.setBounds(560, 100, 120, 34);

        btnUpdate.setText("Update Flight");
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
        btnUpdate.setBounds(690, 100, 120, 34);

        btnDelete.setText("Delete Flight");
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
        btnDelete.setBounds(820, 100, 120, 34);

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
        btnClear.setBounds(950, 100, 95, 34);

        pnlRoot.add(pnlForm);
        pnlForm.setBounds(20, 170, 1060, 150);

        lblListTitle.setText("Flights List (JTable)");
        lblListTitle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblListTitle.setForeground(new java.awt.Color(34, 34, 34));
        pnlRoot.add(lblListTitle);
        lblListTitle.setBounds(20, 330, 500, 22);

        lblCount.setText("0 Records Found");
        lblCount.setForeground(new java.awt.Color(107, 107, 107));
        lblCount.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pnlRoot.add(lblCount);
        lblCount.setBounds(880, 330, 200, 22);

        tblFlights.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblFlights.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Flight Number", "Origin", "Destination", "Departure Date", "Departure Time", "Total Seats", "Available Seats"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblFlights.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollTable.setViewportView(tblFlights);

        pnlRoot.add(scrollTable);
        scrollTable.setBounds(20, 358, 1060, 295);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTabPassengersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTabPassengersActionPerformed
        new PassengersFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTabPassengersActionPerformed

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
    private javax.swing.JLabel lblAvailable;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblDepDate;
    private javax.swing.JLabel lblDepTime;
    private javax.swing.JLabel lblDestination;
    private javax.swing.JLabel lblFlightNumber;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblListTitle;
    private javax.swing.JLabel lblOrigin;
    private javax.swing.JLabel lblPageTitle;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTotalSeats;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JScrollPane scrollTable;
    private javax.swing.JTable tblFlights;
    private javax.swing.JTextField txtAvailable;
    private javax.swing.JTextField txtDepDate;
    private javax.swing.JTextField txtDepTime;
    private javax.swing.JTextField txtDestination;
    private javax.swing.JTextField txtFlightNumber;
    private javax.swing.JTextField txtOrigin;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtTotalSeats;
    // End of variables declaration//GEN-END:variables
}
