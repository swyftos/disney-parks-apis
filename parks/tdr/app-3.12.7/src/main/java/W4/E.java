package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class E implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12667b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC1999g f12668c;

    public E(Executor executor, InterfaceC1999g interfaceC1999g) {
        this.f12666a = executor;
        this.f12668c = interfaceC1999g;
    }

    @Override // W4.H
    public final void c() {
        synchronized (this.f12667b) {
            this.f12668c = null;
        }
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        if (abstractC2002j.r()) {
            synchronized (this.f12667b) {
                try {
                    if (this.f12668c == null) {
                        return;
                    }
                    this.f12666a.execute(new D(this, abstractC2002j));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
