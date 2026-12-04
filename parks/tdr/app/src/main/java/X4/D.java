package X4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D implements I {
    private final Executor a;
    private final Object b = new Object();
    private InterfaceC0762f c;

    public D(Executor executor, InterfaceC0762f interfaceC0762f) {
        this.a = executor;
        this.c = interfaceC0762f;
    }

    @Override // X4.I
    public final void c() {
        synchronized (this.b) {
            this.c = null;
        }
    }

    @Override // X4.I
    public final void d(AbstractC0766j abstractC0766j) {
        if (abstractC0766j.r() || abstractC0766j.p()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new C(this, abstractC0766j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
