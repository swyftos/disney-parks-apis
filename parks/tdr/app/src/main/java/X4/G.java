package X4;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class G implements Runnable {
    final /* synthetic */ AbstractC0766j a;
    final /* synthetic */ H b;

    G(H h, AbstractC0766j abstractC0766j) {
        this.b = h;
        this.a = abstractC0766j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0766j abstractC0766jA = this.b.b.a(this.a.n());
            if (abstractC0766jA == null) {
                this.b.b(new NullPointerException("Continuation returned null"));
                return;
            }
            H h = this.b;
            Executor executor = C0768l.b;
            abstractC0766jA.i(executor, h);
            abstractC0766jA.f(executor, this.b);
            abstractC0766jA.a(executor, this.b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.b.b((Exception) e.getCause());
            } else {
                this.b.b(e);
            }
        } catch (CancellationException unused) {
            this.b.a();
        } catch (Exception e2) {
            this.b.b(e2);
        }
    }
}
