package cucumber.runner;

import cucumber.api.HookType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class HookTestStep extends TestStep implements cucumber.api.HookTestStep {
    private final HookType hookType;

    HookTestStep(HookType hookType, HookDefinitionMatch hookDefinitionMatch) {
        super(hookDefinitionMatch);
        this.hookType = hookType;
    }

    @Override // cucumber.api.HookTestStep
    public HookType getHookType() {
        return this.hookType;
    }
}
