package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12662b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC1998f f12663c;

    public C(Executor executor, InterfaceC1998f interfaceC1998f) {
        this.f12661a = executor;
        this.f12663c = interfaceC1998f;
    }

    @Override // W4.H
    public final void c() {
        synchronized (this.f12662b) {
            this.f12663c = null;
        }
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        if (abstractC2002j.r() || abstractC2002j.p()) {
            return;
        }
        synchronized (this.f12662b) {
            try {
                if (this.f12663c == null) {
                    return;
                }
                this.f12661a.execute(new B(this, abstractC2002j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
