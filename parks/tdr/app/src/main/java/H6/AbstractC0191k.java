package H6;

import X4.AbstractC0757a;
import X4.AbstractC0766j;
import X4.C0758b;
import X4.C0767k;
import X4.C0769m;
import com.google.android.gms.common.internal.C0819m;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: H6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0191k {
    private final AtomicInteger b = new AtomicInteger(0);
    private final AtomicBoolean c = new AtomicBoolean(false);
    protected final o a = new o();

    public <T> AbstractC0766j<T> a(final Executor executor, final Callable<T> callable, final AbstractC0757a abstractC0757a) {
        C0819m.p(this.b.get() > 0);
        if (abstractC0757a.a()) {
            return C0769m.d();
        }
        final C0758b c0758b = new C0758b();
        final C0767k c0767k = new C0767k(c0758b.b());
        this.a.a(new Executor() { // from class: H6.z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (abstractC0757a.a()) {
                        c0758b.a();
                    } else {
                        c0767k.b(e);
                    }
                    throw e;
                }
            }
        }, new Runnable() { // from class: H6.A
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(abstractC0757a, c0758b, callable, c0767k);
            }
        });
        return c0767k.a();
    }

    public abstract void b() throws MlKitException;

    public void c() {
        this.b.incrementAndGet();
    }

    protected abstract void d();

    public void e(Executor executor) {
        f(executor);
    }

    public AbstractC0766j<Void> f(Executor executor) {
        C0819m.p(this.b.get() > 0);
        final C0767k c0767k = new C0767k();
        this.a.a(executor, new Runnable() { // from class: H6.y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h(c0767k);
            }
        });
        return c0767k.a();
    }

    final /* synthetic */ void g(AbstractC0757a abstractC0757a, C0758b c0758b, Callable callable, C0767k c0767k) {
        try {
            if (abstractC0757a.a()) {
                c0758b.a();
                return;
            }
            try {
                if (!this.c.get()) {
                    b();
                    this.c.set(true);
                }
                if (abstractC0757a.a()) {
                    c0758b.a();
                    return;
                }
                Object objCall = callable.call();
                if (abstractC0757a.a()) {
                    c0758b.a();
                } else {
                    c0767k.c(objCall);
                }
            } catch (RuntimeException e) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e);
            }
        } catch (Exception e2) {
            if (abstractC0757a.a()) {
                c0758b.a();
            } else {
                c0767k.b(e2);
            }
        }
    }

    final /* synthetic */ void h(C0767k c0767k) {
        int iDecrementAndGet = this.b.decrementAndGet();
        C0819m.p(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.c.set(false);
        }
        L4.B.a();
        c0767k.c(null);
    }
}
