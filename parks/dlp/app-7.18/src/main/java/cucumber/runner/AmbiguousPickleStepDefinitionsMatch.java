package cucumber.runner;

import gherkin.pickles.PickleStep;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class AmbiguousPickleStepDefinitionsMatch extends PickleStepDefinitionMatch {
    private AmbiguousStepDefinitionsException exception;

    AmbiguousPickleStepDefinitionsMatch(String str, PickleStep pickleStep, AmbiguousStepDefinitionsException ambiguousStepDefinitionsException) {
        super(Collections.emptyList(), new NoStepDefinition(), str, pickleStep);
        this.exception = ambiguousStepDefinitionsException;
    }

    @Override // cucumber.runner.PickleStepDefinitionMatch, cucumber.runtime.StepDefinitionMatch
    public void runStep(cucumber.api.Scenario scenario) {
        throw this.exception;
    }

    @Override // cucumber.runner.PickleStepDefinitionMatch, cucumber.runtime.StepDefinitionMatch
    public void dryRunStep(cucumber.api.Scenario scenario) {
        runStep(scenario);
    }
}
