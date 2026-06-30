/**
 * PersonalPlan - Subclass of AIModel representing a personal subscription plan.
 * Targets recreational/individual users with a monthly prompt quota.
 *
 * @author Student
 * @version Milestone 2
 */
public class PersonalPlan extends AIModel {

    // ---------------------------------------------------------------
    // Attribute
    // ---------------------------------------------------------------
    private int promptsRemaining; // Number of prompts remaining in monthly quota

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Constructs a PersonalPlan with the given attributes.
     *
     * @param modelName       Name of the AI model
     * @param price           Price per 1 Lakh tokens (in NPR)
     * @param parameterCount  Number of parameters in billions
     * @param contextWindow   Size of the context window
     * @param promptsRemaining Initial number of prompts in the monthly quota
     */
    public PersonalPlan(String modelName, double price, int parameterCount,
                        String contextWindow, int promptsRemaining) {
        super(modelName, price, parameterCount, contextWindow);
        this.promptsRemaining = promptsRemaining;
    }

    // ---------------------------------------------------------------
    // Accessor Method
    // ---------------------------------------------------------------
    /**
     * Returns the number of prompts remaining in the monthly quota.
     * @return promptsRemaining as int
     */
    public int getPromptsRemaining() {
        return promptsRemaining;
    }

    // ---------------------------------------------------------------
    // Methods
    // ---------------------------------------------------------------
    /**
     * Allows the user to purchase additional prompts.
     * Validates that the number of prompts is greater than zero.
     *
     * @param additionalPrompts Number of prompts to add
     * @return Confirmation message or error message
     */
    public String buyPrompts(int additionalPrompts) {
        if (additionalPrompts <= 0) {
            return "Error: Please enter a positive number of prompts, "
                 + "or consider upgrading to a Pro Plan.";
        }
        promptsRemaining += additionalPrompts;
        return "Success: " + additionalPrompts + " prompt(s) added. "
             + "Total remaining: " + promptsRemaining + " prompt(s).";
    }

    /**
     * Simulates entering a prompt into the AI model.
     * Checks quota and token limits before processing.
     * Decrements promptsRemaining by 1 if valid.
     *
     * @param promptText     The text of the prompt entered by the user
     * @param responseLength Expected response length in tokens
     * @return Result message including token usage or error message
     */
    @Override
    public String enterPrompt(String promptText, int responseLength) {
        if (promptsRemaining <= 0) {
            return "Error: Monthly prompt quota has been reached. "
                 + "Please purchase more prompts or upgrade to Pro Plan.";
        }

        // Parse contextWindow - strip "K" or "k" and multiply by 1000
        int contextTokens = parseContextWindow(getContextWindow());

        if (responseLength > contextTokens) {
            return "Error: Response length (" + responseLength + " tokens) exceeds "
                 + "the context window (" + getContextWindow() + " = "
                 + contextTokens + " tokens).";
        }

        double cost = calculateTokens(responseLength);
        promptsRemaining--;

        return "Prompt accepted!\n"
             + "  Model      : " + getModelName() + "\n"
             + "  Prompt     : " + promptText + "\n"
             + "  Tokens used: " + responseLength + "\n"
             + "  Token cost : NPR " + String.format("%.4f", cost) + "\n"
             + "  Prompts left: " + promptsRemaining;
    }

    /**
     * Displays the details of this PersonalPlan.
     * Calls the parent display logic and appends prompts remaining.
     *
     * @return Formatted string with all plan details
     */
    @Override
    public String display() {
        return "=== Personal Plan ===\n"
             + "  Model Name      : " + getModelName() + "\n"
             + "  Price (per 1L tk): NPR " + getPrice() + "\n"
             + "  Parameters      : " + getParameterCount() + "B\n"
             + "  Context Window  : " + getContextWindow() + "\n"
             + "  Prompts Remaining: " + promptsRemaining;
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
            return Integer.MAX_VALUE; // If unparseable, allow any length
        }
    }
}