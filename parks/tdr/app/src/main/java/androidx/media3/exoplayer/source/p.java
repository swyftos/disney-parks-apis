package androidx.media3.exoplayer.source;

import K0.C0395b;
import N0.C0574a;
import android.util.Pair;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: MaskingMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p extends L {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f11299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final K0.E.c f11300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final K0.E.b f11301o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f11302p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private o f11303q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11304r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11305s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11306t;

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    private static final class a extends m {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f11307h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f11308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Object f11309g;

        private a(K0.E e5, Object obj, Object obj2) {
            super(e5);
            this.f11308f = obj;
            this.f11309g = obj2;
        }

        public static a u(K0.u uVar) {
            return new a(new b(uVar), K0.E.c.f1583q, f11307h);
        }

        public static a v(K0.E e5, Object obj, Object obj2) {
            return new a(e5, obj, obj2);
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public int b(Object obj) {
            Object obj2;
            K0.E e5 = this.f11284e;
            if (f11307h.equals(obj) && (obj2 = this.f11309g) != null) {
                obj = obj2;
            }
            return e5.b(obj);
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.b g(int i5, K0.E.b bVar, boolean z4) {
            this.f11284e.g(i5, bVar, z4);
            if (N0.G.c(bVar.f1571b, this.f11309g) && z4) {
                bVar.f1571b = f11307h;
            }
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public Object m(int i5) {
            Object objM = this.f11284e.m(i5);
            return N0.G.c(objM, this.f11309g) ? f11307h : objM;
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.c o(int i5, K0.E.c cVar, long j5) {
            this.f11284e.o(i5, cVar, j5);
            if (N0.G.c(cVar.f1593a, this.f11308f)) {
                cVar.f1593a = K0.E.c.f1583q;
            }
            return cVar;
        }

        public a t(K0.E e5) {
            return new a(e5, this.f11308f, this.f11309g);
        }
    }

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    public static final class b extends K0.E {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final K0.u f11310e;

        public b(K0.u uVar) {
            this.f11310e = uVar;
        }

        @Override // K0.E
        public int b(Object obj) {
            return obj == a.f11307h ? 0 : -1;
        }

        @Override // K0.E
        public K0.E.b g(int i5, K0.E.b bVar, boolean z4) {
            bVar.t(z4 ? 0 : null, z4 ? a.f11307h : null, 0, -9223372036854775807L, 0L, C0395b.f1746g, true);
            return bVar;
        }

        @Override // K0.E
        public int i() {
            return 1;
        }

        @Override // K0.E
        public Object m(int i5) {
            return a.f11307h;
        }

        @Override // K0.E
        public K0.E.c o(int i5, K0.E.c cVar, long j5) {
            cVar.g(K0.E.c.f1583q, this.f11310e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f1603k = true;
            return cVar;
        }

        @Override // K0.E
        public int p() {
            return 1;
        }
    }

    public p(r rVar, boolean z4) {
        super(rVar);
        this.f11299m = z4 && rVar.o();
        this.f11300n = new K0.E.c();
        this.f11301o = new K0.E.b();
        K0.E eP = rVar.p();
        if (eP == null) {
            this.f11302p = a.u(rVar.e());
        } else {
            this.f11302p = a.v(eP, null, null);
            this.f11306t = true;
        }
    }

    private Object S(Object obj) {
        return (this.f11302p.f11309g == null || !this.f11302p.f11309g.equals(obj)) ? obj : a.f11307h;
    }

    private Object T(Object obj) {
        return (this.f11302p.f11309g == null || !obj.equals(a.f11307h)) ? obj : this.f11302p.f11309g;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private boolean V(long j5) {
        o oVar = this.f11303q;
        int iB = this.f11302p.b(oVar.f11290a.f11312a);
        if (iB == -1) {
            return false;
        }
        long j6 = this.f11302p.f(iB, this.f11301o).f1573d;
        if (j6 != -9223372036854775807L && j5 >= j6) {
            j5 = Math.max(0L, j6 - 1);
        }
        oVar.u(j5);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.AbstractC0887a
    public void A() {
        this.f11305s = false;
        this.f11304r = false;
        super.A();
    }

    @Override // androidx.media3.exoplayer.source.L
    protected r.b H(r.b bVar) {
        return bVar.a(S(bVar.f11312a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.L
    protected void N(K0.E e5) {
        long j5;
        r.b bVarA;
        if (this.f11305s) {
            this.f11302p = this.f11302p.t(e5);
            o oVar = this.f11303q;
            if (oVar != null) {
                V(oVar.n());
            }
        } else {
            if (!e5.q()) {
                e5.n(0, this.f11300n);
                long jC = this.f11300n.c();
                Object obj = this.f11300n.f1593a;
                o oVar2 = this.f11303q;
                if (oVar2 != null) {
                    long jQ = oVar2.q();
                    this.f11302p.h(this.f11303q.f11290a.f11312a, this.f11301o);
                    long jN = this.f11301o.n() + jQ;
                    if (jN != this.f11302p.n(0, this.f11300n).c()) {
                        j5 = jN;
                    } else {
                        j5 = jC;
                    }
                } else {
                    j5 = jC;
                }
                Pair<Object, Long> pairJ = e5.j(this.f11300n, this.f11301o, 0, j5);
                Object obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                this.f11302p = this.f11306t ? this.f11302p.t(e5) : a.v(e5, obj, obj2);
                o oVar3 = this.f11303q;
                if (oVar3 != null && V(jLongValue)) {
                    r.b bVar = oVar3.f11290a;
                    bVarA = bVar.a(T(bVar.f11312a));
                }
                this.f11306t = true;
                this.f11305s = true;
                z(this.f11302p);
                if (bVarA != null) {
                    ((o) C0574a.e(this.f11303q)).j(bVarA);
                }
            }
            this.f11302p = this.f11306t ? this.f11302p.t(e5) : a.v(e5, K0.E.c.f1583q, a.f11307h);
        }
        bVarA = null;
        this.f11306t = true;
        this.f11305s = true;
        z(this.f11302p);
        if (bVarA != null) {
            ((o) C0574a.e(this.f11303q)).j(bVarA);
        }
    }

    @Override // androidx.media3.exoplayer.source.L
    public void Q() {
        if (this.f11299m) {
            return;
        }
        this.f11304r = true;
        P();
    }

    @Override // androidx.media3.exoplayer.source.r
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public o d(r.b bVar, p008b1.b bVar2, long j5) {
        o oVar = new o(bVar, bVar2, j5);
        oVar.w(this.f11192k);
        if (this.f11305s) {
            oVar.j(bVar.a(T(bVar.f11312a)));
            return oVar;
        }
        this.f11303q = oVar;
        if (!this.f11304r) {
            this.f11304r = true;
            P();
        }
        return oVar;
    }

    public K0.E U() {
        return this.f11302p;
    }

    @Override // androidx.media3.exoplayer.source.L, androidx.media3.exoplayer.source.r
    public void c(K0.u uVar) {
        if (this.f11306t) {
            this.f11302p = this.f11302p.t(new Y0.t(this.f11302p.f11284e, uVar));
        } else {
            this.f11302p = a.u(uVar);
        }
        this.f11192k.c(uVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((o) qVar).v();
        if (qVar == this.f11303q) {
            this.f11303q = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.r
    public void n() {
    }
}
