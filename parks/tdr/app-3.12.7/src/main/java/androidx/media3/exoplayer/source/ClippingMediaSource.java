package androidx.media3.exoplayer.source;

import M0.C1466a;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class ClippingMediaSource extends L {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f20435m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f20436n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f20437o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f20438p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f20439q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<C2361b> f20440r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final J0.E.c f20441s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f20442t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IllegalClippingException f20443u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f20444v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f20445w;

    public static final class IllegalClippingException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20446a;

        public IllegalClippingException(int i10) {
            super("Illegal clipping: " + a(i10));
            this.f20446a = i10;
        }

        private static String a(int i10) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 != 1) {
                return i10 != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    private static final class a extends m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f20447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f20448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f20449h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f20450i;

        public a(J0.E e10, long j10, long j11) throws IllegalClippingException {
            super(e10);
            boolean z10 = false;
            if (e10.i() != 1) {
                throw new IllegalClippingException(0);
            }
            J0.E.c cVarN = e10.n(0, new J0.E.c());
            long jMax = Math.max(0L, j10);
            if (!cVarN.f3158k && jMax != 0 && !cVarN.f3155h) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? cVarN.f3160m : Math.max(0L, j11);
            long j12 = cVarN.f3160m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f20447f = jMax;
            this.f20448g = jMax2;
            this.f20449h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarN.f3156i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z10 = true;
            }
            this.f20450i = z10;
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.b g(int i10, J0.E.b bVar, boolean z10) {
            this.f20636e.g(0, bVar, z10);
            long jN = bVar.n() - this.f20447f;
            long j10 = this.f20449h;
            return bVar.s(bVar.f3125a, bVar.f3126b, 0, j10 != -9223372036854775807L ? j10 - jN : -9223372036854775807L, jN);
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.c o(int i10, J0.E.c cVar, long j10) {
            this.f20636e.o(0, cVar, 0L);
            long j11 = cVar.f3163p;
            long j12 = this.f20447f;
            cVar.f3163p = j11 + j12;
            cVar.f3160m = this.f20449h;
            cVar.f3156i = this.f20450i;
            long j13 = cVar.f3159l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                cVar.f3159l = jMax;
                long j14 = this.f20448g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                cVar.f3159l = jMax - this.f20447f;
            }
            long jH1 = M0.G.h1(this.f20447f);
            long j15 = cVar.f3152e;
            if (j15 != -9223372036854775807L) {
                cVar.f3152e = j15 + jH1;
            }
            long j16 = cVar.f3153f;
            if (j16 != -9223372036854775807L) {
                cVar.f3153f = j16 + jH1;
            }
            return cVar;
        }
    }

    public ClippingMediaSource(r rVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        super((r) C1466a.e(rVar));
        C1466a.a(j10 >= 0);
        this.f20435m = j10;
        this.f20436n = j11;
        this.f20437o = z10;
        this.f20438p = z11;
        this.f20439q = z12;
        this.f20440r = new ArrayList<>();
        this.f20441s = new J0.E.c();
    }

    private void R(J0.E e10) {
        long j10;
        e10.n(0, this.f20441s);
        long jE = this.f20441s.e();
        long j11 = Long.MIN_VALUE;
        if (this.f20442t == null || this.f20440r.isEmpty() || this.f20438p) {
            j10 = this.f20435m;
            long j12 = this.f20436n;
            if (this.f20439q) {
                long jC = this.f20441s.c();
                j10 += jC;
                j12 += jC;
            }
            this.f20444v = jE + j10;
            this.f20445w = this.f20436n != Long.MIN_VALUE ? jE + j12 : Long.MIN_VALUE;
            int size = this.f20440r.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f20440r.get(i10).u(this.f20444v, this.f20445w);
            }
            j11 = j12;
        } else {
            j10 = this.f20444v - jE;
            if (this.f20436n != Long.MIN_VALUE) {
                j11 = this.f20445w - jE;
            }
        }
        try {
            a aVar = new a(e10, j10, j11);
            this.f20442t = aVar;
            z(aVar);
        } catch (IllegalClippingException e11) {
            this.f20443u = e11;
            for (int i11 = 0; i11 < this.f20440r.size(); i11++) {
                this.f20440r.get(i11).r(this.f20443u);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.AbstractC2360a
    protected void A() {
        super.A();
        this.f20443u = null;
        this.f20442t = null;
    }

    @Override // androidx.media3.exoplayer.source.L
    protected void N(J0.E e10) {
        if (this.f20443u != null) {
            return;
        }
        R(e10);
    }

    @Override // androidx.media3.exoplayer.source.r
    public void g(q qVar) {
        C1466a.g(this.f20440r.remove(qVar));
        this.f20544k.g(((C2361b) qVar).f20569a);
        if (!this.f20440r.isEmpty() || this.f20438p) {
            return;
        }
        R(((a) C1466a.e(this.f20442t)).f20636e);
    }

    @Override // androidx.media3.exoplayer.source.r
    public q h(r.b bVar, p002a1.b bVar2, long j10) {
        C2361b c2361b = new C2361b(this.f20544k.h(bVar, bVar2, j10), this.f20437o, this.f20444v, this.f20445w);
        this.f20440r.add(c2361b);
        return c2361b;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.r
    public void n() throws IOException {
        IllegalClippingException illegalClippingException = this.f20443u;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.n();
    }
}
