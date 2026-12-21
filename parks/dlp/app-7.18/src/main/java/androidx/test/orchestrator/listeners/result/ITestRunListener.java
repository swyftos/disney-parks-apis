package androidx.test.orchestrator.listeners.result;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public interface ITestRunListener {
    void testAssumptionFailure(TestIdentifier testIdentifier, String str);

    void testEnded(TestIdentifier testIdentifier, Map<String, String> map);

    void testFailed(TestIdentifier testIdentifier, String str);

    void testIgnored(TestIdentifier testIdentifier);

    void testRunEnded(long j, Map<String, String> map);

    void testRunFailed(String str);

    void testRunStarted(String str, int i);

    void testRunStopped(long j);

    void testStarted(TestIdentifier testIdentifier);
}
