package p042d1;

import M0.C1466a;
import M0.G;

/* JADX INFO: compiled from: FlacSeekTableSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f32674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32675b;

    public x(y yVar, long j10) {
        this.f32674a = yVar;
        this.f32675b = j10;
    }

    private K a(long j10, long j11) {
        return new K((j10 * 1000000) / ((long) this.f32674a.f32680e), this.f32675b + j11);
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        C1466a.i(this.f32674a.f32686k);
        y yVar = this.f32674a;
        y.a aVar = yVar.f32686k;
        long[] jArr = aVar.f32688a;
        long[] jArr2 = aVar.f32689b;
        int iG = G.g(jArr, yVar.i(j10), true, false);
        K kA = a(iG == -1 ? 0L : jArr[iG], iG != -1 ? jArr2[iG] : 0L);
        if (kA.f32507a == j10 || iG == jArr.length - 1) {
            return new J.a(kA);
        }
        int i10 = iG + 1;
        return new J.a(kA, a(jArr[i10], jArr2[i10]));
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p042d1.J
    public long m() {
        return this.f32674a.f();
    }
}
