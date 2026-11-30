package ch;

import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
final class b {
    static int a() {
        return Runtime.getRuntime().availableProcessors();
    }
}
