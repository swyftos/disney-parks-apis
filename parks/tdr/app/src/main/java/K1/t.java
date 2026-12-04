package K1;

import N0.C0574a;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.O;

/* JADX INFO: compiled from: MpegAudioReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.v f2569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1.F.a f2570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f2573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2581m;

    public t() {
        this(null, 0);
    }

    private void a(N0.v vVar) {
        byte[] bArrE = vVar.e();
        int iG = vVar.g();
        for (int iF = vVar.f(); iF < iG; iF++) {
            byte b5 = bArrE[iF];
            boolean z4 = (b5 & 255) == 255;
            boolean z5 = this.f2578j && (b5 & 224) == 224;
            this.f2578j = z4;
            if (z5) {
                vVar.U(iF + 1);
                this.f2578j = false;
                this.f2569a.e()[1] = bArrE[iF];
                this.f2576h = 2;
                this.f2575g = 1;
                return;
            }
        }
        vVar.U(iG);
    }

    @RequiresNonNull({"output"})
    private void g(N0.v vVar) {
        int iMin = Math.min(vVar.a(), this.f2580l - this.f2576h);
        this.f2573e.e(vVar, iMin);
        int i5 = this.f2576h + iMin;
        this.f2576h = i5;
        if (i5 < this.f2580l) {
            return;
        }
        C0574a.g(this.f2581m != -9223372036854775807L);
        this.f2573e.b(this.f2581m, 1, this.f2580l, 0, null);
        this.f2581m += this.f2579k;
        this.f2576h = 0;
        this.f2575g = 0;
    }

    @RequiresNonNull({"output"})
    private void h(N0.v vVar) {
        int iMin = Math.min(vVar.a(), 4 - this.f2576h);
        vVar.l(this.f2569a.e(), this.f2576h, iMin);
        int i5 = this.f2576h + iMin;
        this.f2576h = i5;
        if (i5 < 4) {
            return;
        }
        this.f2569a.U(0);
        if (!this.f2570b.a(this.f2569a.q())) {
            this.f2576h = 0;
            this.f2575g = 1;
            return;
        }
        e1.F.a aVar = this.f2570b;
        this.f2580l = aVar.f16989c;
        if (!this.f2577i) {
            this.f2579k = (((long) aVar.f16993g) * 1000000) / ((long) aVar.f16990d);
            this.f2573e.a(new K0.r.b().a0(this.f2574f).o0(this.f2570b.f16988b).f0(4096).N(this.f2570b.f16991e).p0(this.f2570b.f16990d).e0(this.f2571c).m0(this.f2572d).K());
            this.f2577i = true;
        }
        this.f2569a.U(0);
        this.f2573e.e(this.f2569a, 4);
        this.f2575g = 2;
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2575g = 0;
        this.f2576h = 0;
        this.f2578j = false;
        this.f2581m = -9223372036854775807L;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        C0574a.i(this.f2573e);
        while (vVar.a() > 0) {
            int i5 = this.f2575g;
            if (i5 == 0) {
                a(vVar);
            } else if (i5 == 1) {
                h(vVar);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException();
                }
                g(vVar);
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2574f = dVar.b();
        this.f2573e = rVar.s(dVar.c(), 1);
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2581m = j5;
    }

    public t(String str, int i5) {
        this.f2575g = 0;
        N0.v vVar = new N0.v(4);
        this.f2569a = vVar;
        vVar.e()[0] = -1;
        this.f2570b = new e1.F.a();
        this.f2581m = -9223372036854775807L;
        this.f2571c = str;
        this.f2572d = i5;
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
    }
}
