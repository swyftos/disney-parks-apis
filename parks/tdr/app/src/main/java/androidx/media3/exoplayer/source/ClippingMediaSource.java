package androidx.media3.exoplayer.source;

import N0.C0574a;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ClippingMediaSource extends L {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f11083m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f11084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f11085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f11086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<C0888b> f11088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final K0.E.c f11089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f11090t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IllegalClippingException f11091u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f11092v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f11093w;

    public static final class IllegalClippingException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11094a;

        public IllegalClippingException(int i5) {
            super("Illegal clipping: " + a(i5));
            this.f11094a = i5;
        }

        private static String a(int i5) {
            if (i5 == 0) {
                return "invalid period count";
            }
            if (i5 != 1) {
                return i5 != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    private static final class a extends m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f11095f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f11096g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f11097h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f11098i;

        public a(K0.E e5, long j5, long j6) throws IllegalClippingException {
            super(e5);
            boolean z4 = false;
            if (e5.i() != 1) {
                throw new IllegalClippingException(0);
            }
            K0.E.c cVarN = e5.n(0, new K0.E.c());
            long jMax = Math.max(0L, j5);
            if (!cVarN.f1603k && jMax != 0 && !cVarN.f1600h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j6 == Long.MIN_VALUE ? cVarN.f1605m : Math.max(0L, j6);
            long j7 = cVarN.f1605m;
            if (j7 != -9223372036854775807L) {
                jMax2 = jMax2 > j7 ? j7 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f11095f = jMax;
            this.f11096g = jMax2;
            this.f11097h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarN.f1601i && (jMax2 == -9223372036854775807L || (j7 != -9223372036854775807L && jMax2 == j7))) {
                z4 = true;
            }
            this.f11098i = z4;
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.b g(int i5, K0.E.b bVar, boolean z4) {
            this.f11284e.g(0, bVar, z4);
            long jN = bVar.n() - this.f11095f;
            long j5 = this.f11097h;
            return bVar.s(bVar.f1570a, bVar.f1571b, 0, j5 != -9223372036854775807L ? j5 - jN : -9223372036854775807L, jN);
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.c o(int i5, K0.E.c cVar, long j5) {
            this.f11284e.o(0, cVar, 0L);
            long j6 = cVar.f1608p;
            long j7 = this.f11095f;
            cVar.f1608p = j6 + j7;
            cVar.f1605m = this.f11097h;
            cVar.f1601i = this.f11098i;
            long j8 = cVar.f1604l;
            if (j8 != -9223372036854775807L) {
                long jMax = Math.max(j8, j7);
                cVar.f1604l = jMax;
                long j9 = this.f11096g;
                if (j9 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j9);
                }
                cVar.f1604l = jMax - this.f11095f;
            }
            long jH1 = N0.G.h1(this.f11095f);
            long j10 = cVar.f1597e;
            if (j10 != -9223372036854775807L) {
                cVar.f1597e = j10 + jH1;
            }
            long j11 = cVar.f1598f;
            if (j11 != -9223372036854775807L) {
                cVar.f1598f = j11 + jH1;
            }
            return cVar;
        }
    }

    public ClippingMediaSource(r rVar, long j5, long j6, boolean z4, boolean z5, boolean z6) {
        super((r) C0574a.e(rVar));
        C0574a.a(j5 >= 0);
        this.f11083m = j5;
        this.f11084n = j6;
        this.f11085o = z4;
        this.f11086p = z5;
        this.f11087q = z6;
        this.f11088r = new ArrayList<>();
        this.f11089s = new K0.E.c();
    }

    private void R(K0.E e5) {
        long j5;
        e5.n(0, this.f11089s);
        long jE = this.f11089s.e();
        long j6 = Long.MIN_VALUE;
        if (this.f11090t == null || this.f11088r.isEmpty() || this.f11086p) {
            j5 = this.f11083m;
            long j7 = this.f11084n;
            if (this.f11087q) {
                long jC = this.f11089s.c();
                j5 += jC;
                j7 += jC;
            }
            this.f11092v = jE + j5;
            this.f11093w = this.f11084n != Long.MIN_VALUE ? jE + j7 : Long.MIN_VALUE;
            int size = this.f11088r.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f11088r.get(i5).u(this.f11092v, this.f11093w);
            }
            j6 = j7;
        } else {
            j5 = this.f11092v - jE;
            if (this.f11084n != Long.MIN_VALUE) {
                j6 = this.f11093w - jE;
            }
        }
        try {
            a aVar = new a(e5, j5, j6);
            this.f11090t = aVar;
            z(aVar);
        } catch (IllegalClippingException e6) {
            this.f11091u = e6;
            for (int i6 = 0; i6 < this.f11088r.size(); i6++) {
                this.f11088r.get(i6).r(this.f11091u);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.AbstractC0887a
    protected void A() {
        super.A();
        this.f11091u = null;
        this.f11090t = null;
    }

    @Override // androidx.media3.exoplayer.source.L
    protected void N(K0.E e5) {
        if (this.f11091u != null) {
            return;
        }
        R(e5);
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, p008b1.b bVar2, long j5) {
        C0888b c0888b = new C0888b(this.f11192k.d(bVar, bVar2, j5), this.f11085o, this.f11092v, this.f11093w);
        this.f11088r.add(c0888b);
        return c0888b;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        C0574a.g(this.f11088r.remove(qVar));
        this.f11192k.h(((C0888b) qVar).f11217a);
        if (!this.f11088r.isEmpty() || this.f11086p) {
            return;
        }
        R(((a) C0574a.e(this.f11090t)).f11284e);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.r
    public void n() throws IOException {
        IllegalClippingException illegalClippingException = this.f11091u;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.n();
    }
}
