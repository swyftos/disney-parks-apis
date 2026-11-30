package b7;

import android.util.Pair;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class a0 extends n1 {
    private final boolean m;
    private final e6.d0.c n;
    private final e6.d0.b o;
    private a p;
    private z q;
    private boolean r;
    private boolean s;
    private boolean t;

    private static final class a extends w {
        public static final Object h = new Object();
        private final Object f;
        private final Object g;

        private a(e6.d0 d0Var, Object obj, Object obj2) {
            super(d0Var);
            this.f = obj;
            this.g = obj2;
        }

        public static a u(e6.r rVar) {
            return new a(new b(rVar), e6.d0.c.q, h);
        }

        public static a v(e6.d0 d0Var, Object obj, Object obj2) {
            return new a(d0Var, obj, obj2);
        }

        @Override // b7.w, e6.d0
        public int b(Object obj) {
            Object obj2;
            e6.d0 d0Var = this.e;
            if (h.equals(obj) && (obj2 = this.g) != null) {
                obj = obj2;
            }
            return d0Var.b(obj);
        }

        @Override // b7.w, e6.d0
        public e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
            this.e.g(i, bVar, z);
            if (Objects.equals(bVar.b, this.g) && z) {
                bVar.b = h;
            }
            return bVar;
        }

        @Override // b7.w, e6.d0
        public Object m(int i) {
            Object objM = this.e.m(i);
            return Objects.equals(objM, this.g) ? h : objM;
        }

        @Override // b7.w, e6.d0
        public e6.d0.c o(int i, e6.d0.c cVar, long j) {
            this.e.o(i, cVar, j);
            if (Objects.equals(cVar.a, this.f)) {
                cVar.a = e6.d0.c.q;
            }
            return cVar;
        }

        public a t(e6.d0 d0Var) {
            return new a(d0Var, this.f, this.g);
        }
    }

    public static final class b extends e6.d0 {
        private final e6.r e;

        public b(e6.r rVar) {
            this.e = rVar;
        }

        @Override // e6.d0
        public int b(Object obj) {
            return obj == a.h ? 0 : -1;
        }

        @Override // e6.d0
        public e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
            bVar.u(z ? 0 : null, z ? a.h : null, 0, -9223372036854775807L, 0L, e6.b.g, true);
            return bVar;
        }

        @Override // e6.d0
        public int i() {
            return 1;
        }

        @Override // e6.d0
        public Object m(int i) {
            return a.h;
        }

        @Override // e6.d0
        public e6.d0.c o(int i, e6.d0.c cVar, long j) {
            cVar.g(e6.d0.c.q, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.k = true;
            return cVar;
        }

        @Override // e6.d0
        public int p() {
            return 1;
        }
    }

    public a0(d0 d0Var, boolean z) {
        super(d0Var);
        this.m = z && d0Var.isSingleWindow();
        this.n = new e6.d0.c();
        this.o = new e6.d0.b();
        e6.d0 initialTimeline = d0Var.getInitialTimeline();
        if (initialTimeline == null) {
            this.p = a.u(d0Var.getMediaItem());
        } else {
            this.p = a.v(initialTimeline, null, null);
            this.t = true;
        }
    }

    private Object T(Object obj) {
        return (this.p.g == null || !this.p.g.equals(obj)) ? obj : a.h;
    }

    private Object U(Object obj) {
        return (this.p.g == null || !obj.equals(a.h)) ? obj : this.p.g;
    }

    private boolean W(long j) {
        z zVar = this.q;
        int iB = this.p.b(zVar.a.a);
        if (iB == -1) {
            return false;
        }
        long j2 = this.p.f(iB, this.o).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zVar.m(j);
        return true;
    }

    @Override // b7.h, b7.a
    public void B() {
        this.s = false;
        this.r = false;
        super.B();
    }

    @Override // b7.n1
    protected d0.b I(d0.b bVar) {
        return bVar.a(T(bVar.a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // b7.n1
    protected void O(e6.d0 d0Var) {
        long j;
        d0.b bVarA;
        if (this.s) {
            this.p = this.p.t(d0Var);
            z zVar = this.q;
            if (zVar != null) {
                W(zVar.i());
            }
        } else {
            if (!d0Var.q()) {
                d0Var.n(0, this.n);
                long jC = this.n.c();
                Object obj = this.n.a;
                z zVar2 = this.q;
                if (zVar2 != null) {
                    long j2 = zVar2.j();
                    this.p.h(this.q.a.a, this.o);
                    long jO = this.o.o() + j2;
                    if (jO != this.p.n(0, this.n).c()) {
                        j = jO;
                    } else {
                        j = jC;
                    }
                } else {
                    j = jC;
                }
                Pair<Object, Long> pairJ = d0Var.j(this.n, this.o, 0, j);
                Object obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                this.p = this.t ? this.p.t(d0Var) : a.v(d0Var, obj, obj2);
                z zVar3 = this.q;
                if (zVar3 != null && W(jLongValue)) {
                    d0.b bVar = zVar3.a;
                    bVarA = bVar.a(U(bVar.a));
                }
                this.t = true;
                this.s = true;
                A(this.p);
                if (bVarA != null) {
                    ((z) com.google.common.base.s.s(this.q)).e(bVarA);
                }
            }
            this.p = this.t ? this.p.t(d0Var) : a.v(d0Var, e6.d0.c.q, a.h);
        }
        bVarA = null;
        this.t = true;
        this.s = true;
        A(this.p);
        if (bVarA != null) {
            ((z) com.google.common.base.s.s(this.q)).e(bVarA);
        }
    }

    @Override // b7.n1
    public void R() {
        if (this.m) {
            return;
        }
        this.r = true;
        Q();
    }

    @Override // b7.d0
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public z o(d0.b bVar, f7.b bVar2, long j) {
        z zVar = new z(bVar, bVar2, j);
        zVar.o(this.k);
        if (this.s) {
            zVar.e(bVar.a(U(bVar.a)));
            return zVar;
        }
        this.q = zVar;
        if (!this.r) {
            this.r = true;
            Q();
        }
        return zVar;
    }

    public e6.d0 V() {
        return this.p;
    }

    @Override // b7.n1, b7.d0
    public void c(e6.r rVar) {
        if (this.t) {
            a aVar = this.p;
            this.p = aVar.t(j1.s(aVar.e, rVar));
        } else {
            this.p = a.u(rVar);
        }
        this.k.c(rVar);
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        ((z) c0Var).n();
        if (c0Var == this.q) {
            this.q = null;
        }
    }
}
