package androidx.test.internal.runner.junit3;

import junit.framework.Protectable;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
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
