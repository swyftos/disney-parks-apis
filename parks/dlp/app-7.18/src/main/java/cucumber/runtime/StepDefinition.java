package cucumber.runtime;

import gherkin.pickles.PickleStep;
import io.cucumber.stepexpression.Argument;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface StepDefinition {
    void execute(Object[] objArr) throws Throwable;

    String getLocation(boolean z);

    Integer getParameterCount();

    String getPattern();

    boolean isDefinedAt(StackTraceElement stackTraceElement);

    @Deprecated
    boolean isScenarioScoped();

    List<Argument> matchedArguments(PickleStep pickleStep);
}
