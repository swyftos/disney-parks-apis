package X4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class z implements I {
    private final Executor a;
    private final Object b = new Object();
    private InterfaceC0760d c;

    public z(Executor executor, InterfaceC0760d interfaceC0760d) {
        this.a = executor;
        this.c = interfaceC0760d;
    }

    @Override // X4.I
    public final void c() {
        synchronized (this.b) {
            this.c = null;
        }
    }

    @Override // X4.I
    public final void d(AbstractC0766j abstractC0766j) {
        if (abstractC0766j.p()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new y(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
