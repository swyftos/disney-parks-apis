package androidx.media3.exoplayer.source;

import J0.C0883b;
import M0.C1466a;
import android.util.Pair;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: MaskingMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p extends L {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f20651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final J0.E.c f20652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final J0.E.b f20653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f20654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private o f20655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f20656r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20657s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f20658t;

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    private static final class a extends m {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f20659h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f20660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Object f20661g;

        private a(J0.E e10, Object obj, Object obj2) {
            super(e10);
            this.f20660f = obj;
            this.f20661g = obj2;
        }

        public static a u(J0.u uVar) {
            return new a(new b(uVar), J0.E.c.f3138q, f20659h);
        }

        public static a v(J0.E e10, Object obj, Object obj2) {
            return new a(e10, obj, obj2);
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public int b(Object obj) {
            Object obj2;
            J0.E e10 = this.f20636e;
            if (f20659h.equals(obj) && (obj2 = this.f20661g) != null) {
                obj = obj2;
            }
            return e10.b(obj);
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.b g(int i10, J0.E.b bVar, boolean z10) {
            this.f20636e.g(i10, bVar, z10);
            if (M0.G.c(bVar.f3126b, this.f20661g) && z10) {
                bVar.f3126b = f20659h;
            }
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public Object m(int i10) {
            Object objM = this.f20636e.m(i10);
            return M0.G.c(objM, this.f20661g) ? f20659h : objM;
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.c o(int i10, J0.E.c cVar, long j10) {
            this.f20636e.o(i10, cVar, j10);
            if (M0.G.c(cVar.f3148a, this.f20660f)) {
                cVar.f3148a = J0.E.c.f3138q;
            }
            return cVar;
        }

        public a t(J0.E e10) {
            return new a(e10, this.f20660f, this.f20661g);
        }
    }

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    public static final class b extends J0.E {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final J0.u f20662e;

        public b(J0.u uVar) {
            this.f20662e = uVar;
        }

        @Override // J0.E
        public int b(Object obj) {
            return obj == a.f20659h ? 0 : -1;
        }

        @Override // J0.E
        public J0.E.b g(int i10, J0.E.b bVar, boolean z10) {
            bVar.t(z10 ? 0 : null, z10 ? a.f20659h : null, 0, -9223372036854775807L, 0L, C0883b.f3301g, true);
            return bVar;
        }

        @Override // J0.E
        public int i() {
            return 1;
        }

        @Override // J0.E
        public Object m(int i10) {
            return a.f20659h;
        }

        @Override // J0.E
        public J0.E.c o(int i10, J0.E.c cVar, long j10) {
            cVar.g(J0.E.c.f3138q, this.f20662e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f3158k = true;
            return cVar;
        }

        @Override // J0.E
        public int p() {
            return 1;
        }
    }

    public p(r rVar, boolean z10) {
        super(rVar);
        this.f20651m = z10 && rVar.o();
        this.f20652n = new J0.E.c();
        this.f20653o = new J0.E.b();
        J0.E eP = rVar.p();
        if (eP == null) {
            this.f20654p = a.u(rVar.c());
        } else {
            this.f20654p = a.v(eP, null, null);
            this.f20658t = true;
        }
    }

    private Object S(Object obj) {
        return (this.f20654p.f20661g == null || !this.f20654p.f20661g.equals(obj)) ? obj : a.f20659h;
    }

    private Object T(Object obj) {
        return (this.f20654p.f20661g == null || !obj.equals(a.f20659h)) ? obj : this.f20654p.f20661g;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private boolean V(long j10) {
        o oVar = this.f20655q;
        int iB = this.f20654p.b(oVar.f20642a.f20664a);
        if (iB == -1) {
            return false;
        }
        long j11 = this.f20654p.f(iB, this.f20653o).f3128d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        oVar.u(j10);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.AbstractC2360a
    public void A() {
        this.f20657s = false;
        this.f20656r = false;
        super.A();
    }

    @Override // androidx.media3.exoplayer.source.L
    protected r.b H(r.b bVar) {
        return bVar.a(S(bVar.f20664a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.L
    protected void N(J0.E e10) {
        long j10;
        r.b bVarA;
        if (this.f20657s) {
            this.f20654p = this.f20654p.t(e10);
            o oVar = this.f20655q;
            if (oVar != null) {
                V(oVar.l());
            }
        } else {
            if (!e10.q()) {
                e10.n(0, this.f20652n);
                long jC = this.f20652n.c();
                Object obj = this.f20652n.f3148a;
                o oVar2 = this.f20655q;
                if (oVar2 != null) {
                    long jN = oVar2.n();
                    this.f20654p.h(this.f20655q.f20642a.f20664a, this.f20653o);
                    long jN2 = this.f20653o.n() + jN;
                    if (jN2 != this.f20654p.n(0, this.f20652n).c()) {
                        j10 = jN2;
                    } else {
                        j10 = jC;
                    }
                } else {
                    j10 = jC;
                }
                Pair<Object, Long> pairJ = e10.j(this.f20652n, this.f20653o, 0, j10);
                Object obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                this.f20654p = this.f20658t ? this.f20654p.t(e10) : a.v(e10, obj, obj2);
                o oVar3 = this.f20655q;
                if (oVar3 != null && V(jLongValue)) {
                    r.b bVar = oVar3.f20642a;
                    bVarA = bVar.a(T(bVar.f20664a));
                }
                this.f20658t = true;
                this.f20657s = true;
                z(this.f20654p);
                if (bVarA != null) {
                    ((o) C1466a.e(this.f20655q)).k(bVarA);
                }
            }
            this.f20654p = this.f20658t ? this.f20654p.t(e10) : a.v(e10, J0.E.c.f3138q, a.f20659h);
        }
        bVarA = null;
        this.f20658t = true;
        this.f20657s = true;
        z(this.f20654p);
        if (bVarA != null) {
            ((o) C1466a.e(this.f20655q)).k(bVarA);
        }
    }

    @Override // androidx.media3.exoplayer.source.L
    public void Q() {
        if (this.f20651m) {
            return;
        }
        this.f20656r = true;
        P();
    }

    @Override // androidx.media3.exoplayer.source.r
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public o h(r.b bVar, p002a1.b bVar2, long j10) {
        o oVar = new o(bVar, bVar2, j10);
        oVar.w(this.f20544k);
        if (this.f20657s) {
            oVar.k(bVar.a(T(bVar.f20664a)));
            return oVar;
        }
        this.f20655q = oVar;
        if (!this.f20656r) {
            this.f20656r = true;
            P();
        }
        return oVar;
    }

    public J0.E U() {
        return this.f20654p;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void g(q qVar) {
        ((o) qVar).v();
        if (qVar == this.f20655q) {
            this.f20655q = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.L, androidx.media3.exoplayer.source.r
    public void j(J0.u uVar) {
        if (this.f20658t) {
            this.f20654p = this.f20654p.t(new X0.t(this.f20654p.f20636e, uVar));
        } else {
            this.f20654p = a.u(uVar);
        }
        this.f20544k.j(uVar);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.r
    public void n() {
    }
}
