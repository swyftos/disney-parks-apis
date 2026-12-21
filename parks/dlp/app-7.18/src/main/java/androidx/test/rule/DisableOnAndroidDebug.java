package androidx.test.rule;

import android.os.Debug;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class DisableOnAndroidDebug implements TestRule {
    private final TestRule rule;

    public DisableOnAndroidDebug(TestRule testRule) {
        this.rule = testRule;
    }

    public final Statement apply(Statement statement, Description description) {
        return isDebugging() ? statement : this.rule.apply(statement, description);
    }

    public boolean isDebugging() {
        return Debug.isDebuggerConnected();
    }
}
