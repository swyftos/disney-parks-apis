package cucumber.runner;

import cucumber.runtime.HookDefinition;
import cucumber.runtime.StepDefinitionMatch;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class HookDefinitionMatch implements StepDefinitionMatch {
    private final HookDefinition hookDefinition;

    @Override // cucumber.runtime.StepDefinitionMatch
    public void dryRunStep(cucumber.api.Scenario scenario) {
    }

    HookDefinitionMatch(HookDefinition hookDefinition) {
        this.hookDefinition = hookDefinition;
    }

    @Override // cucumber.runtime.StepDefinitionMatch
    public void runStep(cucumber.api.Scenario scenario) throws Throwable {
        this.hookDefinition.execute(scenario);
    }

    @Override // cucumber.runtime.StepDefinitionMatch
    public String getCodeLocation() {
        return this.hookDefinition.getLocation(false);
    }
}
