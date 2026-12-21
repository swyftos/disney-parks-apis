package cucumber.runtime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class DuplicateStepDefinitionException extends CucumberException {
    public DuplicateStepDefinitionException(StepDefinition stepDefinition, StepDefinition stepDefinition2) {
        super(createMessage(stepDefinition, stepDefinition2));
    }

    private static String createMessage(StepDefinition stepDefinition, StepDefinition stepDefinition2) {
        return String.format("Duplicate step definitions in %s and %s", stepDefinition.getLocation(true), stepDefinition2.getLocation(true));
    }
}
