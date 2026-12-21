package W4;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2002j f12708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f12709b;

    v(w wVar, AbstractC2002j abstractC2002j) {
        this.f12709b = wVar;
        this.f12708a = abstractC2002j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC2002j abstractC2002j = (AbstractC2002j) this.f12709b.f12711b.a(this.f12708a);
            if (abstractC2002j == null) {
                this.f12709b.b(new NullPointerException("Continuation returned null"));
                return;
            }
            w wVar = this.f12709b;
            Executor executor = C2004l.f12691b;
            abstractC2002j.i(executor, wVar);
            abstractC2002j.f(executor, this.f12709b);
            abstractC2002j.a(executor, this.f12709b);
        } catch (RuntimeExecutionException e10) {
            if (e10.getCause() instanceof Exception) {
                this.f12709b.f12712c.u((Exception) e10.getCause());
            } else {
                this.f12709b.f12712c.u(e10);
            }
        } catch (Exception e11) {
            this.f12709b.f12712c.u(e11);
        }
    }
}
