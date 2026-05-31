//Strategy Interface
public interface FlagStrategy {
    String formatFlag(String input);
}

//Concrete Strategies
class StandardStrategy implements FlagStrategy{
    @Override
    public String formatFlag(String input) {
        return input;
    }
}

class TerminalFixStrategy implements FlagStrategy{
    @Override
    public String formatFlag(String input) {
        return input.replace("O","0");
    }
}

//Context
class ChallengeValidator{
    protected FlagStrategy flagStrategy;
    public ChallengeValidator(FlagStrategy flagStrategy){
        this.flagStrategy = flagStrategy;
    }
    void setStrategy(FlagStrategy strategy){
        this.flagStrategy = strategy;
    }
    boolean validate(String input, String expectedFlag) {
        return expectedFlag.equals(flagStrategy.formatFlag(input));
    }

}
