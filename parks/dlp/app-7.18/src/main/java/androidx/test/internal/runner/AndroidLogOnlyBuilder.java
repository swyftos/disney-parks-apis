package androidx.test.internal.runner;

import androidx.test.internal.runner.junit3.JUnit38ClassRunner;
import androidx.test.internal.runner.junit3.NonExecutingTestSuite;
import androidx.test.internal.util.AndroidRunnerBuilderUtil;
import androidx.test.internal.util.AndroidRunnerParams;
import androidx.test.internal.util.Checks;
import java.util.List;
import junit.framework.Test;
import junit.framework.TestSuite;
import org.junit.internal.runners.ErrorReportingRunner;
import org.junit.internal.runners.SuiteMethod;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class AndroidLogOnlyBuilder extends RunnerBuilder {
    private final AndroidRunnerBuilder builder;
    private int runnerCount = 0;
    private final AndroidRunnerParams runnerParams;
    private final boolean scanningPath;

    AndroidLogOnlyBuilder(AndroidRunnerParams androidRunnerParams, boolean z, List list) {
        this.runnerParams = (AndroidRunnerParams) Checks.checkNotNull(androidRunnerParams, "runnerParams cannot be null!");
        this.scanningPath = z;
        this.builder = new AndroidRunnerBuilder(this, androidRunnerParams, z, list);
    }

    public Runner runnerForClass(Class cls) {
        this.runnerCount++;
        if (AndroidRunnerBuilderUtil.isJUnit3Test(cls)) {
            if (!this.scanningPath || AndroidRunnerBuilderUtil.hasJUnit3TestMethod(cls)) {
                return new JUnit38ClassRunner((Test) new NonExecutingTestSuite((Class<?>) cls));
            }
            return null;
        }
        if (AndroidRunnerBuilderUtil.hasSuiteMethod(cls)) {
            if (this.runnerParams.isIgnoreSuiteMethods()) {
                return null;
            }
            TestSuite testSuiteTestFromSuiteMethod = SuiteMethod.testFromSuiteMethod(cls);
            if (!(testSuiteTestFromSuiteMethod instanceof TestSuite)) {
                throw new IllegalArgumentException(cls.getName().concat("#suite() did not return a TestSuite"));
            }
            return new JUnit38ClassRunner((Test) new NonExecutingTestSuite(testSuiteTestFromSuiteMethod));
        }
        int i = this.runnerCount;
        Runner runnerRunnerForClass = this.builder.runnerForClass(cls);
        if (runnerRunnerForClass == null) {
            return null;
        }
        return (!(runnerRunnerForClass instanceof ErrorReportingRunner) && this.runnerCount <= i) ? new NonExecutingRunner(runnerRunnerForClass) : runnerRunnerForClass;
    }
}
