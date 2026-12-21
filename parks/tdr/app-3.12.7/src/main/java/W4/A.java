package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12657b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC1997e f12658c;

    public A(Executor executor, InterfaceC1997e interfaceC1997e) {
        this.f12656a = executor;
        this.f12658c = interfaceC1997e;
    }

    @Override // W4.H
    public final void c() {
        synchronized (this.f12657b) {
            this.f12658c = null;
        }
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        synchronized (this.f12657b) {
            try {
                if (this.f12658c == null) {
                    return;
                }
                this.f12656a.execute(new z(this, abstractC2002j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
