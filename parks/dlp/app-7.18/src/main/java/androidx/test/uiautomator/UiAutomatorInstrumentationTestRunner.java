package androidx.test.uiautomator;

import android.test.AndroidTestRunner;
import android.test.InstrumentationTestRunner;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.TestListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class UiAutomatorInstrumentationTestRunner extends InstrumentationTestRunner {
    public void onStart() {
        String string = getArguments().getString("traceOutputMode");
        if (string != null) {
            Tracer.Mode mode = (Tracer.Mode) Enum.valueOf(Tracer.Mode.class, string);
            if (mode == Tracer.Mode.FILE || mode == Tracer.Mode.ALL) {
                String string2 = getArguments().getString("traceLogFilename");
                if (string2 == null) {
                    throw new RuntimeException("Name of log file not specified. Please specify it using traceLogFilename parameter");
                }
                Tracer.getInstance().setOutputFilename(string2);
            }
            Tracer.getInstance().setOutputMode(mode);
        }
        super.onStart();
    }

    protected void initializeUiAutomatorTest(UiAutomatorTestCase uiAutomatorTestCase) {
        uiAutomatorTestCase.initialize(getArguments());
    }

    protected AndroidTestRunner getAndroidTestRunner() {
        AndroidTestRunner androidTestRunner = super.getAndroidTestRunner();
        androidTestRunner.addTestListener(new TestListener() { // from class: androidx.test.uiautomator.UiAutomatorInstrumentationTestRunner.1
            public void addError(Test test, Throwable th) {
            }

            public void addFailure(Test test, AssertionFailedError assertionFailedError) {
            }

            public void endTest(Test test) {
            }

            public void startTest(Test test) {
                if (test instanceof UiAutomatorTestCase) {
                    UiAutomatorInstrumentationTestRunner.this.initializeUiAutomatorTest((UiAutomatorTestCase) test);
                }
            }
        });
        return androidTestRunner;
    }
}
