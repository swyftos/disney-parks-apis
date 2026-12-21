package W4;

import android.app.Activity;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class N<TResult> extends AbstractC2002j<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f12680a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f12681b = new I();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f12683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f12684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f12685f;

    N() {
    }

    private final void A() {
        if (this.f12683d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void B() {
        if (this.f12682c) {
            throw DuplicateTaskCompletionException.a(this);
        }
    }

    private final void C() {
        synchronized (this.f12680a) {
            try {
                if (this.f12682c) {
                    this.f12681b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void z() {
        C2608m.q(this.f12682c, "Task is not yet complete");
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> a(Executor executor, InterfaceC1996d interfaceC1996d) {
        this.f12681b.a(new y(executor, interfaceC1996d));
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> b(InterfaceC1997e<TResult> interfaceC1997e) {
        this.f12681b.a(new A(C2004l.f12690a, interfaceC1997e));
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> c(Executor executor, InterfaceC1997e<TResult> interfaceC1997e) {
        this.f12681b.a(new A(executor, interfaceC1997e));
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> d(InterfaceC1998f interfaceC1998f) {
        f(C2004l.f12690a, interfaceC1998f);
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> e(Activity activity, InterfaceC1998f interfaceC1998f) {
        C c10 = new C(C2004l.f12690a, interfaceC1998f);
        this.f12681b.a(c10);
        M.l(activity).m(c10);
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> f(Executor executor, InterfaceC1998f interfaceC1998f) {
        this.f12681b.a(new C(executor, interfaceC1998f));
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> g(InterfaceC1999g<? super TResult> interfaceC1999g) {
        i(C2004l.f12690a, interfaceC1999g);
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> h(Activity activity, InterfaceC1999g<? super TResult> interfaceC1999g) {
        E e10 = new E(C2004l.f12690a, interfaceC1999g);
        this.f12681b.a(e10);
        M.l(activity).m(e10);
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final AbstractC2002j<TResult> i(Executor executor, InterfaceC1999g<? super TResult> interfaceC1999g) {
        this.f12681b.a(new E(executor, interfaceC1999g));
        C();
        return this;
    }

    @Override // W4.AbstractC2002j
    public final <TContinuationResult> AbstractC2002j<TContinuationResult> j(InterfaceC1995c<TResult, TContinuationResult> interfaceC1995c) {
        return k(C2004l.f12690a, interfaceC1995c);
    }

    @Override // W4.AbstractC2002j
    public final <TContinuationResult> AbstractC2002j<TContinuationResult> k(Executor executor, InterfaceC1995c<TResult, TContinuationResult> interfaceC1995c) {
        N n10 = new N();
        this.f12681b.a(new u(executor, interfaceC1995c, n10));
        C();
        return n10;
    }

    @Override // W4.AbstractC2002j
    public final <TContinuationResult> AbstractC2002j<TContinuationResult> l(Executor executor, InterfaceC1995c<TResult, AbstractC2002j<TContinuationResult>> interfaceC1995c) {
        N n10 = new N();
        this.f12681b.a(new w(executor, interfaceC1995c, n10));
        C();
        return n10;
    }

    @Override // W4.AbstractC2002j
    public final Exception m() {
        Exception exc;
        synchronized (this.f12680a) {
            exc = this.f12685f;
        }
        return exc;
    }

    @Override // W4.AbstractC2002j
    public final TResult n() {
        TResult tresult;
        synchronized (this.f12680a) {
            try {
                z();
                A();
                Exception exc = this.f12685f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.f12684e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // W4.AbstractC2002j
    public final <X extends Throwable> TResult o(Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f12680a) {
            try {
                z();
                A();
                if (cls.isInstance(this.f12685f)) {
                    throw cls.cast(this.f12685f);
                }
                Exception exc = this.f12685f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.f12684e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // W4.AbstractC2002j
    public final boolean p() {
        return this.f12683d;
    }

    @Override // W4.AbstractC2002j
    public final boolean q() {
        boolean z10;
        synchronized (this.f12680a) {
            z10 = this.f12682c;
        }
        return z10;
    }

    @Override // W4.AbstractC2002j
    public final boolean r() {
        boolean z10;
        synchronized (this.f12680a) {
            try {
                z10 = false;
                if (this.f12682c && !this.f12683d && this.f12685f == null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // W4.AbstractC2002j
    public final <TContinuationResult> AbstractC2002j<TContinuationResult> s(InterfaceC2001i<TResult, TContinuationResult> interfaceC2001i) {
        Executor executor = C2004l.f12690a;
        N n10 = new N();
        this.f12681b.a(new G(executor, interfaceC2001i, n10));
        C();
        return n10;
    }

    @Override // W4.AbstractC2002j
    public final <TContinuationResult> AbstractC2002j<TContinuationResult> t(Executor executor, InterfaceC2001i<TResult, TContinuationResult> interfaceC2001i) {
        N n10 = new N();
        this.f12681b.a(new G(executor, interfaceC2001i, n10));
        C();
        return n10;
    }

    public final void u(Exception exc) {
        C2608m.m(exc, "Exception must not be null");
        synchronized (this.f12680a) {
            B();
            this.f12682c = true;
            this.f12685f = exc;
        }
        this.f12681b.b(this);
    }

    public final void v(Object obj) {
        synchronized (this.f12680a) {
            B();
            this.f12682c = true;
            this.f12684e = obj;
        }
        this.f12681b.b(this);
    }

    public final boolean w() {
        synchronized (this.f12680a) {
            try {
                if (this.f12682c) {
                    return false;
                }
                this.f12682c = true;
                this.f12683d = true;
                this.f12681b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean x(Exception exc) {
        C2608m.m(exc, "Exception must not be null");
        synchronized (this.f12680a) {
            try {
                if (this.f12682c) {
                    return false;
                }
                this.f12682c = true;
                this.f12685f = exc;
                this.f12681b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean y(Object obj) {
        synchronized (this.f12680a) {
            try {
                if (this.f12682c) {
                    return false;
                }
                this.f12682c = true;
                this.f12684e = obj;
                this.f12681b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
