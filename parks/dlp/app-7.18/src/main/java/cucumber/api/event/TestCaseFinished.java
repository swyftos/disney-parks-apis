package cucumber.api.event;

import cucumber.api.Result;
import cucumber.api.TestCase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class TestCaseFinished extends TestCaseEvent {
    public final Result result;
    public final TestCase testCase;

    @Deprecated
    public TestCaseFinished(Long l, TestCase testCase, Result result) {
        this(l, 0L, testCase, result);
    }

    public TestCaseFinished(Long l, long j, TestCase testCase, Result result) {
        super(l, j, testCase);
        this.testCase = testCase;
        this.result = result;
    }
}
