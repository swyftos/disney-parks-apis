package androidx.test.internal.runner.junit3;

import android.util.Log;
import androidx.test.internal.util.AndroidRunnerParams;
import junit.framework.Test;
import junit.framework.TestSuite;
import org.junit.internal.builders.SuiteMethodBuilder;
import org.junit.internal.runners.SuiteMethod;
import org.junit.runner.Runner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class AndroidSuiteBuilder extends SuiteMethodBuilder {
    private final AndroidRunnerParams androidRunnerParams;

    public AndroidSuiteBuilder(AndroidRunnerParams androidRunnerParams) {
        this.androidRunnerParams = androidRunnerParams;
    }

    public Runner runnerForClass(Class<?> cls) throws Throwable {
        if (this.androidRunnerParams.isIgnoreSuiteMethods()) {
            return null;
        }
        try {
            if (!hasSuiteMethod(cls)) {
                return null;
            }
            TestSuite testSuiteTestFromSuiteMethod = SuiteMethod.testFromSuiteMethod(cls);
            if (!(testSuiteTestFromSuiteMethod instanceof TestSuite)) {
                throw new IllegalArgumentException(cls.getName().concat("#suite() did not return a TestSuite"));
            }
            return new JUnit38ClassRunner((Test) new AndroidTestSuite(testSuiteTestFromSuiteMethod, this.androidRunnerParams));
        } catch (Throwable th) {
            Log.e("AndroidSuiteBuilder", "Error constructing runner", th);
            throw th;
        }
    }
}
