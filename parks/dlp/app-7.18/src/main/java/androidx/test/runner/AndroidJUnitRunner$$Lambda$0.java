package androidx.test.runner;

import androidx.test.internal.events.client.TestEventClientArgs;
import androidx.test.internal.events.client.TestEventClientConnectListener;
import androidx.test.internal.events.client.TestEventServiceConnection;
import androidx.test.orchestrator.callback.OrchestratorV1Connection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final /* synthetic */ class AndroidJUnitRunner$$Lambda$0 implements TestEventClientArgs.ConnectionFactory {
    static final TestEventClientArgs.ConnectionFactory $instance = new AndroidJUnitRunner$$Lambda$0();

    private AndroidJUnitRunner$$Lambda$0() {
    }

    @Override // androidx.test.internal.events.client.TestEventClientArgs.ConnectionFactory
    public TestEventServiceConnection create(TestEventClientConnectListener testEventClientConnectListener) {
        return new OrchestratorV1Connection(testEventClientConnectListener);
    }
}
