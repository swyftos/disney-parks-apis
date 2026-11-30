package ie;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashSet;
import java.util.Set;
import ud.c0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class d implements c0 {
    private static final Set<String> a = new HashSet();

    @Override // ud.c0
    public void a(String str) {
        b(str, null);
    }

    @Override // ud.c0
    public void b(String str, Throwable th) {
        Set<String> set = a;
        if (set.contains(str)) {
            return;
        }
        LogInstrumentation.w("LOTTIE", str, th);
        set.add(str);
    }

    public void c(String str, Throwable th) {
        if (ud.f.a) {
            LogInstrumentation.d("LOTTIE", str, th);
        }
    }

    @Override // ud.c0
    public void debug(String str) {
        c(str, null);
    }

    @Override // ud.c0
    public void error(String str, Throwable th) {
        if (ud.f.a) {
            LogInstrumentation.d("LOTTIE", str, th);
        }
    }
}
