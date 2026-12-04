package X4;

import android.app.Activity;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class O<TResult> extends AbstractC0766j<TResult> {
    private final Object a = new Object();
    private final J b = new J();
    private boolean c;
    private volatile boolean d;
    private Object e;
    private Exception f;

    O() {
    }

    private final void A() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void B() {
        if (this.c) {
            throw DuplicateTaskCompletionException.a(this);
        }
    }

    private final void C() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void z() {
        C0819m.q(this.c, "Task is not yet complete");
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> a(Executor executor, InterfaceC0760d interfaceC0760d) {
        this.b.a(new z(executor, interfaceC0760d));
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> b(InterfaceC0761e<TResult> interfaceC0761e) {
        this.b.a(new B(C0768l.a, interfaceC0761e));
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> c(Executor executor, InterfaceC0761e<TResult> interfaceC0761e) {
        this.b.a(new B(executor, interfaceC0761e));
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> d(InterfaceC0762f interfaceC0762f) {
        f(C0768l.a, interfaceC0762f);
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> e(Activity activity, InterfaceC0762f interfaceC0762f) {
        D d = new D(C0768l.a, interfaceC0762f);
        this.b.a(d);
        N.l(activity).m(d);
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> f(Executor executor, InterfaceC0762f interfaceC0762f) {
        this.b.a(new D(executor, interfaceC0762f));
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> g(InterfaceC0763g<? super TResult> interfaceC0763g) {
        i(C0768l.a, interfaceC0763g);
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> h(Activity activity, InterfaceC0763g<? super TResult> interfaceC0763g) {
        F f = new F(C0768l.a, interfaceC0763g);
        this.b.a(f);
        N.l(activity).m(f);
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final AbstractC0766j<TResult> i(Executor executor, InterfaceC0763g<? super TResult> interfaceC0763g) {
        this.b.a(new F(executor, interfaceC0763g));
        C();
        return this;
    }

    @Override // X4.AbstractC0766j
    public final <TContinuationResult> AbstractC0766j<TContinuationResult> j(InterfaceC0759c<TResult, TContinuationResult> interfaceC0759c) {
        return k(C0768l.a, interfaceC0759c);
    }

    @Override // X4.AbstractC0766j
    public final <TContinuationResult> AbstractC0766j<TContinuationResult> k(Executor executor, InterfaceC0759c<TResult, TContinuationResult> interfaceC0759c) {
        O o = new O();
        this.b.a(new v(executor, interfaceC0759c, o));
        C();
        return o;
    }

    @Override // X4.AbstractC0766j
    public final <TContinuationResult> AbstractC0766j<TContinuationResult> l(Executor executor, InterfaceC0759c<TResult, AbstractC0766j<TContinuationResult>> interfaceC0759c) {
        O o = new O();
        this.b.a(new x(executor, interfaceC0759c, o));
        C();
        return o;
    }

    @Override // X4.AbstractC0766j
    public final Exception m() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // X4.AbstractC0766j
    public final TResult n() {
        TResult tresult;
        synchronized (this.a) {
            try {
                z();
                A();
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // X4.AbstractC0766j
    public final <X extends Throwable> TResult o(Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.a) {
            try {
                z();
                A();
                if (cls.isInstance(this.f)) {
                    throw cls.cast(this.f);
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // X4.AbstractC0766j
    public final boolean p() {
        return this.d;
    }

    @Override // X4.AbstractC0766j
    public final boolean q() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // X4.AbstractC0766j
    public final boolean r() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // X4.AbstractC0766j
    public final <TContinuationResult> AbstractC0766j<TContinuationResult> s(InterfaceC0765i<TResult, TContinuationResult> interfaceC0765i) {
        Executor executor = C0768l.a;
        O o = new O();
        this.b.a(new H(executor, interfaceC0765i, o));
        C();
        return o;
    }

    @Override // X4.AbstractC0766j
    public final <TContinuationResult> AbstractC0766j<TContinuationResult> t(Executor executor, InterfaceC0765i<TResult, TContinuationResult> interfaceC0765i) {
        O o = new O();
        this.b.a(new H(executor, interfaceC0765i, o));
        C();
        return o;
    }

    public final void u(Exception exc) {
        C0819m.m(exc, "Exception must not be null");
        synchronized (this.a) {
            B();
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void v(Object obj) {
        synchronized (this.a) {
            B();
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final boolean w() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean x(Exception exc) {
        C0819m.m(exc, "Exception must not be null");
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.f = exc;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean y(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
