package p114x1;

import N0.G;
import N0.n;
import java.math.RoundingMode;
import p023e1.J;
import p023e1.K;

/* JADX INFO: compiled from: IndexSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f21316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f21317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f21319e;

    public b(long j5, long j6, long j7) {
        this.f21319e = j5;
        this.f21315a = j7;
        n nVar = new n();
        this.f21316b = nVar;
        n nVar2 = new n();
        this.f21317c = nVar2;
        nVar.a(0L);
        nVar2.a(j6);
        int i5 = -2147483647;
        if (j5 == -9223372036854775807L) {
            this.f21318d = -2147483647;
            return;
        }
        long jW0 = G.W0(j6 - j7, 8L, j5, RoundingMode.HALF_UP);
        if (jW0 > 0 && jW0 <= 2147483647L) {
            i5 = (int) jW0;
        }
        this.f21318d = i5;
    }

    public boolean a(long j5) {
        n nVar = this.f21316b;
        return j5 - nVar.b(nVar.c() - 1) < 100000;
    }

    public void b(long j5, long j6) {
        if (a(j5)) {
            return;
        }
        this.f21316b.a(j5);
        this.f21317c.a(j6);
    }

    void c(long j5) {
        this.f21319e = j5;
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        int iE = G.e(this.f21316b, j5, true, true);
        K k5 = new K(this.f21316b.b(iE), this.f21317c.b(iE));
        if (k5.f17000a == j5 || iE == this.f21316b.c() - 1) {
            return new J.a(k5);
        }
        int i5 = iE + 1;
        return new J.a(k5, new K(this.f21316b.b(i5), this.f21317c.b(i5)));
    }

    @Override // p114x1.g
    public long g() {
        return this.f21315a;
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p114x1.g
    public long j(long j5) {
        return this.f21316b.b(G.e(this.f21317c, j5, true, true));
    }

    @Override // p114x1.g
    public int l() {
        return this.f21318d;
    }

    @Override // p023e1.J
    public long m() {
        return this.f21319e;
    }
}
