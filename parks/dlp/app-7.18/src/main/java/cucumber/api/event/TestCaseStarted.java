package cucumber.api.event;

import cucumber.api.TestCase;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class TestCaseStarted extends TestCaseEvent {
    public final TestCase testCase;

    @Deprecated
    public TestCaseStarted(Long l, TestCase testCase) {
        this(l, 0L, testCase);
    }

    public TestCaseStarted(Long l, long j, TestCase testCase) {
        super(l, j, testCase);
        this.testCase = testCase;
    }
}
