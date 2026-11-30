package z6;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class h<T> extends z6.a {
    private final HashMap<T, b<T>> h = new HashMap<>();
    private Handler i;
    private c6.d0 j;

    private final class a implements l0, l6.t {
        private final T a;
        private l0.a b;
        private l6.t.a c;

        public a(T t) {
            this.b = h.this.y(null);
            this.c = h.this.w(null);
            this.a = t;
        }

        private b0 A(b0 b0Var, d0.b bVar) {
            long jI = h.this.I(this.a, b0Var.f, bVar);
            long jI2 = h.this.I(this.a, b0Var.g, bVar);
            return (jI == b0Var.f && jI2 == b0Var.g) ? b0Var : new b0(b0Var.a, b0Var.b, b0Var.c, b0Var.d, b0Var.e, jI, jI2);
        }

        private boolean m(int i, d0.b bVar) {
            d0.b bVarH;
            if (bVar != null) {
                bVarH = h.this.H(this.a, bVar);
                if (bVarH == null) {
                    return false;
                }
            } else {
                bVarH = null;
            }
            int iJ = h.this.J(this.a, i);
            l0.a aVar = this.b;
            if (aVar.a != iJ || !Objects.equals(aVar.b, bVarH)) {
                this.b = h.this.x(iJ, bVarH);
            }
            l6.t.a aVar2 = this.c;
            if (aVar2.a == iJ && Objects.equals(aVar2.b, bVarH)) {
                return true;
            }
            this.c = h.this.u(iJ, bVarH);
            return true;
        }

        @Override // l6.t
        public void a(int i, d0.b bVar, l6.h0 h0Var) {
            if (m(i, bVar)) {
                this.c.h(h0Var);
            }
        }

        @Override // l6.t
        public void n(int i, d0.b bVar) {
            if (m(i, bVar)) {
                this.c.i();
            }
        }

        @Override // l6.t
        public void o(int i, d0.b bVar, Exception exc) {
            if (m(i, bVar)) {
                this.c.l(exc);
            }
        }

        @Override // z6.l0
        public void onDownstreamFormatChanged(int i, d0.b bVar, b0 b0Var) {
            if (m(i, bVar)) {
                this.b.k(A(b0Var, bVar));
            }
        }

        @Override // z6.l0
        public void onLoadCanceled(int i, d0.b bVar, y yVar, b0 b0Var) {
            if (m(i, bVar)) {
                this.b.n(yVar, A(b0Var, bVar));
            }
        }

        @Override // z6.l0
        public void onLoadCompleted(int i, d0.b bVar, y yVar, b0 b0Var) {
            if (m(i, bVar)) {
                this.b.q(yVar, A(b0Var, bVar));
            }
        }

        @Override // z6.l0
        public void onLoadError(int i, d0.b bVar, y yVar, b0 b0Var, IOException iOException, boolean z) {
            if (m(i, bVar)) {
                this.b.t(yVar, A(b0Var, bVar), iOException, z);
            }
        }

        @Override // z6.l0
        public void onLoadStarted(int i, d0.b bVar, y yVar, b0 b0Var, int i2) {
            if (m(i, bVar)) {
                this.b.w(yVar, A(b0Var, bVar), i2);
            }
        }

        @Override // z6.l0
        public void onUpstreamDiscarded(int i, d0.b bVar, b0 b0Var) {
            if (m(i, bVar)) {
                this.b.z(A(b0Var, bVar));
            }
        }

        @Override // l6.t
        public void r(int i, d0.b bVar) {
            if (m(i, bVar)) {
                this.c.j();
            }
        }

        @Override // l6.t
        public void x(int i, d0.b bVar, int i2) {
            if (m(i, bVar)) {
                this.c.k(i2);
            }
        }

        @Override // l6.t
        public void z(int i, d0.b bVar) {
            if (m(i, bVar)) {
                this.c.m();
            }
        }
    }

    private static final class b<T> {
        public final d0 a;
        public final d0.c b;
        public final h<T>.a c;

        public b(d0 d0Var, d0.c cVar, h<T>.a aVar) {
            this.a = d0Var;
            this.b = cVar;
            this.c = aVar;
        }
    }

    protected h() {
    }

    @Override // z6.a
    protected void A() {
        for (b<T> bVar : this.h.values()) {
            bVar.a.m(bVar.b);
        }
    }

    @Override // z6.a
    protected void D(c6.d0 d0Var) {
        this.j = d0Var;
        this.i = z5.t0.z();
    }

    @Override // z6.a
    protected void F() {
        for (b<T> bVar : this.h.values()) {
            bVar.a.f(bVar.b);
            bVar.a.k(bVar.c);
            bVar.a.p(bVar.c);
        }
        this.h.clear();
    }

    protected abstract d0.b H(T t, d0.b bVar);

    protected long I(T t, long j, d0.b bVar) {
        return j;
    }

    protected int J(T t, int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void K(T t, d0 d0Var, x5.d0 d0Var2);

    protected final void L(final T t, d0 d0Var) {
        com.google.common.base.p.d(!this.h.containsKey(t));
        d0.c cVar = new d0.c() { // from class: z6.g
            @Override // z6.d0.c
            public final void c(d0 d0Var2, x5.d0 d0Var3) {
                this.a.K(t, d0Var2, d0Var3);
            }
        };
        a aVar = new a(t);
        this.h.put(t, new b<>(d0Var, cVar, aVar));
        d0Var.q((Handler) com.google.common.base.p.s(this.i), aVar);
        d0Var.l((Handler) com.google.common.base.p.s(this.i), aVar);
        d0Var.j(cVar, this.j, B());
        if (C()) {
            return;
        }
        d0Var.n(cVar);
    }

    @Override // z6.d0
    public void g() throws IOException {
        Iterator<b<T>> it = this.h.values().iterator();
        while (it.hasNext()) {
            it.next().a.g();
        }
    }

    @Override // z6.a
    protected void z() {
        for (b<T> bVar : this.h.values()) {
            bVar.a.n(bVar.b);
        }
    }
}
