package b7;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public abstract class a implements d0 {
    private final ArrayList<d0.c> a = new ArrayList<>(1);
    private final HashSet<d0.c> b = new HashSet<>(1);
    private final l0.a c = new l0.a();
    private final q6.t.a d = new q6.t.a();
    private Looper e;
    private e6.d0 f;
    private k2 g;

    protected final void A(e6.d0 d0Var) {
        this.f = d0Var;
        Iterator<d0.c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this, d0Var);
        }
    }

    protected abstract void B();

    @Override // b7.d0
    public final void a(d0.c cVar) {
        boolean zIsEmpty = this.b.isEmpty();
        this.b.remove(cVar);
        if (zIsEmpty || !this.b.isEmpty()) {
            return;
        }
        v();
    }

    @Override // b7.d0
    public final void b(d0.c cVar) {
        this.a.remove(cVar);
        if (!this.a.isEmpty()) {
            a(cVar);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        B();
    }

    @Override // b7.d0
    public final void e(Handler handler, l0 l0Var) {
        com.google.common.base.s.s(handler);
        com.google.common.base.s.s(l0Var);
        this.c.h(handler, l0Var);
    }

    @Override // b7.d0
    public final void i(d0.c cVar, j6.x xVar, k2 k2Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        com.google.common.base.s.d(looper == null || looper == looperMyLooper);
        this.g = k2Var;
        e6.d0 d0Var = this.f;
        this.a.add(cVar);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(cVar);
            z(xVar);
        } else if (d0Var != null) {
            p(cVar);
            cVar.a(this, d0Var);
        }
    }

    @Override // b7.d0
    public final void k(Handler handler, q6.t tVar) {
        com.google.common.base.s.s(handler);
        com.google.common.base.s.s(tVar);
        this.d.g(handler, tVar);
    }

    @Override // b7.d0
    public final void m(q6.t tVar) {
        this.d.n(tVar);
    }

    @Override // b7.d0
    public final void p(d0.c cVar) {
        com.google.common.base.s.s(this.e);
        boolean zIsEmpty = this.b.isEmpty();
        this.b.add(cVar);
        if (zIsEmpty) {
            w();
        }
    }

    @Override // b7.d0
    public final void q(l0 l0Var) {
        this.c.x(l0Var);
    }

    protected final q6.t.a r(int i, d0.b bVar) {
        return this.d.o(i, bVar);
    }

    protected final q6.t.a s(d0.b bVar) {
        return this.d.o(0, bVar);
    }

    protected final l0.a t(int i, d0.b bVar) {
        return this.c.A(i, bVar);
    }

    protected final l0.a u(d0.b bVar) {
        return this.c.A(0, bVar);
    }

    protected void v() {
    }

    protected void w() {
    }

    protected final k2 x() {
        return (k2) com.google.common.base.s.s(this.g);
    }

    protected final boolean y() {
        return !this.b.isEmpty();
    }

    protected abstract void z(j6.x xVar);
}
