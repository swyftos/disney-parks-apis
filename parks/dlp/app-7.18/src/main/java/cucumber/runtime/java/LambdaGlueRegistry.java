package cucumber.runtime.java;

import cucumber.runtime.HookDefinition;
import cucumber.runtime.StepDefinition;
import io.cucumber.stepexpression.TypeRegistry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface LambdaGlueRegistry {
    public static final ThreadLocal<LambdaGlueRegistry> INSTANCE = new ThreadLocal<>();

    void addAfterHookDefinition(HookDefinition hookDefinition);

    void addAfterStepHookDefinition(HookDefinition hookDefinition);

    void addBeforeHookDefinition(HookDefinition hookDefinition);

    void addBeforeStepHookDefinition(HookDefinition hookDefinition);

    void addStepDefinition(Function<TypeRegistry, StepDefinition> function);
}
