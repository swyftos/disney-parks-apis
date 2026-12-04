package p023e1;

import N0.C0574a;
import N0.G;

/* JADX INFO: compiled from: FlacSeekTableSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f17167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17168b;

    public x(y yVar, long j5) {
        this.f17167a = yVar;
        this.f17168b = j5;
    }

    private K a(long j5, long j6) {
        return new K((j5 * 1000000) / ((long) this.f17167a.f17173e), this.f17168b + j6);
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        C0574a.i(this.f17167a.f17179k);
        y yVar = this.f17167a;
        y.a aVar = yVar.f17179k;
        long[] jArr = aVar.f17181a;
        long[] jArr2 = aVar.f17182b;
        int iG = G.g(jArr, yVar.i(j5), true, false);
        K kA = a(iG == -1 ? 0L : jArr[iG], iG != -1 ? jArr2[iG] : 0L);
        if (kA.f17000a == j5 || iG == jArr.length - 1) {
            return new J.a(kA);
        }
        int i5 = iG + 1;
        return new J.a(kA, a(jArr[i5], jArr2[i5]));
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p023e1.J
    public long m() {
        return this.f17167a.f();
    }
}
