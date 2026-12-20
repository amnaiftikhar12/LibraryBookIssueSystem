import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


public class LibraryGUI extends JFrame {

    private static final Color BG = new Color(245, 240, 230);
    private static final Color ACCENT = new Color(44, 62, 80);

    private JTextField nameField, rollField, issueDateField, returnDateField;
    private JTextArea remarksArea;
    private JComboBox<String> categoryBox, titleBox;
    private JRadioButton newRadio, oldRadio;
    private ButtonGroup typeGroup;

    public LibraryGUI() {
        setTitle("Library Book Issue System");
        setSize(560, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        JLabel header = new JLabel("Library Book Issue System", SwingConstants.CENTER);
        header.setOpaque(true);
        header.setBackground(ACCENT);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Georgia", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(14, 10, 14, 10));
        add(header, BorderLayout.NORTH);


        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BG);
        form.setBorder(BorderFactory.createEmptyBorder(15, 25, 10, 25));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(7, 5, 7, 5);
        g.fill = GridBagConstraints.HORIZONTAL;

        nameField = new JTextField(20);
        rollField = new JTextField(20);
        titleBox = new JComboBox<>(new String[]{
                "-- Select Title --", "Java: The Complete Reference", "Artificial Intelligence: A Modern Approach",
                "Database System Concepts", "Computer Networking: Top-Down"});
        categoryBox = new JComboBox<>(new String[]{
                "-- Select Category --", "Programming", "AI", "Databases", "Networking"});
        newRadio = new JRadioButton("New Edition");
        oldRadio = new JRadioButton("Old Edition");
        newRadio.setBackground(BG);
        oldRadio.setBackground(BG);
        typeGroup = new ButtonGroup();
        typeGroup.add(newRadio);
        typeGroup.add(oldRadio);
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        radioPanel.setBackground(BG);
        radioPanel.add(newRadio);
        radioPanel.add(oldRadio);
        issueDateField = new JTextField(LocalDate.now().toString());
        returnDateField = new JTextField(LocalDate.now().plusDays(7).toString());
        remarksArea = new JTextArea(4, 20);
        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);

        addRow(form, g, 0, "Student Name:", nameField);
        addRow(form, g, 1, "Roll Number:", rollField);
        addRow(form, g, 2, "Book Category:", categoryBox);
        addRow(form, g, 3, "Book Title:", titleBox);
        addRow(form, g, 4, "Book Type:", radioPanel);
        addRow(form, g, 5, "Issue Date (yyyy-mm-dd):", issueDateField);
        addRow(form, g, 6, "Return Date (yyyy-mm-dd):", returnDateField);
        addRow(form, g, 7, "Remarks (optional):", new JScrollPane(remarksArea));
        add(form, BorderLayout.CENTER);


        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        buttons.setBackground(BG);
        JButton issueBtn = makeButton("Issue Book", new Color(39, 174, 96));
        JButton resetBtn = makeButton("Reset", new Color(230, 126, 34));
        JButton exitBtn = makeButton("Exit", new Color(192, 57, 43));
        buttons.add(issueBtn);
        buttons.add(resetBtn);
        buttons.add(exitBtn);
        add(buttons, BorderLayout.SOUTH);

        issueBtn.addActionListener(e -> issueBook());
        resetBtn.addActionListener(e -> resetForm());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void addRow(JPanel p, GridBagConstraints g, int row, String label, JComponent comp) {
        g.gridy = row;
        g.gridx = 0;
        g.weightx = 0;
        JLabel l = new JLabel(label);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        p.add(l, g);
        g.gridx = 1;
        g.weightx = 1;
        p.add(comp, g);
    }

    private JButton makeButton(String text, Color c) {
        JButton b = new JButton(text);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        return b;
    }


    private void issueBook() {
        try {
            validateInput();   // throws our custom exceptions


            long roll = Long.parseLong(rollField.getText().trim());

            LocalDate issue = LocalDate.parse(issueDateField.getText().trim());
            LocalDate ret = LocalDate.parse(returnDateField.getText().trim());
            if (ret.isBefore(issue)) {
                throw new InvalidDateException("Return date cannot be earlier than issue date!");
            }

            String type = newRadio.isSelected() ? "New Edition" : "Old Edition";
            JOptionPane.showMessageDialog(this,
                    "Book issued successfully!\n\n"
                            + "Student: " + nameField.getText().trim() + "\n"
                            + "Roll No: " + roll + "\n"
                            + "Category: " + categoryBox.getSelectedItem() + "\n"
                            + "Title: " + titleBox.getSelectedItem() + "\n"
                            + "Type: " + type + "\n"
                            + "Issue: " + issue + "   Return: " + ret,
                    "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (EmptyFieldException ex) {
            showError("Empty Field", ex.getMessage());
        } catch (InvalidRollNumberException ex) {
            showError("Invalid Roll Number", ex.getMessage());
        } catch (InvalidDateException ex) {
            showError("Invalid Date", ex.getMessage());
        } catch (NullSelectionException ex) {
            showError("Selection Missing", ex.getMessage());
        } catch (NumberFormatException ex) {
            showError("Number Format Error", "Roll number must contain digits only: " + ex.getMessage());
        } catch (DateTimeParseException ex) {
            showError("Invalid Date", "Date must be in yyyy-mm-dd format (e.g. 2026-12-20).");
        } finally {
            System.out.println("Operation Completed");
            JOptionPane.showMessageDialog(this, "Operation Completed", "Info", JOptionPane.PLAIN_MESSAGE);
        }
    }

    private void validateInput() throws EmptyFieldException, InvalidRollNumberException,
            NullSelectionException, InvalidDateException {

        if (nameField.getText().trim().isEmpty()) {
            throw new EmptyFieldException("Student Name");
        }
        String roll = rollField.getText().trim();
        if (roll.isEmpty()) {
            throw new EmptyFieldException("Roll Number");
        }
        if (!roll.matches("\\d+")) {
            throw new InvalidRollNumberException(
                    "Roll number must contain digits only (no alphabets or symbols)!");
        }
        if (roll.length() < 4 || roll.length() > 10) {
            throw new InvalidRollNumberException("Roll number must be between 4 and 10 digits long!");
        }
        if (categoryBox.getSelectedIndex() <= 0) {
            throw new NullSelectionException("Please select a book category!");
        }
        if (titleBox.getSelectedIndex() <= 0) {
            throw new NullSelectionException("Please select a book title!");
        }
        if (!newRadio.isSelected() && !oldRadio.isSelected()) {
            throw new NullSelectionException("Please select a book type (New / Old Edition)!");
        }
        if (issueDateField.getText().trim().isEmpty()) {
            throw new EmptyFieldException("Issue Date");
        }
        if (returnDateField.getText().trim().isEmpty()) {
            throw new EmptyFieldException("Return Date");
        }
    }

    private void showError(String title, String msg) {
        JOptionPane.showMessageDialog(this, msg, title, JOptionPane.ERROR_MESSAGE);
    }

    private void resetForm() {
        nameField.setText("");
        rollField.setText("");
        categoryBox.setSelectedIndex(0);
        titleBox.setSelectedIndex(0);
        typeGroup.clearSelection();
        issueDateField.setText(LocalDate.now().toString());
        returnDateField.setText(LocalDate.now().plusDays(7).toString());
        remarksArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryGUI().setVisible(true));
    }
}