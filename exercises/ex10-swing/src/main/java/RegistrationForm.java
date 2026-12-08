import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Right now every component is
 * crammed into a single row. Rearrange the components in {@link #buildForm()} —
 * using nested panels and layout managers (see 4.2) — so the window matches the
 * target screenshot in the notes: the two labelled text fields stacked
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form with one row for each name field and a row for the buttons.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.add(createNameRow("First name:"));
    panel.add(createNameRow("Last name:"));

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));
    panel.add(buttons);
    return panel;
  }

  private static JPanel createNameRow(String caption) {
    JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER));
    JLabel label = new JLabel(caption);
    JTextField field = new JTextField(12);
    label.setLabelFor(field);
    row.add(label);
    row.add(field);
    return row;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
