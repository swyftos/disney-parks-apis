package androidx.test.internal.runner.junit3;

import junit.framework.Protectable;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class NonExecutingTestResult extends DelegatingTestResult {
    public void runProtected(Test test, Protectable protectable) {
    }

    NonExecutingTestResult(TestResult testResult) {
        super(testResult);
    }

    protected void run(TestCase testCase) {
        startTest(testCase);
        endTest(testCase);
    }
}
