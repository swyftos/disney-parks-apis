package X4;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class u implements Runnable {
    final /* synthetic */ AbstractC0766j a;
    final /* synthetic */ v b;

    u(v vVar, AbstractC0766j abstractC0766j) {
        this.b = vVar;
        this.a = abstractC0766j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.p()) {
            this.b.c.w();
            return;
        }
        try {
            this.b.c.v(this.b.b.a(this.a));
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
