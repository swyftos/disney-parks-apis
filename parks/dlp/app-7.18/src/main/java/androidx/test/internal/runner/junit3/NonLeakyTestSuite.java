package androidx.test.internal.runner.junit3;

import junit.framework.Test;
import junit.framework.TestResult;
import junit.framework.TestSuite;
import org.junit.Ignore;
import org.junit.runner.Describable;
import org.junit.runner.Description;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Ignore
public class NonLeakyTestSuite extends TestSuite {
    public NonLeakyTestSuite(Class<?> cls) {
        super(cls);
    }

    public void addTest(Test test) {
        super.addTest(new NonLeakyTest(test));
    }

    private static class NonLeakyTest implements Test, Describable {
        private Test delegate;
        private final Description desc;

        NonLeakyTest(Test test) {
            this.delegate = test;
            this.desc = JUnit38ClassRunner.makeDescription(test);
        }

        public int countTestCases() {
            Test test = this.delegate;
            if (test != null) {
                return test.countTestCases();
            }
            return 0;
        }

        public void run(TestResult testResult) {
            this.delegate.run(testResult);
            this.delegate = null;
        }

        public Description getDescription() {
            return this.desc;
        }

        public String toString() {
            Test test = this.delegate;
            if (test != null) {
                return test.toString();
            }
            return this.desc.toString();
        }
    }
}
