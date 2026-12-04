package X4;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class w implements Runnable {
    final /* synthetic */ AbstractC0766j a;
    final /* synthetic */ x b;

    w(x xVar, AbstractC0766j abstractC0766j) {
        this.b = xVar;
        this.a = abstractC0766j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0766j abstractC0766j = (AbstractC0766j) this.b.b.a(this.a);
            if (abstractC0766j == null) {
                this.b.b(new NullPointerException("Continuation returned null"));
                return;
            }
            x xVar = this.b;
            Executor executor = C0768l.b;
            abstractC0766j.i(executor, xVar);
            abstractC0766j.f(executor, this.b);
            abstractC0766j.a(executor, this.b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.b.c.u((Exception) e.getCause());
            } else {
                this.b.c.u(e);
            }
        } catch (Exception e2) {
            this.b.c.u(e2);
        }
    }
}
