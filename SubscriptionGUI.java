import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;

/**
 * SubscriptionGUI - Main GUI class for the AI Subscription Management System.
 * Stores AIModel plans in an ArrayList and provides full Swing interface.
 * File handling (Export/Load) is excluded as per Milestone 2 requirements.
 *
 * @author Student
 * @version Milestone 2
 */
public class SubscriptionGUI extends JFrame implements ActionListener {

    // ---------------------------------------------------------------
    // ArrayList to store AI model plans (polymorphic)
    // ---------------------------------------------------------------
    ArrayList<AIModel> plans = new ArrayList<>();

    // ------------------------------------------------------------ ---
    // Text Fields
    // ---------------------------------------------------------------
    private JTextField tfModelName;
    private JTextField tfPrice;
    private JTextField tfParameters;
    private JTextField tfContextWindow;
    private JTextField tfPromptsQuota;     // PersonalPlan only
    private JTextField tfTeamSlots;        // ProPlan only
    private JTextField tfPromptText;
    private JTextField tfResponseLength;
    private JTextField tfTeamMemberName;
    private JTextField tfIndex;

    // ---------------------------------------------------------------
    // Buttons
    // ---------------------------------------------------------------
    private JButton btnAddPersonal;
    private JButton btnAddPro;
    private JButton btnGivePrompt;
    private JButton btnAddTeamMember;
    private JButton btnCheckPlanType;
    private JButton btnDisplayAll;
    private JButton btnClear;

    // ---------------------------------------------------------------
    // Output Area
    // ---------------------------------------------------------------
    private JTextArea outputArea;

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Constructs and displays the SubscriptionGUI window.
     */
    public SubscriptionGUI() {
        setTitle("AI Subscription Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 750);
        setLocationRelativeTo(null);
        setResizable(true);

        buildUI();
        setVisible(true);
    }

    // ---------------------------------------------------------------
    // UI Construction
    // ---------------------------------------------------------------
    /**
     * Builds and arranges all UI components.
     */
    private void buildUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
        mainPanel.setBackground(new Color(245, 247, 250));

        // Title label
        JLabel titleLabel = new JLabel("AI Subscription Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setForeground(new Color(50, 50, 100));
        titleLabel.setBorder(new EmptyBorder(0, 0, 10, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Centre: input fields + buttons
        JPanel centrePanel = new JPanel(new GridLayout(1, 2, 10, 0));
        centrePanel.setBackground(new Color(245, 247, 250));
        centrePanel.add(buildInputPanel());
        centrePanel.add(buildButtonPanel());
        mainPanel.add(centrePanel, BorderLayout.CENTER);

        // Bottom: output area
        outputArea = new JTextArea(12, 60);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setBackground(new Color(30, 30, 40));
        outputArea.setForeground(new Color(180, 255, 180));
        outputArea.setBorder(new EmptyBorder(8, 10, 8, 10));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 180)),
            "Output", TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 13), new Color(50, 50, 120)));
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);
    }

    /**
     * Builds the left panel containing all labeled input fields.
     * @return JPanel with input fields
     */
    private JPanel buildInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(150, 150, 200)),
            "Input Fields", TitledBorder.LEFT, TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 13), new Color(50, 50, 120)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(5, 8, 5, 8);
        gbc.anchor  = GridBagConstraints.WEST;
        gbc.fill    = GridBagConstraints.HORIZONTAL;

        tfModelName      = addField(panel, gbc, "Model Name:",            0);
        tfPrice          = addField(panel, gbc, "Price (NPR / 1L tokens):", 1);
        tfParameters     = addField(panel, gbc, "Parameters (Billions):", 2);
        tfContextWindow  = addField(panel, gbc, "Context Window (e.g. 128K):", 3);
        tfPromptsQuota   = addField(panel, gbc, "Initial Prompts Quota (Personal):", 4);
        tfTeamSlots      = addField(panel, gbc, "Team Member Slots (Pro):", 5);
        tfPromptText     = addField(panel, gbc, "Prompt Text:",           6);
        tfResponseLength = addField(panel, gbc, "Response Length (tokens):", 7);
        tfTeamMemberName = addField(panel, gbc, "Team Member Name:",      8);
        tfIndex          = addField(panel, gbc, "Index Number:",          9);

        return panel;
    }

    /**
     * Helper to add a label + text field row to the input panel.
     *
     * @param panel  Target panel
     * @param gbc    GridBagConstraints to reuse
     * @param label  Label text
     * @param row    Row position
     * @return The JTextField created
     */
    private JTextField addField(JPanel panel, GridBagConstraints gbc,
                                String label, int row) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.35;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        JTextField tf = new JTextField(16);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(tf, gbc);
        return tf;
    }

    /**
     * Builds the right panel containing all action buttons.
     * @return JPanel with buttons
     */
    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 8, 8));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 200)),
                "Actions", TitledBorder.LEFT, TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 13), new Color(50, 50, 120)),
            new EmptyBorder(8, 12, 8, 12)));

        btnAddPersonal   = makeButton("Add Personal Plan",  new Color(70, 130, 180));
        btnAddPro        = makeButton("Add Pro Plan",       new Color(60, 160, 100));
        btnGivePrompt    = makeButton("Give Prompt",        new Color(180, 100, 60));
        btnAddTeamMember = makeButton("Add Team Member",    new Color(130, 70, 180));
        btnCheckPlanType = makeButton("Check Plan Type",    new Color(60, 150, 160));
        btnDisplayAll    = makeButton("Display All",        new Color(100, 100, 100));
        btnClear         = makeButton("Clear Fields",       new Color(160, 60, 60));

        panel.add(btnAddPersonal);
        panel.add(btnAddPro);
        panel.add(btnGivePrompt);
        panel.add(btnAddTeamMember);
        panel.add(btnCheckPlanType);
        panel.add(btnDisplayAll);
        panel.add(btnClear);

        return panel;
    }

    /**
     * Creates a styled JButton with given text and background colour.
     *
     * @param text  Button label
     * @param color Background colour
     * @return Styled JButton
     */
    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 10, 10, 10));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);
        return btn;
    }

    // ---------------------------------------------------------------
    // Action Listener - dispatches button clicks
    // ---------------------------------------------------------------
    /**
     * Handles all button action events.
     * @param e ActionEvent from any registered button
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnAddPersonal)   { addPersonalPlan();   }
        else if (src == btnAddPro)   { addProPlan();        }
        else if (src == btnGivePrompt)    { givePrompt();        }
        else if (src == btnAddTeamMember) { addTeamMember();     }
        else if (src == btnCheckPlanType) {
            int idx = getDisplayNumber();
            if (idx != -1) { checkPlanType(idx); }
        }
        else if (src == btnDisplayAll)   { displayAll();        }
        else if (src == btnClear)        { clearFields();       }
    }

    // ---------------------------------------------------------------
    // Button Handler Methods
    // ---------------------------------------------------------------
    /**
     * Reads input fields and creates a new PersonalPlan, adding it to the ArrayList.
     */
    private void addPersonalPlan() {
        try {
            String name    = tfModelName.getText().trim();
            double price   = Double.parseDouble(tfPrice.getText().trim());
            int    params  = Integer.parseInt(tfParameters.getText().trim());
            String context = tfContextWindow.getText().trim();
            int    quota   = Integer.parseInt(tfPromptsQuota.getText().trim());

            if (name.isEmpty() || context.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Model name and context window cannot be empty.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            PersonalPlan pp = new PersonalPlan(name, price, params, context, quota);
            plans.add(pp);
            appendOutput("Personal Plan added at index [" + (plans.size() - 1) + "]:\n"
                       + pp.display() + "\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Invalid number format. Please check Price, Parameters, or Prompts Quota.",
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reads input fields and creates a new ProPlan, adding it to the ArrayList.
     */
    private void addProPlan() {
        try {
            String name    = tfModelName.getText().trim();
            double price   = Double.parseDouble(tfPrice.getText().trim());
            int    params  = Integer.parseInt(tfParameters.getText().trim());
            String context = tfContextWindow.getText().trim();
            int    slots   = Integer.parseInt(tfTeamSlots.getText().trim());

            if (name.isEmpty() || context.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Model name and context window cannot be empty.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ProPlan pro = new ProPlan(name, price, params, context, slots);
            plans.add(pro);
            appendOutput("Pro Plan added at index [" + (plans.size() - 1) + "]:\n"
                       + pro.display() + "\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Invalid number format. Please check Price, Parameters, or Team Slots.",
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reads index, prompt text, and response length; calls enterPrompt() on
     * the selected plan. Uses instanceof to enforce PersonalPlan-only operation.
     * Note: ProPlan also supports enterPrompt via polymorphism if needed.
     */
    private void givePrompt() {
        int idx = getDisplayNumber();
        if (idx == -1) return;

        String promptText = tfPromptText.getText().trim();
        if (promptText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Prompt text cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int responseLength = Integer.parseInt(tfResponseLength.getText().trim());
            AIModel model = plans.get(idx);

            // Polymorphic call — works for both PersonalPlan and ProPlan
            String result = model.enterPrompt(promptText, responseLength);
            appendOutput("[Index " + idx + "] " + result + "\n");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Response length must be a valid integer.",
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reads index and team member name; uses instanceof to check for ProPlan,
     * then calls addTeamMember().
     */
    private void addTeamMember() {
        int idx = getDisplayNumber();
        if (idx == -1) return;

        String memberName = tfTeamMemberName.getText().trim();
        if (memberName.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Team member name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        AIModel model = plans.get(idx);

         if (model instanceof ProPlan pro) {
            String result = pro.addTeamMember(memberName);
            appendOutput("[Index " + idx + "] " + result + "\n");
        } else {
            JOptionPane.showMessageDialog(this,
                "Team collaboration is only available for Pro Plan subscriptions.",
                "Plan Type Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Uses instanceof to determine and display the plan type of the object
     * at the given index.
     *
     * @param idx Valid index into the plans ArrayList
     */
    public void checkPlanType(int idx) {
        AIModel model = plans.get(idx);

        if (model instanceof PersonalPlan) {
            JOptionPane.showMessageDialog(this,
                "Index [" + idx + "] is a  Personal Plan.",
                "Plan Type", JOptionPane.INFORMATION_MESSAGE);
            appendOutput("[Index " + idx + "] Plan type: Personal Plan\n");
        } else if (model instanceof ProPlan) {
            JOptionPane.showMessageDialog(this,
                "Index [" + idx + "] is a  Pro Plan.",
                "Plan Type", JOptionPane.INFORMATION_MESSAGE);
            appendOutput("[Index " + idx + "] Plan type: Pro Plan\n");
        } else {
            JOptionPane.showMessageDialog(this,
                "Index [" + idx + "] is an unknown plan type.",
                "Plan Type", JOptionPane.WARNING_MESSAGE);
            appendOutput("[Index " + idx + "] Plan type: Unknown\n");
        }
    }

    /**
     * Iterates over the ArrayList and calls display() on each plan polymorphically.
     * Prints each plan's details in the output area.
     */
    private void displayAll() {
        if (plans.isEmpty()) {
            appendOutput("No plans in the system yet.\n");
            return;
        }
        appendOutput("========== All Plans ==========\n");
        for (int i = 0; i < plans.size(); i++) {
            appendOutput("[" + i + "] " + plans.get(i).display() + "\n");
        }
        appendOutput("================================\n");
    }

    /**
     * Clears all text fields in the GUI.
     */
    private void clearFields() {
        tfModelName.setText("");
        tfPrice.setText("");
        tfParameters.setText("");
        tfContextWindow.setText("");
        tfPromptsQuota.setText("");
        tfTeamSlots.setText("");
        tfPromptText.setText("");
        tfResponseLength.setText("");
        tfTeamMemberName.setText("");
        tfIndex.setText("");
    }

    // ---------------------------------------------------------------
    // Index Validation Method
    // ---------------------------------------------------------------
    /**
     * Reads and validates the index number from tfIndex.
     * Initialises to -1. Uses try/catch for NumberFormatException.
     * Shows message dialogs on invalid input.
     *
     * @return Valid index into plans ArrayList, or -1 on any error
     */
    private int getDisplayNumber() {
        int displayNumber = -1;

        try {
            int parsed = Integer.parseInt(tfIndex.getText().trim());

            if (parsed < 0 || parsed >= plans.size()) {
                JOptionPane.showMessageDialog(this,
                    "Index out of range. Valid range: 0 to " + (plans.size() - 1) + ".",
                    "Index Error", JOptionPane.ERROR_MESSAGE);
                // displayNumber stays -1
            } else {
                displayNumber = parsed;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Index must be a valid integer. Please enter a number.",
                "Input Error", JOptionPane.ERROR_MESSAGE);
            // displayNumber stays -1
        }

        return displayNumber;
    }

    // ---------------------------------------------------------------
    // Output Helper
    // ---------------------------------------------------------------
    /**
     * Appends text to the output JTextArea and scrolls to the bottom.
     *
     * @param text Text to append
     */
    private void appendOutput(String text) {
        outputArea.append(text + "\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    // ---------------------------------------------------------------
    // Main Method
    // ---------------------------------------------------------------
    /**
     * Entry point — launches the SubscriptionGUI on the Event Dispatch Thread.
     *
     * @param args Command-line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SubscriptionGUI());
    }
}