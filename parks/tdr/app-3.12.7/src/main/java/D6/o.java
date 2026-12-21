package D6;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1597b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1596a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f1598c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f1599d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.f1596a) {
            try {
                if (this.f1598c.isEmpty()) {
                    this.f1597b = false;
                } else {
                    I i10 = (I) this.f1598c.remove();
                    e(i10.f1536a, i10.f1537b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: D6.G
                @Override // java.lang.Runnable
                public final void run() {
                    K k10 = new K(this.f1534a, null);
                    try {
                        runnable.run();
                        k10.close();
                    } catch (Throwable th) {
                        try {
                            k10.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    public void a(Executor executor, Runnable runnable) {
        synchronized (this.f1596a) {
            try {
                if (this.f1597b) {
                    this.f1598c.add(new I(executor, runnable, null));
                } else {
                    this.f1597b = true;
                    e(executor, runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
