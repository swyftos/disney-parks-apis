package b7;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public abstract class h<T> extends b7.a {
    private final HashMap<T, b<T>> h = new HashMap<>();
    private Handler i;
    private j6.x j;

    private final class a implements l0, q6.t {
        private final T a;
        private l0.a b;
        private q6.t.a c;

        public a(T t) {
            this.b = h.this.u(null);
            this.c = h.this.s(null);
            this.a = t;
        }

        private boolean v(int i, d0.b bVar) {
            d0.b bVarD;
            if (bVar != null) {
                bVarD = h.this.D(this.a, bVar);
                if (bVarD == null) {
                    return false;
                }
            } else {
                bVarD = null;
            }
            int iF = h.this.F(this.a, i);
            l0.a aVar = this.b;
            if (aVar.a != iF || !Objects.equals(aVar.b, bVarD)) {
                this.b = h.this.t(iF, bVarD);
            }
            q6.t.a aVar2 = this.c;
            if (aVar2.a == iF && Objects.equals(aVar2.b, bVarD)) {
                return true;
            }
            this.c = h.this.r(iF, bVarD);
            return true;
        }

        private b0 w(b0 b0Var, d0.b bVar) {
            long jE = h.this.E(this.a, b0Var.f, bVar);
            long jE2 = h.this.E(this.a, b0Var.g, bVar);
            return (jE == b0Var.f && jE2 == b0Var.g) ? b0Var : new b0(b0Var.a, b0Var.b, b0Var.c, b0Var.d, b0Var.e, jE, jE2);
        }

        @Override // q6.t
        public void i(int i, d0.b bVar) {
            if (v(i, bVar)) {
                this.c.j();
            }
        }

        @Override // q6.t
        public void k(int i, d0.b bVar, Exception exc) {
            if (v(i, bVar)) {
                this.c.l(exc);
            }
        }

        @Override // q6.t
        public void m(int i, d0.b bVar, q6.h0 h0Var) {
            if (v(i, bVar)) {
                this.c.h(h0Var);
            }
        }

        @Override // q6.t
        public void o(int i, d0.b bVar) {
            if (v(i, bVar)) {
                this.c.i();
            }
        }

        @Override // b7.l0
        public void onDownstreamFormatChanged(int i, d0.b bVar, b0 b0Var) {
            if (v(i, bVar)) {
                this.b.k(w(b0Var, bVar));
            }
        }

        @Override // b7.l0
        public void onLoadCanceled(int i, d0.b bVar, y yVar, b0 b0Var) {
            if (v(i, bVar)) {
                this.b.n(yVar, w(b0Var, bVar));
            }
        }

        @Override // b7.l0
        public void onLoadCompleted(int i, d0.b bVar, y yVar, b0 b0Var) {
            if (v(i, bVar)) {
                this.b.q(yVar, w(b0Var, bVar));
            }
        }

        @Override // b7.l0
        public void onLoadError(int i, d0.b bVar, y yVar, b0 b0Var, IOException iOException, boolean z) {
            if (v(i, bVar)) {
                this.b.t(yVar, w(b0Var, bVar), iOException, z);
            }
        }

        @Override // b7.l0
        public void onLoadStarted(int i, d0.b bVar, y yVar, b0 b0Var, int i2) {
            if (v(i, bVar)) {
                this.b.w(yVar, w(b0Var, bVar), i2);
            }
        }

        @Override // b7.l0
        public void onUpstreamDiscarded(int i, d0.b bVar, b0 b0Var) {
            if (v(i, bVar)) {
                this.b.z(w(b0Var, bVar));
            }
        }

        @Override // q6.t
        public void r(int i, d0.b bVar) {
            if (v(i, bVar)) {
                this.c.m();
            }
        }

        @Override // q6.t
        public void u(int i, d0.b bVar, int i2) {
            if (v(i, bVar)) {
                this.c.k(i2);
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

    @Override // b7.a
    protected void B() {
        for (b<T> bVar : this.h.values()) {
            bVar.a.b(bVar.b);
            bVar.a.q(bVar.c);
            bVar.a.m(bVar.c);
        }
        this.h.clear();
    }

    protected abstract d0.b D(T t, d0.b bVar);

    protected long E(T t, long j, d0.b bVar) {
        return j;
    }

    protected int F(T t, int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void G(T t, d0 d0Var, e6.d0 d0Var2);

    protected final void H(final T t, d0 d0Var) {
        com.google.common.base.s.d(!this.h.containsKey(t));
        d0.c cVar = new d0.c() { // from class: b7.g
            @Override // b7.d0.c
            public final void a(d0 d0Var2, e6.d0 d0Var3) {
                this.a.G(t, d0Var2, d0Var3);
            }
        };
        a aVar = new a(t);
        this.h.put(t, new b<>(d0Var, cVar, aVar));
        d0Var.e((Handler) com.google.common.base.s.s(this.i), aVar);
        d0Var.k((Handler) com.google.common.base.s.s(this.i), aVar);
        d0Var.i(cVar, this.j, x());
        if (y()) {
            return;
        }
        d0Var.a(cVar);
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<b<T>> it = this.h.values().iterator();
        while (it.hasNext()) {
            it.next().a.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // b7.a
    protected void v() {
        for (b<T> bVar : this.h.values()) {
            bVar.a.a(bVar.b);
        }
    }

    @Override // b7.a
    protected void w() {
        for (b<T> bVar : this.h.values()) {
            bVar.a.p(bVar.b);
        }
    }

    @Override // b7.a
    protected void z(j6.x xVar) {
        this.j = xVar;
        this.i = h6.q0.z();
    }
}
