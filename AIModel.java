/**
 * AIModel - Abstract parent class representing an AI subscription model.
 * Stores core attributes common to all AI model plans.
 *
 * @author Student
 * @version Milestone 2
 */
public abstract class AIModel {

    // ---------------------------------------------------------------
    // Attributes
    // ---------------------------------------------------------------
    private String modelName;
    private double price;          // Price in Nepali Rupees per 1 Lakh tokens
    private int    parameterCount; // Parameter count in billions
    private String contextWindow;  // Context window size (e.g. "64K")

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Constructs an AIModel with the given attributes.
     *
     * @param modelName      Name of the AI model
     * @param price          Price per 1 Lakh tokens (in NPR)
     * @param parameterCount Number of parameters in billions
     * @param contextWindow  Size of the context window (e.g. "128K")
     */
    public AIModel(String modelName, double price, int parameterCount, String contextWindow) {
        this.modelName      = modelName;
        this.price          = price;
        this.parameterCount = parameterCount;
        this.contextWindow  = contextWindow;
    }

    // ---------------------------------------------------------------
    // Accessor / Getter Methods
    // ---------------------------------------------------------------
    /**
     * Returns the model name.
     * @return modelName as String
     */
    public String getModelName() {
        return modelName;
    }

    /**
     * Returns the price per 1 Lakh tokens.
     * @return price as double
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the parameter count (in billions).
     * @return parameterCount as int
     */
    public int getParameterCount() {
        return parameterCount;
    }

    /**
     * Returns the context window size.
     * @return contextWindow as String
     */
    public String getContextWindow() {
        return contextWindow;
    }

    // ---------------------------------------------------------------
    // Concrete Method
    // ---------------------------------------------------------------
    /**
     * Calculates the token cost for a given number of tokens.
     * Shared logic used by subclasses.
     *
     * @param tokens Number of tokens to calculate cost for
     * @return Calculated cost in NPR
     */
    public double calculateTokens(int tokens) {
        // Price is per 1 Lakh (100,000) tokens
        return (price / 100000.0) * tokens;
    }

    // ---------------------------------------------------------------
    // Abstract Methods
    // ---------------------------------------------------------------
    /**
     * Abstract display method — each subclass must provide its own
     * formatted string representation.
     *
     * @return Formatted details string
     */
    public abstract String display();

    /**
     * Abstract method for entering a prompt into the AI model.
     *
     * @param promptText     The text of the prompt
     * @param responseLength Expected response length in tokens
     * @return Result message
     */
    public abstract String enterPrompt(String promptText, int responseLength);
}