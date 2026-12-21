package W4;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2002j f12703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f12704b;

    t(u uVar, AbstractC2002j abstractC2002j) {
        this.f12704b = uVar;
        this.f12703a = abstractC2002j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f12703a.p()) {
            this.f12704b.f12707c.w();
            return;
        }
        try {
            this.f12704b.f12707c.v(this.f12704b.f12706b.a(this.f12703a));
        } catch (RuntimeExecutionException e10) {
            if (e10.getCause() instanceof Exception) {
                this.f12704b.f12707c.u((Exception) e10.getCause());
            } else {
                this.f12704b.f12707c.u(e10);
            }
        } catch (Exception e11) {
            this.f12704b.f12707c.u(e11);
        }
    }
}
