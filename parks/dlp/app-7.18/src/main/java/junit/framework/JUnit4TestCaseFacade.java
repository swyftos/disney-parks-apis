package junit.framework;

import org.junit.runner.Describable;
import org.junit.runner.Description;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class JUnit4TestCaseFacade implements Test, Describable {
    private final Description fDescription;

    @Override // junit.framework.Test
    public int countTestCases() {
        return 1;
    }

    JUnit4TestCaseFacade(Description description) {
        this.fDescription = description;
    }

    public String toString() {
        return getDescription().toString();
    }

    @Override // junit.framework.Test
    public void run(TestResult testResult) {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    public Description getDescription() {
        return this.fDescription;
    }
}
