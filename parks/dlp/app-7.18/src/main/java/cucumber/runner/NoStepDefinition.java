package cucumber.runner;

import cucumber.runtime.StepDefinition;
import gherkin.pickles.PickleStep;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class NoStepDefinition implements StepDefinition {
    @Override // cucumber.runtime.StepDefinition
    public void execute(Object[] objArr) {
    }

    @Override // cucumber.runtime.StepDefinition
    public String getLocation(boolean z) {
        return null;
    }

    @Override // cucumber.runtime.StepDefinition
    public String getPattern() {
        return null;
    }

    @Override // cucumber.runtime.StepDefinition
    public boolean isDefinedAt(StackTraceElement stackTraceElement) {
        return false;
    }

    @Override // cucumber.runtime.StepDefinition
    public boolean isScenarioScoped() {
        return false;
    }

    @Override // cucumber.runtime.StepDefinition
    public List matchedArguments(PickleStep pickleStep) {
        return null;
    }

    NoStepDefinition() {
    }

    @Override // cucumber.runtime.StepDefinition
    public Integer getParameterCount() {
        return 0;
    }
}
