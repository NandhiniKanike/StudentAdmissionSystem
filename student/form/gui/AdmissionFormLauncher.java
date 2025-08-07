package student.form.gui;
import javax.swing.*;
import java.awt.*;
public class AdmissionFormLauncher 
{
      public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("🎓 Student Admission Management  Form");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            AdmissionForm formPanel = new AdmissionForm();

            // Center the form using GridBagLayout
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(new Color(255,255,255)); // white background
            wrapper.add(formPanel);

            frame.setContentPane(wrapper);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
            frame.setVisible(true);
        });
    }

    
}
