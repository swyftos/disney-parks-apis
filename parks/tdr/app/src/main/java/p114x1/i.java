package p114x1;

import N0.G;
import N0.v;
import p023e1.F;

/* JADX INFO: compiled from: XingFrame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.a f21350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f21355f;

    private i(F.a aVar, long j5, long j6, long[] jArr, int i5, int i6) {
        this.f21350a = new F.a(aVar);
        this.f21351b = j5;
        this.f21352c = j6;
        this.f21355f = jArr;
        this.f21353d = i5;
        this.f21354e = i6;
    }

    public static i b(F.a aVar, v vVar) {
        long[] jArr;
        int i5;
        int i6;
        int iQ = vVar.q();
        int iL = (iQ & 1) != 0 ? vVar.L() : -1;
        long J4 = (iQ & 2) != 0 ? vVar.J() : -1L;
        if ((iQ & 4) == 4) {
            jArr = new long[100];
            for (int i7 = 0; i7 < 100; i7++) {
                jArr[i7] = vVar.H();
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
            i6 = iK & 4095;
            i5 = (16773120 & iK) >> 12;
        } else {
            i5 = -1;
            i6 = -1;
        }
        return new i(aVar, iL, J4, jArr2, i5, i6);
    }

    public long a() {
        long j5 = this.f21351b;
        if (j5 == -1 || j5 == 0) {
            return -9223372036854775807L;
        }
        F.a aVar = this.f21350a;
        return G.T0((j5 * ((long) aVar.f16993g)) - 1, aVar.f16990d);
    }
}
