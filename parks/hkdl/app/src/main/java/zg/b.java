package zg;

import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
final class b {
    static int a() {
        return Runtime.getRuntime().availableProcessors();
    }
}
