package W4;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2002j f12669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ G f12670b;

    F(G g10, AbstractC2002j abstractC2002j) {
        this.f12670b = g10;
        this.f12669a = abstractC2002j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC2002j abstractC2002jA = this.f12670b.f12672b.a(this.f12669a.n());
            if (abstractC2002jA == null) {
                this.f12670b.b(new NullPointerException("Continuation returned null"));
                return;
            }
            G g10 = this.f12670b;
            Executor executor = C2004l.f12691b;
            abstractC2002jA.i(executor, g10);
            abstractC2002jA.f(executor, this.f12670b);
            abstractC2002jA.a(executor, this.f12670b);
        } catch (RuntimeExecutionException e10) {
            if (e10.getCause() instanceof Exception) {
                this.f12670b.b((Exception) e10.getCause());
            } else {
                this.f12670b.b(e10);
            }
        } catch (CancellationException unused) {
            this.f12670b.a();
        } catch (Exception e11) {
            this.f12670b.b(e11);
        }
    }
}
