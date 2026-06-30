/**
 * ProPlan - Subclass of AIModel representing a professional team subscription plan.
 * Offers unlimited prompts and team collaboration via available slots.
 *
 * @author Student
 * @version Milestone 2
 */
public class ProPlan extends AIModel {

    // ---------------------------------------------------------------
    // Attribute
    // ---------------------------------------------------------------
    private int availableSlots; // Number of available team member slots

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Constructs a ProPlan with the given attributes.
     *
     * @param modelName      Name of the AI model
     * @param price          Price per 1 Lakh tokens (in NPR)
     * @param parameterCount Number of parameters in billions
     * @param contextWindow  Size of the context window
     * @param availableSlots Initial number of team member slots
     */
    public ProPlan(String modelName, double price, int parameterCount,
                   String contextWindow, int availableSlots) {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
    }

    // ---------------------------------------------------------------
    // Accessor Method
    // ---------------------------------------------------------------
    /**
     * Returns the number of available team member slots.
     * @return availableSlots as int
     */
    public int getAvailableSlots() {
        return availableSlots;
    }

    // ---------------------------------------------------------------
    // Methods
    // ---------------------------------------------------------------
    /**
     * Adds a team member to this Pro Plan, consuming one available slot.
     *
     * @param memberName Name of the team member to add
     * @return Confirmation message or error message if no slots remain
     */
    public String addTeamMember(String memberName) {
        if (availableSlots <= 0) {
            return "Error: No available slots to add team member '"
                 + memberName + "'. Please upgrade your plan.";
        }
        availableSlots--;
        return "Team member '" + memberName + "' added successfully. "
             + "Slots remaining: " + availableSlots + ".";
    }

    /**
     * Removes a team member from this Pro Plan, freeing one slot.
     *
     * @param memberName Name of the team member to remove
     * @return Confirmation message indicating slot was freed
     */
    public String removeTeamMember(String memberName) {
        availableSlots++;
        return "Team member '" + memberName + "' removed. "
             + "Available slots: " + availableSlots + ".";
    }

    /**
     * Simulates entering a prompt. Pro Plan has unlimited prompts,
     * but the response length must not exceed the context window.
     *
     * @param promptText     The text of the prompt
     * @param responseLength Expected response length in tokens
     * @return Result message including token cost, or error if exceeds context window
     */
    @Override
    public String enterPrompt(String promptText, int responseLength) {
        int contextTokens = parseContextWindow(getContextWindow());

        if (responseLength > contextTokens) {
            return "Error: Response length (" + responseLength + " tokens) exceeds "
                 + "the context window (" + getContextWindow() + " = "
                 + contextTokens + " tokens).";
        }

        double cost = calculateTokens(responseLength);

        return "Prompt accepted! (Pro Plan - Unlimited)\n"
             + "  Model      : " + getModelName() + "\n"
             + "  Prompt     : " + promptText + "\n"
             + "  Tokens used: " + responseLength + "\n"
             + "  Token cost : NPR " + String.format("%.4f", cost) + "\n"
             + "  Prompts    : Unlimited";
    }

    /**
     * Displays the details of this ProPlan.
     * Calls the parent display logic and appends available slots.
     *
     * @return Formatted string with all plan details
     */
    @Override
    public String display() {
        return "=== Pro Plan ===\n"
             + "  Model Name       : " + getModelName() + "\n"
             + "  Price (per 1L tk) : NPR " + getPrice() + "\n"
             + "  Parameters       : " + getParameterCount() + "B\n"
             + "  Context Window   : " + getContextWindow() + "\n"
             + "  Available Slots  : " + availableSlots + "\n"
             + "  Prompts          : Unlimited";
    }

    // ---------------------------------------------------------------
    // Helper
    // ---------------------------------------------------------------
    /**
     * Parses a context window string such as "64K", "128K" into an integer
     * number of tokens.
     *
     * @param cw Context window string
     * @return Token count as int
     */
    private int parseContextWindow(String cw) {
        try {
            cw = cw.trim().toUpperCase();
            if (cw.endsWith("K")) {
                return Integer.parseInt(cw.replace("K", "")) * 1000;
            }
            return Integer.parseInt(cw);
        } catch (NumberFormatException e) {
            return Integer.MAX_VALUE;
        }
    }
}