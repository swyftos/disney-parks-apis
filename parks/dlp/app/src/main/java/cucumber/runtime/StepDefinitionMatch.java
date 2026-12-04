package cucumber.runtime;

import cucumber.api.Scenario;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface StepDefinitionMatch {
    void dryRunStep(Scenario scenario) throws Throwable;

    String getCodeLocation();

    void runStep(Scenario scenario) throws Throwable;
}
