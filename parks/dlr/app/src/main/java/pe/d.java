package pe;

import be.c0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
public class d implements c0 {
    private static final Set<String> a = new HashSet();

    @Override // be.c0
    public void a(String str) {
        b(str, null);
    }

    @Override // be.c0
    public void b(String str, Throwable th) {
        Set<String> set = a;
        if (set.contains(str)) {
            return;
        }
        LogInstrumentation.w("LOTTIE", str, th);
        set.add(str);
    }

    public void c(String str, Throwable th) {
        if (be.f.a) {
            LogInstrumentation.d("LOTTIE", str, th);
        }
    }

    @Override // be.c0
    public void debug(String str) {
        c(str, null);
    }

    @Override // be.c0
    public void error(String str, Throwable th) {
        if (be.f.a) {
            LogInstrumentation.d("LOTTIE", str, th);
        }
    }
}
