package cucumber.runtime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface Glue {
    void addAfterHook(HookDefinition hookDefinition);

    void addAfterStepHook(HookDefinition hookDefinition);

    void addBeforeHook(HookDefinition hookDefinition);

    void addBeforeStepHook(HookDefinition hookDefinition);

    void addStepDefinition(StepDefinition stepDefinition) throws DuplicateStepDefinitionException;

    void removeScenarioScopedGlue();
}
