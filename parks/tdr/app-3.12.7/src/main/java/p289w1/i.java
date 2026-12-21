package p289w1;

import M0.G;
import M0.v;
import p042d1.F;

/* JADX INFO: compiled from: XingFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.a f57926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f57928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f57931f;

    private i(F.a aVar, long j10, long j11, long[] jArr, int i10, int i11) {
        this.f57926a = new F.a(aVar);
        this.f57927b = j10;
        this.f57928c = j11;
        this.f57931f = jArr;
        this.f57929d = i10;
        this.f57930e = i11;
    }

    public static i b(F.a aVar, v vVar) {
        long[] jArr;
        int i10;
        int i11;
        int iQ = vVar.q();
        int iL = (iQ & 1) != 0 ? vVar.L() : -1;
        long J10 = (iQ & 2) != 0 ? vVar.J() : -1L;
        if ((iQ & 4) == 4) {
            jArr = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr[i12] = vVar.H();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        if ((iQ & 8) != 0) {
            vVar.V(4);
        }
        if (vVar.a() >= 24) {
            vVar.V(21);
            int iK = vVar.K();
            i11 = iK & 4095;
            i10 = (16773120 & iK) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new i(aVar, iL, J10, jArr2, i10, i11);
    }

    public long a() {
        long j10 = this.f57927b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        F.a aVar = this.f57926a;
        return G.T0((j10 * ((long) aVar.f32500g)) - 1, aVar.f32497d);
    }
}
