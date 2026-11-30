package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bf extends AtomicReference implements Runnable, p4 {
    public final tl a;
    public final tl b;

    public bf(Runnable runnable) {
        super(runnable);
        this.a = new tl();
        this.b = new tl();
    }

    @Override // hk0.p4
    public final void b() {
        if (getAndSet(null) != null) {
            tl tlVar = this.a;
            tlVar.getClass();
            d9.a((AtomicReference) tlVar);
            tl tlVar2 = this.b;
            tlVar2.getClass();
            d9.a((AtomicReference) tlVar2);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = (Runnable) get();
        if (runnable != null) {
            try {
                try {
                    runnable.run();
                    lazySet(null);
                    this.a.lazySet(d9.DISPOSED);
                    tl tlVar = this.b;
                } finally {
                    lazySet(null);
                    this.a.lazySet(d9.DISPOSED);
                    this.b.lazySet(d9.DISPOSED);
                }
            } catch (Throwable th) {
                w.f(th);
                throw th;
            }
        }
    }
}
