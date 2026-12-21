package cucumber.api.event;

import cucumber.api.Result;
import cucumber.api.TestCase;
import cucumber.api.TestStep;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class TestStepFinished extends TestCaseEvent {
    public final Result result;
    public final TestStep testStep;

    @Deprecated
    public TestStepFinished(Long l, TestCase testCase, TestStep testStep, Result result) {
        this(l, 0L, testCase, testStep, result);
    }

    public TestStepFinished(Long l, long j, TestCase testCase, TestStep testStep, Result result) {
        super(l, j, testCase);
        this.testStep = testStep;
        this.result = result;
    }
}
