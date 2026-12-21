package cucumber.runtime;

import cucumber.api.Scenario;
import gherkin.pickles.PickleTag;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface HookDefinition {
    void execute(Scenario scenario) throws Throwable;

    String getLocation(boolean z);

    int getOrder();

    @Deprecated
    boolean isScenarioScoped();

    boolean matches(Collection<PickleTag> collection);
}
