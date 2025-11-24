import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class LasuCGPACalculator {

  // Global UI variables
  private static DefaultTableModel tableModel;
  private static JLabel tnuLabel, tcpLabel, cgpaLabel, statusLabel;

  // Logic variables
  private static int totalUnits = 0;
  private static int totalPoints = 0;

  public static void main(String[] args) {
    SwingUtilities.invokeLater(LasuCGPACalculator::createAndShowGUI);
  }

  private static void createAndShowGUI() {
    JFrame frame = new JFrame("LASU Student CGPA Calculator");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(900, 700);
    frame.setLayout(new BorderLayout(10, 10));

    // =================================================================
    // TOP HEADER: Logo (Local File) + School Name
    // =================================================================
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    headerPanel.setBackground(Color.WHITE);

    // 1. The Logo (Loading from Local File)
    JLabel logoLabel = new JLabel();

    // CHANGE THIS to match your exact file name
    String imagePath = "logo.png";

    // Check if file exists to avoid errors
    File imgFile = new File(imagePath);
    if (imgFile.exists()) {
      ImageIcon rawIcon = new ImageIcon(imagePath);
      // Resize image to fit nicely (80x80)
      Image img = rawIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
      logoLabel.setIcon(new ImageIcon(img));
    } else {
      // Error message if file is in the wrong folder
      logoLabel.setText("<html>[Logo Not Found]<br><small>Check file path</small></html>");
      logoLabel.setForeground(Color.RED);
    }

    // 2. The Text Info
    JPanel titlePanel = new JPanel(new GridLayout(3, 1));
    titlePanel.setBackground(Color.WHITE);

    JLabel schoolName = new JLabel("LAGOS STATE UNIVERSITY", JLabel.CENTER);
    schoolName.setFont(new Font("Serif", Font.BOLD, 24));
    schoolName.setForeground(new Color(0, 51, 102));

    JLabel deptName = new JLabel("Department of Computer Science", JLabel.CENTER);
    deptName.setFont(new Font("SansSerif", Font.PLAIN, 16));

    JLabel assignmentInfo = new JLabel("CSC 303 Assignment: CGPA Calculator", JLabel.CENTER);
    assignmentInfo.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 14));
    assignmentInfo.setForeground(Color.DARK_GRAY);

    titlePanel.add(schoolName);
    titlePanel.add(deptName);
    titlePanel.add(assignmentInfo);

    headerPanel.add(logoLabel, BorderLayout.WEST);
    headerPanel.add(titlePanel, BorderLayout.CENTER);

    frame.add(headerPanel, BorderLayout.NORTH);

    // =================================================================
    // CENTER: Inputs AND Table
    // =================================================================
    JPanel mainBodyPanel = new JPanel(new BorderLayout(10, 10));
    mainBodyPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

    // --- INPUT SECTION ---
    JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
    inputPanel.setBorder(BorderFactory.createTitledBorder("Input Course Details"));

    // Course Code
    inputPanel.add(new JLabel("Course Code:"));
    JTextField txtCode = new JTextField(7);
    inputPanel.add(txtCode);

    // Units (Dropdown 1-3)
    inputPanel.add(new JLabel("Units:"));
    Integer[] unitOptions = { 1, 2, 3 };
    JComboBox<Integer> cbUnits = new JComboBox<>(unitOptions);
    inputPanel.add(cbUnits);

    // Score (Dropdown 0-5)
    inputPanel.add(new JLabel("Score (0-5):"));
    Integer[] scoreOptions = { 5, 4, 3, 2, 1, 0 };
    JComboBox<Integer> cbScore = new JComboBox<>(scoreOptions);
    inputPanel.add(cbScore);

    // Buttons
    JButton btnAdd = new JButton("Add Course");
    btnAdd.setBackground(new Color(0, 102, 204));
    btnAdd.setForeground(Color.WHITE);

    JButton btnReset = new JButton("Reset");

    inputPanel.add(btnAdd);
    inputPanel.add(btnReset);

    mainBodyPanel.add(inputPanel, BorderLayout.NORTH);

    // --- TABLE SECTION ---
    String[] columnNames = { "Course Code", "Units", "Grade Score", "Points" };
    tableModel = new DefaultTableModel(columnNames, 0);
    JTable table = new JTable(tableModel);
    table.setRowHeight(25);
    table.setFont(new Font("SansSerif", Font.PLAIN, 14));
    table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
    table.getTableHeader().setBackground(new Color(230, 230, 230));

    JScrollPane scrollPane = new JScrollPane(table);
    mainBodyPanel.add(scrollPane, BorderLayout.CENTER);

    frame.add(mainBodyPanel, BorderLayout.CENTER);

    // =================================================================
    // FOOTER: Results
    // =================================================================
    JPanel footerPanel = new JPanel(new GridLayout(2, 1));
    footerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
    footerPanel.setBackground(new Color(245, 245, 245));

    // Row 1: TNU and TCP
    JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
    statsPanel.setBackground(new Color(245, 245, 245));
    tnuLabel = new JLabel("Total Units (TNU): 0");
    tcpLabel = new JLabel("Total Points (TCP): 0");
    tnuLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
    tcpLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
    statsPanel.add(tnuLabel);
    statsPanel.add(tcpLabel);

    // Row 2: CGPA and Status
    JPanel resultPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
    resultPanel.setBackground(new Color(245, 245, 245));
    cgpaLabel = new JLabel("CGPA: 0.00");
    cgpaLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
    cgpaLabel.setForeground(new Color(0, 102, 51));

    statusLabel = new JLabel("");
    statusLabel.setFont(new Font("Serif", Font.ITALIC, 18));

    resultPanel.add(cgpaLabel);
    resultPanel.add(statusLabel);

    footerPanel.add(statsPanel);
    footerPanel.add(resultPanel);

    frame.add(footerPanel, BorderLayout.SOUTH);

    // =================================================================
    // BUTTON LOGIC
    // =================================================================
    btnAdd.addActionListener(e -> {
      String code = txtCode.getText().trim();
      if (code.isEmpty()) {
        JOptionPane.showMessageDialog(frame, "Please enter a Course Code.");
        return;
      }

      int units = (int) cbUnits.getSelectedItem();
      int score = (int) cbScore.getSelectedItem();
      int points = units * score;

      tableModel.addRow(new Object[] { code.toUpperCase(), units, score, points });

      totalUnits += units;
      totalPoints += points;
      updateSummary();

      txtCode.setText("");
      txtCode.requestFocus();
    });

    btnReset.addActionListener(e -> {
      tableModel.setRowCount(0);
      totalUnits = 0;
      totalPoints = 0;
      updateSummary();
      txtCode.setText("");
      cbUnits.setSelectedIndex(0);
      cbScore.setSelectedIndex(0);
    });

    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
  }

  private static void updateSummary() {
    tnuLabel.setText("Total Units (TNU): " + totalUnits);
    tcpLabel.setText("Total Points (TCP): " + totalPoints);

    double cgpa = 0.0;
    if (totalUnits > 0) {
      cgpa = (double) totalPoints / totalUnits;
    }

    cgpaLabel.setText(String.format("CGPA: %.2f", cgpa));

    if (totalUnits == 0) {
      statusLabel.setText("");
    } else if (cgpa >= 4.50) {
      statusLabel.setText("First Class (Good Standing)");
      statusLabel.setForeground(new Color(0, 102, 0));
    } else if (cgpa >= 3.50) {
      statusLabel.setText("Second Class Upper");
      statusLabel.setForeground(Color.DARK_GRAY);
    } else if (cgpa >= 2.40) {
      statusLabel.setText("Second Class Lower");
      statusLabel.setForeground(Color.DARK_GRAY);
    } else if (cgpa >= 1.50) {
      statusLabel.setText("Third Class");
      statusLabel.setForeground(Color.ORANGE);
    } else {
      statusLabel.setText("Probation / Fail");
      statusLabel.setForeground(Color.RED);
    }
  }
}