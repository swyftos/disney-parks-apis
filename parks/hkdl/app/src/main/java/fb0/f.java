package fb0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
final class f implements Runnable {
    final /* synthetic */ List a;
    final /* synthetic */ eb0.z b;
    final /* synthetic */ g c;

    f(g gVar, List list, eb0.z zVar) {
        this.c = gVar;
        this.a = list;
        this.b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.c.c.b(this.a)) {
                g.d(this.c, this.b);
            } else {
                g.c(this.c, this.a, this.b);
            }
        } catch (Exception e) {
            LogInstrumentation.e("SplitCompat", "Error checking verified files.", e);
            this.b.zzb(-11);
        }
    }
}
