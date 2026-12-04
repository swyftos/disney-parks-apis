package cucumber.runner;

import cucumber.runtime.CucumberException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
final class UndefinedStepDefinitionException extends CucumberException {
    UndefinedStepDefinitionException() {
        super("No step definitions found");
    }
}
