package D6;

import W4.AbstractC1993a;
import W4.AbstractC2002j;
import W4.C1994b;
import W4.C2003k;
import W4.C2005m;
import com.google.android.gms.common.internal.C2608m;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: D6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC0771k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f1554b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f1555c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final o f1553a = new o();

    public <T> AbstractC2002j<T> a(final Executor executor, final Callable<T> callable, final AbstractC1993a abstractC1993a) {
        C2608m.p(this.f1554b.get() > 0);
        if (abstractC1993a.a()) {
            return C2005m.d();
        }
        final C1994b c1994b = new C1994b();
        final C2003k c2003k = new C2003k(c1994b.b());
        this.f1553a.a(new Executor() { // from class: D6.z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e10) {
                    if (abstractC1993a.a()) {
                        c1994b.a();
                    } else {
                        c2003k.b(e10);
                    }
                    throw e10;
                }
            }
        }, new Runnable() { // from class: D6.A
            @Override // java.lang.Runnable
            public final void run() {
                this.f1527a.g(abstractC1993a, c1994b, callable, c2003k);
            }
        });
        return c2003k.a();
    }

    public abstract void b() throws MlKitException;

    public void c() {
        this.f1554b.incrementAndGet();
    }

    protected abstract void d();

    public void e(Executor executor) {
        f(executor);
    }

    public AbstractC2002j<Void> f(Executor executor) {
        C2608m.p(this.f1554b.get() > 0);
        final C2003k c2003k = new C2003k();
        this.f1553a.a(executor, new Runnable() { // from class: D6.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f1611a.h(c2003k);
            }
        });
        return c2003k.a();
    }

    final /* synthetic */ void g(AbstractC1993a abstractC1993a, C1994b c1994b, Callable callable, C2003k c2003k) {
        try {
            if (abstractC1993a.a()) {
                c1994b.a();
                return;
            }
            try {
                if (!this.f1555c.get()) {
                    b();
                    this.f1555c.set(true);
                }
                if (abstractC1993a.a()) {
                    c1994b.a();
                    return;
                }
                Object objCall = callable.call();
                if (abstractC1993a.a()) {
                    c1994b.a();
                } else {
                    c2003k.c(objCall);
                }
            } catch (RuntimeException e10) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e10);
            }
        } catch (Exception e11) {
            if (abstractC1993a.a()) {
                c1994b.a();
            } else {
                c2003k.b(e11);
            }
        }
    }

    final /* synthetic */ void h(C2003k c2003k) {
        int iDecrementAndGet = this.f1554b.decrementAndGet();
        C2608m.p(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.f1555c.set(false);
        }
        K4.B.a();
        c2003k.c(null);
    }
}
