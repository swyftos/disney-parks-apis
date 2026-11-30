package z6;

import android.util.Pair;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a0 extends n1 {
    private final boolean m;
    private final x5.d0.c n;
    private final x5.d0.b o;
    private a p;
    private z q;
    private boolean r;
    private boolean s;
    private boolean t;

    private static final class a extends w {
        public static final Object h = new Object();
        private final Object f;
        private final Object g;

        private a(x5.d0 d0Var, Object obj, Object obj2) {
            super(d0Var);
            this.f = obj;
            this.g = obj2;
        }

        public static a u(x5.r rVar) {
            return new a(new b(rVar), x5.d0.c.q, h);
        }

        public static a v(x5.d0 d0Var, Object obj, Object obj2) {
            return new a(d0Var, obj, obj2);
        }

        @Override // z6.w
        public int b(Object obj) {
            Object obj2;
            x5.d0 d0Var = this.e;
            if (h.equals(obj) && (obj2 = this.g) != null) {
                obj = obj2;
            }
            return d0Var.b(obj);
        }

        @Override // z6.w
        public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
            this.e.g(i, bVar, z);
            if (Objects.equals(bVar.b, this.g) && z) {
                bVar.b = h;
            }
            return bVar;
        }

        @Override // z6.w
        public Object m(int i) {
            Object objM = this.e.m(i);
            return Objects.equals(objM, this.g) ? h : objM;
        }

        @Override // z6.w
        public x5.d0.c o(int i, x5.d0.c cVar, long j) {
            this.e.o(i, cVar, j);
            if (Objects.equals(cVar.a, this.f)) {
                cVar.a = x5.d0.c.q;
            }
            return cVar;
        }

        public a t(x5.d0 d0Var) {
            return new a(d0Var, this.f, this.g);
        }
    }

    public static final class b extends x5.d0 {
        private final x5.r e;

        public b(x5.r rVar) {
            this.e = rVar;
        }

        public int b(Object obj) {
            return obj == a.h ? 0 : -1;
        }

        public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
            bVar.u(z ? 0 : null, z ? a.h : null, 0, -9223372036854775807L, 0L, x5.b.g, true);
            return bVar;
        }

        public int i() {
            return 1;
        }

        public Object m(int i) {
            return a.h;
        }

        public x5.d0.c o(int i, x5.d0.c cVar, long j) {
            cVar.g(x5.d0.c.q, this.e, (Object) null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, (x5.r.g) null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.k = true;
            return cVar;
        }

        public int p() {
            return 1;
        }
    }

    public a0(d0 d0Var, boolean z) {
        super(d0Var);
        this.m = z && d0Var.s();
        this.n = new x5.d0.c();
        this.o = new x5.d0.b();
        x5.d0 d0VarH = d0Var.h();
        if (d0VarH == null) {
            this.p = a.u(d0Var.a());
        } else {
            this.p = a.v(d0VarH, null, null);
            this.t = true;
        }
    }

    private Object X(Object obj) {
        return (this.p.g == null || !this.p.g.equals(obj)) ? obj : a.h;
    }

    private Object Y(Object obj) {
        return (this.p.g == null || !obj.equals(a.h)) ? obj : this.p.g;
    }

    private boolean a0(long j) {
        z zVar = this.q;
        int iB = this.p.b(zVar.a.a);
        if (iB == -1) {
            return false;
        }
        long j2 = this.p.f(iB, this.o).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zVar.v(j);
        return true;
    }

    @Override // z6.h, z6.a
    public void F() {
        this.s = false;
        this.r = false;
        super.F();
    }

    @Override // z6.n1
    protected d0.b N(d0.b bVar) {
        return bVar.a(X(bVar.a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // z6.n1
    protected void T(x5.d0 d0Var) {
        long j;
        d0.b bVarA;
        if (this.s) {
            this.p = this.p.t(d0Var);
            z zVar = this.q;
            if (zVar != null) {
                a0(zVar.o());
            }
        } else {
            if (!d0Var.q()) {
                d0Var.n(0, this.n);
                long jC = this.n.c();
                Object obj = this.n.a;
                z zVar2 = this.q;
                if (zVar2 != null) {
                    long jP = zVar2.p();
                    this.p.h(this.q.a.a, this.o);
                    long jO = this.o.o() + jP;
                    if (jO != this.p.n(0, this.n).c()) {
                        j = jO;
                    } else {
                        j = jC;
                    }
                } else {
                    j = jC;
                }
                Pair pairJ = d0Var.j(this.n, this.o, 0, j);
                Object obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                this.p = this.t ? this.p.t(d0Var) : a.v(d0Var, obj, obj2);
                z zVar3 = this.q;
                if (zVar3 != null && a0(jLongValue)) {
                    d0.b bVar = zVar3.a;
                    bVarA = bVar.a(Y(bVar.a));
                }
                this.t = true;
                this.s = true;
                E(this.p);
                if (bVarA != null) {
                    ((z) com.google.common.base.p.s(this.q)).d(bVarA);
                }
            }
            this.p = this.t ? this.p.t(d0Var) : a.v(d0Var, x5.d0.c.q, a.h);
        }
        bVarA = null;
        this.t = true;
        this.s = true;
        E(this.p);
        if (bVarA != null) {
            ((z) com.google.common.base.p.s(this.q)).d(bVarA);
        }
    }

    @Override // z6.n1
    public void V() {
        if (this.m) {
            return;
        }
        this.r = true;
        U();
    }

    @Override // z6.d0
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public z c(d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        z zVar = new z(bVar, bVar2, j);
        zVar.z(this.k);
        if (this.s) {
            zVar.d(bVar.a(Y(bVar.a)));
            return zVar;
        }
        this.q = zVar;
        if (!this.r) {
            this.r = true;
            U();
        }
        return zVar;
    }

    public x5.d0 Z() {
        return this.p;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        ((z) c0Var).y();
        if (c0Var == this.q) {
            this.q = null;
        }
    }

    @Override // z6.n1, z6.d0
    public void d(x5.r rVar) {
        if (this.t) {
            a aVar = this.p;
            this.p = aVar.t(j1.s(aVar.e, rVar));
        } else {
            this.p = a.u(rVar);
        }
        this.k.d(rVar);
    }
}
