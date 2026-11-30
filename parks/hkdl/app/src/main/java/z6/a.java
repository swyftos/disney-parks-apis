package z6;

import android.os.Handler;
import android.os.Looper;
import g6.k2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a implements d0 {
    private final ArrayList<d0.c> a = new ArrayList<>(1);
    private final HashSet<d0.c> b = new HashSet<>(1);
    private final l0.a c = new l0.a();
    private final l6.t.a d = new l6.t.a();
    private Looper e;
    private x5.d0 f;
    private k2 g;

    protected void A() {
    }

    protected final k2 B() {
        return (k2) com.google.common.base.p.s(this.g);
    }

    protected final boolean C() {
        return !this.b.isEmpty();
    }

    protected abstract void D(c6.d0 d0Var);

    protected final void E(x5.d0 d0Var) {
        this.f = d0Var;
        Iterator<d0.c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(this, d0Var);
        }
    }

    protected abstract void F();

    @Override // z6.d0
    public final void f(d0.c cVar) {
        this.a.remove(cVar);
        if (!this.a.isEmpty()) {
            n(cVar);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        F();
    }

    @Override // z6.d0
    public final void j(d0.c cVar, c6.d0 d0Var, k2 k2Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        com.google.common.base.p.d(looper == null || looper == looperMyLooper);
        this.g = k2Var;
        x5.d0 d0Var2 = this.f;
        this.a.add(cVar);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(cVar);
            D(d0Var);
        } else if (d0Var2 != null) {
            m(cVar);
            cVar.c(this, d0Var2);
        }
    }

    @Override // z6.d0
    public final void k(l0 l0Var) {
        this.c.x(l0Var);
    }

    @Override // z6.d0
    public final void l(Handler handler, l6.t tVar) {
        com.google.common.base.p.s(handler);
        com.google.common.base.p.s(tVar);
        this.d.g(handler, tVar);
    }

    @Override // z6.d0
    public final void m(d0.c cVar) {
        com.google.common.base.p.s(this.e);
        boolean zIsEmpty = this.b.isEmpty();
        this.b.add(cVar);
        if (zIsEmpty) {
            A();
        }
    }

    @Override // z6.d0
    public final void n(d0.c cVar) {
        boolean zIsEmpty = this.b.isEmpty();
        this.b.remove(cVar);
        if (zIsEmpty || !this.b.isEmpty()) {
            return;
        }
        z();
    }

    @Override // z6.d0
    public final void p(l6.t tVar) {
        this.d.n(tVar);
    }

    @Override // z6.d0
    public final void q(Handler handler, l0 l0Var) {
        com.google.common.base.p.s(handler);
        com.google.common.base.p.s(l0Var);
        this.c.h(handler, l0Var);
    }

    protected final l6.t.a u(int i, d0.b bVar) {
        return this.d.o(i, bVar);
    }

    protected final l6.t.a w(d0.b bVar) {
        return this.d.o(0, bVar);
    }

    protected final l0.a x(int i, d0.b bVar) {
        return this.c.A(i, bVar);
    }

    protected final l0.a y(d0.b bVar) {
        return this.c.A(0, bVar);
    }

    protected void z() {
    }
}
