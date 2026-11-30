package hk0;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class o0 extends AtomicReference implements p4 {
    public final AtomicReference a;
    public final ee b;
    public final p5 c;

    public o0(f8 f8Var, p5 p5Var, ee eeVar) {
        this.b = eeVar;
        this.c = p5Var;
        this.a = new AtomicReference(f8Var);
    }

    public final void a(p4 p4Var) {
        d9.b(this, p4Var);
    }

    @Override // hk0.p4
    public final void b() {
        d9.a((AtomicReference) this);
        f8 f8Var = (f8) this.a.getAndSet(null);
        if (f8Var != null) {
            f8Var.c(this);
        }
    }

    public final void onComplete() {
        Object obj = get();
        d9 d9Var = d9.DISPOSED;
        if (obj != d9Var) {
            lazySet(d9Var);
            try {
                this.c.run();
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
        }
        f8 f8Var = (f8) this.a.getAndSet(null);
        if (f8Var != null) {
            f8Var.c(this);
        }
    }

    public final void onError(Throwable th) {
        Object obj = get();
        d9 d9Var = d9.DISPOSED;
        if (obj != d9Var) {
            lazySet(d9Var);
            try {
                this.b.accept(th);
            } catch (Throwable th2) {
                gd.a(th2);
                w.f(new e8(Arrays.asList(th, th2)));
            }
        } else {
            w.f(th);
        }
        f8 f8Var = (f8) this.a.getAndSet(null);
        if (f8Var != null) {
            f8Var.c(this);
        }
    }
}
