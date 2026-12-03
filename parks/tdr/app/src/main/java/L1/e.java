package L1;

import N0.G;
import p023e1.J;
import p023e1.K;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f2729e;

    public e(c cVar, int i5, long j5, long j6) {
        this.f2725a = cVar;
        this.f2726b = i5;
        this.f2727c = j5;
        long j7 = (j6 - j5) / ((long) cVar.f2720e);
        this.f2728d = j7;
        this.f2729e = a(j7);
    }

    private long a(long j5) {
        return G.U0(j5 * ((long) this.f2726b), 1000000L, this.f2725a.f2718c);
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        long jP = G.p((((long) this.f2725a.f2718c) * j5) / (((long) this.f2726b) * 1000000), 0L, this.f2728d - 1);
        long j6 = this.f2727c + (((long) this.f2725a.f2720e) * jP);
        long jA = a(jP);
        K k5 = new K(jA, j6);
        if (jA >= j5 || jP == this.f2728d - 1) {
            return new J.a(k5);
        }
        long j7 = jP + 1;
        return new J.a(k5, new K(a(j7), this.f2727c + (((long) this.f2725a.f2720e) * j7)));
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p023e1.J
    public long m() {
        return this.f2729e;
    }
}
