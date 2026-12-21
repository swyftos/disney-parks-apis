package cucumber.runner;

import gherkin.pickles.PickleStep;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class UndefinedPickleStepDefinitionMatch extends PickleStepDefinitionMatch {
    UndefinedPickleStepDefinitionMatch(PickleStep pickleStep) {
        super(Collections.emptyList(), new NoStepDefinition(), null, pickleStep);
    }

    @Override // cucumber.runner.PickleStepDefinitionMatch, cucumber.runtime.StepDefinitionMatch
    public void runStep(cucumber.api.Scenario scenario) {
        throw new UndefinedStepDefinitionException();
    }

    @Override // cucumber.runner.PickleStepDefinitionMatch, cucumber.runtime.StepDefinitionMatch
    public void dryRunStep(cucumber.api.Scenario scenario) {
        runStep(scenario);
    }
}
