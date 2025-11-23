import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Main dashboard with sidebar, topbar, cards, tables and animations.
 */
public class DashboardFrame extends JFrame {

    // Dashboard counters
private JLabel lblTotalBooks = new JLabel("0");
private JLabel lblTotalMembers = new JLabel("0");
private JLabel lblIssuedNow = new JLabel("0");
private JLabel lblTotalTransactions = new JLabel("0");

// Animated counters
private AnimatedCounter counterBooks;
private AnimatedCounter counterMembers;
private AnimatedCounter counterIssued;
private AnimatedCounter counterTransactions;

    private Library library;
    private JPanel sidebar;
    private Timer sidebarTimer;
    private boolean sidebarOpen = true;
    private int sidebarTargetWidth = 220;

    private DefaultTableModel bookModel, memberModel, historyModel;
    private JTable bookTable, memberTable, historyTable;
    private JTextField searchField;

    public DashboardFrame(Library lib) {

        counterBooks = new AnimatedCounter(lblTotalBooks);
        counterMembers = new AnimatedCounter(lblTotalMembers);
        counterIssued = new AnimatedCounter(lblIssuedNow);
        counterTransactions = new AnimatedCounter(lblTotalTransactions);


        this.library = lib;
        setTitle("Library - Modern Dashboard");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // top bar
        GradientPanel topbar = new GradientPanel(new Color(75,145,255), new Color(135,206,250));
        topbar.setPreferredSize(new Dimension(0, 70));
        topbar.setLayout(new BorderLayout());
        JLabel brand = new JLabel("  📚 MyLibrary", IconFactory.makeIcon(new Color(30,144,255), "L", 36), JLabel.LEFT);
        brand.setFont(new Font("SansSerif", Font.BOLD, 22));
        brand.setForeground(Color.white);
        topbar.add(brand, BorderLayout.WEST);

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 18));
        topRight.setOpaque(false);
        searchField = new JTextField(24);
        styleSearchField(searchField);
        JButton searchBtn = new JButton("Search");
        searchBtn.setFocusPainted(false);
        topRight.add(searchField);
        topRight.add(searchBtn);

        topbar.add(topRight, BorderLayout.EAST);
        add(topbar, BorderLayout.NORTH);

        // sidebar
        sidebar = new JPanel();
        sidebar.setBackground(new Color(20,20,30,220));
        sidebar.setPreferredSize(new Dimension(sidebarTargetWidth, 0));
        sidebar.setLayout(null);

        // buttons with icons
       AnimatedButton bDashboard   = new AnimatedButton(" Dashboard",IconFactory.makeIcon(new Color(80, 150, 255), "D", 28));

AnimatedButton bAddBook    = new AnimatedButton(" Add Book", IconFactory.makeIcon(new Color(0, 180, 220), "B", 28));

AnimatedButton bEditBook   = new AnimatedButton(" Edit Book",IconFactory.makeIcon(new Color(120, 80, 180), "E", 28));

AnimatedButton bDeleteBook = new AnimatedButton(" Delete Book", IconFactory.makeIcon(new Color(200, 50, 50), "X", 28));

AnimatedButton bAddMember  = new AnimatedButton(" Add Member",IconFactory.makeIcon(new Color(100, 150, 255), "M", 28));

AnimatedButton bIssue      = new AnimatedButton(" Issue Book",IconFactory.makeIcon(new Color(0, 200, 120), "I", 28));

AnimatedButton bReturn     = new AnimatedButton(" Return Book",IconFactory.makeIcon(new Color(0, 170, 140), "R", 28));

AnimatedButton bSaveExit   = new AnimatedButton(" Save & Exit",IconFactory.makeIcon(new Color(170, 90, 200), "S", 28));

AnimatedButton bToggle     = new AnimatedButton(" Toggle Sidebar", IconFactory.makeIcon(new Color(90, 90, 90), "T", 28));


        AnimatedButton[] arr = new AnimatedButton[]{bDashboard, bAddBook, bEditBook, bDeleteBook, bAddMember, bIssue, bReturn, bSaveExit, bToggle};
        int yy = 20;
        for (AnimatedButton b : arr) {
            b.setBounds(10, yy, sidebarTargetWidth - 20, 44);
            b.setForeground(Color.white);
            sidebar.add(b);
            yy += 52;
        }

        add(sidebar, BorderLayout.WEST);

        // center: cards + tabs
        JPanel center = new JPanel(new BorderLayout(10,10));
        center.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        add(center, BorderLayout.CENTER);

        // cards
        JPanel cards = new JPanel(new GridLayout(1,4,12,12));
        cards.setOpaque(false);
        cards.setPreferredSize(new Dimension(0, 120));
            cards.add(makeStatCard("Total Books", lblTotalBooks, new Color(80,150,255)));
cards.add(makeStatCard("Total Members", lblTotalMembers, new Color(0,200,120)));
cards.add(makeStatCard("Issued Now", lblIssuedNow, new Color(255,140,105)));
cards.add(makeStatCard("Transactions", lblTotalTransactions, new Color(180,120,220)));
/*
        
        
        cards.add(makeStatCard("Total Books", () -> String.valueOf(library.allBooks().size()), new Color(255,140,105)));
        cards.add(makeStatCard("Total Members", () -> String.valueOf(library.allMembers().size()), new Color(135,206,250)));
        cards.add(makeStatCard("Issued Now", () -> String.valueOf(library.getHistory().stream().filter(r->r.getReturnedAt()==null).count()), new Color(144,238,144)));
        cards.add(makeStatCard("Total Transactions", () -> String.valueOf(library.getHistory().size()), new Color(221,160,221)));
 */
        center.add(cards, BorderLayout.NORTH);

        // tables in tabs
        JTabbedPane tabs = new JTabbedPane();

        // books table
        bookModel = new DefaultTableModel(new Object[]{"ID","Title","Author","Issued"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        bookTable = new JTable(bookModel);
        styleTable(bookTable);
        tabs.addTab("Books", new JScrollPane(bookTable));

        // members table
        memberModel = new DefaultTableModel(new Object[]{"ID","Name","Contact"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        memberTable = new JTable(memberModel);
        styleTable(memberTable);
        tabs.addTab("Members", new JScrollPane(memberTable));

        // history table
        historyModel = new DefaultTableModel(new Object[]{"Book ID","Book","Member ID","Member","Issued At","Returned At"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        historyTable = new JTable(historyModel);
        styleTable(historyTable);
        tabs.addTab("History", new JScrollPane(historyTable));

        center.add(tabs, BorderLayout.CENTER);

        // footer small area
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setOpaque(false);
        JLabel note = new JLabel("Designed • Modern Dashboard • Offline Mode");
        footer.add(note);
        center.add(footer, BorderLayout.SOUTH);

        // wire actions
        bToggle.addActionListener(e -> toggleSidebar());
        bSaveExit.addActionListener(e -> {
            library.save();
            JOptionPane.showMessageDialog(this, "Saved. Exiting.");
            System.exit(0);
        });

        bAddBook.addActionListener(e -> openBookDialog(null));
        bEditBook.addActionListener(e -> {
            int r = bookTable.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(this, "Select a book to edit"); return; }
            int id = (int) bookModel.getValueAt(r,0);
            openBookDialog(library.findBook(id));
        });
        bDeleteBook.addActionListener(e -> {
            int r = bookTable.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(this, "Select a book to delete"); return; }
            int id = (int) bookModel.getValueAt(r,0);
            int ok = JOptionPane.showConfirmDialog(this, "Delete book ID " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                boolean res = library.deleteBook(id);
                if (!res) JOptionPane.showMessageDialog(this, "Cannot delete (maybe issued).");
                refreshAll();
            }
        });

        bAddMember.addActionListener(e -> openMemberDialog(null));
        bIssue.addActionListener(e -> {
            int r = bookTable.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(this,"Select a book to issue"); return; }
            int id = (int) bookModel.getValueAt(r,0);
            Book b = library.findBook(id);
            if (b.isIssued()) { JOptionPane.showMessageDialog(this,"Book already issued"); return; }
            String mid = JOptionPane.showInputDialog(this, "Enter Member ID:");
            if (mid == null) return;
            try { int m = Integer.parseInt(mid.trim()); JOptionPane.showMessageDialog(this, library.issueBook(id, m)); refreshAll(); }
            catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this,"Invalid member id"); }
        });

        bReturn.addActionListener(e -> {
            int r = bookTable.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(this,"Select a book to return"); return; }
            int id = (int) bookModel.getValueAt(r,0);
            Book b = library.findBook(id);
            if (!b.isIssued()) { JOptionPane.showMessageDialog(this,"Book not issued"); return; }
            JOptionPane.showMessageDialog(this, library.returnBook(id));
            refreshAll();
        });

        searchBtn.addActionListener(e -> doSearch());
        searchField.addActionListener(e -> doSearch());

        // initial data load
        refreshAll();
    }

    // style helpers
    private void styleSearchField(JTextField tf) {
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200),1),
                BorderFactory.createEmptyBorder(6,10,6,10)
        ));
    }

    private void styleTable(JTable t) {
        t.setRowHeight(28);
        JTableHeader h = t.getTableHeader();
        h.setBackground(new Color(60,63,65));
        h.setForeground(Color.WHITE);
        h.setFont(new Font("SansSerif", Font.BOLD, 13));
        t.setSelectionBackground(new Color(135,206,250));
    }

   private JPanel makeStatCard(String title, JLabel valueLabel, Color color) {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setOpaque(false);

    JPanel box = new JPanel(new GridLayout(2, 1));
    box.setOpaque(false);
    box.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    JLabel lblTitle = new JLabel(title);
    lblTitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
    lblTitle.setForeground(Color.WHITE);

    valueLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
    valueLabel.setForeground(color);

    box.add(lblTitle);
    box.add(valueLabel);

    // Card background
    JPanel bg = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(25, 25, 25, 220));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        }
    };
    bg.setLayout(new BorderLayout());
    bg.add(box);
    bg.setOpaque(false);

    panel.add(bg);
    return panel;
}

    

    @FunctionalInterface
    private interface DataSupplier { String get(); }

    // toggle sidebar slide animation
    private void toggleSidebar() {
        final int openW = sidebarTargetWidth;
        final int closedW = 60;
        if (sidebarTimer != null && sidebarTimer.isRunning()) return;
        sidebarOpen = !sidebarOpen;
        final int start = sidebar.getWidth();
        final int target = sidebarOpen ? openW : closedW;
        sidebarTimer = new Timer(8, null);
        sidebarTimer.addActionListener(new ActionListener() {
            int step = 0;
            public void actionPerformed(ActionEvent e) {
                step++;
                int newW = start + (target - start) * step / 15;
                sidebar.setPreferredSize(new Dimension(newW, 0));
                DashboardFrame.this.revalidate();
                if (step >= 15) {
                    sidebarTimer.stop();
                    sidebar.setPreferredSize(new Dimension(target,0));
                    DashboardFrame.this.revalidate();
                }
            }
        });
        sidebarTimer.start();
    }

    // dialogs
    private void openBookDialog(Book existing) {
        JTextField tfTitle = new JTextField();
        JTextField tfAuthor = new JTextField();
        if (existing != null) { tfTitle.setText(existing.getTitle()); tfAuthor.setText(existing.getAuthor()); }
        Object[] fields = {"Title:", tfTitle, "Author:", tfAuthor};
        int opt = JOptionPane.showConfirmDialog(this, fields, (existing==null?"Add Book":"Edit Book"), JOptionPane.OK_CANCEL_OPTION);
        if (opt != JOptionPane.OK_OPTION) return;
        String title = tfTitle.getText().trim();
        String author = tfAuthor.getText().trim();
        if (title.isEmpty() || author.isEmpty()) { JOptionPane.showMessageDialog(this, "Fill all fields"); return; }
        if (existing == null) library.addBook(title, author);
        else library.updateBook(existing.getBookId(), title, author);
        refreshAll();
    }

    private void openMemberDialog(Member existing) {
        JTextField tfName = new JTextField();
        JTextField tfContact = new JTextField();
        if (existing != null) { tfName.setText(existing.getName()); tfContact.setText(existing.getContact()); }
        Object[] fields = {"Name:", tfName, "Contact:", tfContact};
        int opt = JOptionPane.showConfirmDialog(this, fields, (existing==null?"Add Member":"Edit Member"), JOptionPane.OK_CANCEL_OPTION);
        if (opt != JOptionPane.OK_OPTION) return;
        String name = tfName.getText().trim();
        String contact = tfContact.getText().trim();
        if (name.isEmpty()) { JOptionPane.showMessageDialog(this, "Name required"); return; }
        if (existing == null) library.addMember(name, contact);
        else library.updateMember(existing.getMemberId(), name, contact);
        refreshAll();
    }

    private void doSearch() {
        String q = searchField.getText().trim();
        List<Book> res = library.searchBooks(q);
        bookModel.setRowCount(0);
        for (Book b : res) bookModel.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.isIssued() ? "Yes" : "No"});
    }
private void refreshCards() {
    counterBooks.animateTo(library.allBooks().size());
    counterMembers.animateTo(library.allMembers().size());

    long issued = library.getHistory()
            .stream()
            .filter(r -> r.getReturnedAt() == null)
            .count();
    counterIssued.animateTo((int) issued);

    counterTransactions.animateTo(library.getHistory().size());
}

    private void refreshAll() {

    // Books table
    bookModel.setRowCount(0);
    for (Book b : library.allBooks()) {
        bookModel.addRow(new Object[]{
            b.getBookId(), b.getTitle(), b.getAuthor(), b.isIssued() ? "Yes" : "No"
        });
    }

    // Members table
    memberModel.setRowCount(0);
    for (Member m : library.allMembers()) {
        memberModel.addRow(new Object[]{
            m.getMemberId(), m.getName(), m.getContact()
        });
    }

    // History table
    historyModel.setRowCount(0);
    for (IssueRecord r : library.getHistory()) {
        historyModel.addRow(new Object[]{
            r.getBookId(), r.getBookTitle(), r.getMemberId(), r.getMemberName(),
            r.issuedAtStr(), r.returnedAtStr()
        });
    }

    // 🟦 UPDATE THE ANIMATED COUNTERS
    refreshCards();
}

}
