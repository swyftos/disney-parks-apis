package p289w1;

import M0.G;
import M0.n;
import java.math.RoundingMode;
import p042d1.J;
import p042d1.K;

/* JADX INFO: compiled from: IndexSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f57891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f57892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f57893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f57895e;

    public b(long j10, long j11, long j12) {
        this.f57895e = j10;
        this.f57891a = j12;
        n nVar = new n();
        this.f57892b = nVar;
        n nVar2 = new n();
        this.f57893c = nVar2;
        nVar.a(0L);
        nVar2.a(j11);
        int i10 = -2147483647;
        if (j10 == -9223372036854775807L) {
            this.f57894d = -2147483647;
            return;
        }
        long jW0 = G.W0(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jW0 > 0 && jW0 <= 2147483647L) {
            i10 = (int) jW0;
        }
        this.f57894d = i10;
    }

    public boolean a(long j10) {
        n nVar = this.f57892b;
        return j10 - nVar.b(nVar.c() - 1) < 100000;
    }

    public void b(long j10, long j11) {
        if (a(j10)) {
            return;
        }
        this.f57892b.a(j10);
        this.f57893c.a(j11);
    }

    void c(long j10) {
        this.f57895e = j10;
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        int iE = G.e(this.f57892b, j10, true, true);
        K k10 = new K(this.f57892b.b(iE), this.f57893c.b(iE));
        if (k10.f32507a == j10 || iE == this.f57892b.c() - 1) {
            return new J.a(k10);
        }
        int i10 = iE + 1;
        return new J.a(k10, new K(this.f57892b.b(i10), this.f57893c.b(i10)));
    }

    @Override // p289w1.g
    public long f() {
        return this.f57891a;
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p289w1.g
    public long h(long j10) {
        return this.f57892b.b(G.e(this.f57893c, j10, true, true));
    }

    @Override // p289w1.g
    public int l() {
        return this.f57894d;
    }

    @Override // p042d1.J
    public long m() {
        return this.f57895e;
    }
}
