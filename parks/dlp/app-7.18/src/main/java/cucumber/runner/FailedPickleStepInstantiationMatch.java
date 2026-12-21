package cucumber.runner;

import gherkin.pickles.PickleStep;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class FailedPickleStepInstantiationMatch extends PickleStepDefinitionMatch {
    private final Throwable throwable;

    FailedPickleStepInstantiationMatch(String str, PickleStep pickleStep, Throwable th) {
        super(Collections.emptyList(), new NoStepDefinition(), str, pickleStep);
        this.throwable = removeFrameworkFramesAndAppendStepLocation(th, getStepLocation());
    }

    @Override // cucumber.runner.PickleStepDefinitionMatch, cucumber.runtime.StepDefinitionMatch
    public void runStep(cucumber.api.Scenario scenario) throws Throwable {
        throw this.throwable;
    }

    @Override // cucumber.runner.PickleStepDefinitionMatch, cucumber.runtime.StepDefinitionMatch
    public void dryRunStep(cucumber.api.Scenario scenario) throws Throwable {
        runStep(scenario);
    }
}
