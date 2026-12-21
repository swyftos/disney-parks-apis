package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class y implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12715b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC1996d f12716c;

    public y(Executor executor, InterfaceC1996d interfaceC1996d) {
        this.f12714a = executor;
        this.f12716c = interfaceC1996d;
    }

    @Override // W4.H
    public final void c() {
        synchronized (this.f12715b) {
            this.f12716c = null;
        }
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        if (abstractC2002j.p()) {
            synchronized (this.f12715b) {
                try {
                    if (this.f12716c == null) {
                        return;
                    }
                    this.f12714a.execute(new x(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
