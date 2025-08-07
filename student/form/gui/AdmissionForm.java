package student.form.gui;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import student.form.model.Student;
import student.form.util.Validator;

public class AdmissionForm extends JPanel {

    private JTabbedPane tabbedPane;
    private JPanel personalInfoPanel, academicInfoPanel, confirmationPanel;

    private JTextField nameField, emailField, dobField;
    private JRadioButton maleButton, femaleButton;
    private JCheckBox sportsCheck, musicCheck, danceCheck,artCheck;
    private JComboBox<String> stateComboBox;
    private JList<String> courseList;

    private JTextField tenthMarksField, twelfthMarksField;
    private JButton submitButton, clearButton;
    private ButtonGroup genderGroup;
    private JTextArea confirmationArea;

    public AdmissionForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 255)); // light lavender
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 2)); // Add border to panel
        initGUI();
    }

    private void initGUI() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));

        personalInfoPanel = createPersonalInfoPanel();
        academicInfoPanel = createAcademicInfoPanel();
        confirmationPanel = createConfirmationPanel();

        tabbedPane.addTab("🧑 Personal Info", personalInfoPanel);
        tabbedPane.addTab("📘 Academic Info", academicInfoPanel);
        tabbedPane.addTab("✅ Confirmation", confirmationPanel);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(220, 220, 240));
        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");

        styleButton(submitButton, new Color(0, 153, 76));
        styleButton(clearButton, new Color(204, 0, 0));

        submitButton.addActionListener(_ -> showConfirmation());
        clearButton.addActionListener(_ -> clearFields());

        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);

        add(tabbedPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 6, 6));
        panel.setBorder(new EmptyBorder(20, 10, 20, 10));
        panel.setBackground(new Color(230, 245, 255)); // ivory

        nameField = new JTextField();
        emailField = new JTextField();
        dobField = new JTextField();
       
 

        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");

        maleButton.setBackground(panel.getBackground());
        femaleButton.setBackground(panel.getBackground());

        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);

        sportsCheck = new JCheckBox("Sports");
        musicCheck = new JCheckBox("Music");
        danceCheck = new JCheckBox("Dance");
        artCheck = new JCheckBox("Art");

        sportsCheck.setBackground(panel.getBackground());
        musicCheck.setBackground(panel.getBackground());
        danceCheck.setBackground(panel.getBackground());
        artCheck.setBackground(panel.getBackground());

        stateComboBox = new JComboBox<>(new String[]{"Andhra Pradesh", "Telangana", "Karnataka", "Tamil Nadu"});
        stateComboBox.setFont(new Font("Light SkyBlue", Font.PLAIN, 13));

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("DOB:"));
        panel.add(dobField);

        panel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        genderPanel.setBackground(panel.getBackground());
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        panel.add(genderPanel);

        panel.add(new JLabel("Hobbies:"));
        JPanel hobbiesPanel = new JPanel();
        hobbiesPanel.setBackground(panel.getBackground());
        hobbiesPanel.add(sportsCheck);
        hobbiesPanel.add(musicCheck);
        hobbiesPanel.add(danceCheck);
         hobbiesPanel.add(artCheck);
        panel.add(hobbiesPanel);

        panel.add(new JLabel("State:"));
        panel.add(stateComboBox);

        return panel;
    }

    private JPanel createAcademicInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 6, 6));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(240, 255, 255)); // light cyan

        tenthMarksField = new JTextField();
        twelfthMarksField = new JTextField();
       
        courseList = new JList<>(new String[]{"B.Tech", "B.Sc", "B.Com", "BBA","MCA","MTECH"});
        courseList.setFont(new Font("Monospaced", Font.PLAIN, 13));
        courseList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(courseList);

        panel.add(new JLabel("10th Marks:"));
        panel.add(tenthMarksField);
        panel.add(new JLabel("12th Marks:"));
        panel.add(twelfthMarksField);
        panel.add(new JLabel("Course Applied:"));
        panel.add(listScroll);

        return panel;
    }

    private JPanel createConfirmationPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 250, 250)); // snow

        confirmationArea = new JTextArea(10, 40);
        confirmationArea.setEditable(false);
        confirmationArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        confirmationArea.setBorder(new TitledBorder("Submission Preview"));
        confirmationArea.setBackground(new Color(245, 245, 245));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        panel.add(new JScrollPane(confirmationArea), BorderLayout.CENTER);
        return panel;
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(100, 30));
    }

    private void showConfirmation() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(nameField.getText()).append("\n");
        sb.append("Email: ").append(emailField.getText()).append("\n");
        sb.append("DOB: ").append(dobField.getText()).append("\n");

        String gender = maleButton.isSelected() ? "Male" : (femaleButton.isSelected() ? "Female" : "Not selected");
        sb.append("Gender: ").append(gender).append("\n");

        sb.append("Hobbies: ");
        if (sportsCheck.isSelected()) sb.append("Sports ");
        if (musicCheck.isSelected()) sb.append("Music ");
        if (danceCheck.isSelected()) sb.append("Dance ");
        if (artCheck.isSelected()) sb.append("Art ");
        sb.append("\n");

        sb.append("State: ").append(stateComboBox.getSelectedItem()).append("\n");
        sb.append("10th Marks: ").append(tenthMarksField.getText()).append("\n");
        sb.append("12th Marks: ").append(twelfthMarksField.getText()).append("\n");
        sb.append("Course Applied: ").append(courseList.getSelectedValue()).append("\n");

        confirmationArea.setText(sb.toString());
        tabbedPane.setSelectedIndex(2); // Switch to Confirmation tab
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        dobField.setText("");
        genderGroup.clearSelection();
        sportsCheck.setSelected(false);
        musicCheck.setSelected(false);
        danceCheck.setSelected(false);
        artCheck.setSelected(false);
        stateComboBox.setSelectedIndex(0);
        tenthMarksField.setText("");
        twelfthMarksField.setText("");
        courseList.clearSelection();
        confirmationArea.setText("");
        tabbedPane.setSelectedIndex(0);
    }

    public Container getContentPane() {
        return this;
    }
}
