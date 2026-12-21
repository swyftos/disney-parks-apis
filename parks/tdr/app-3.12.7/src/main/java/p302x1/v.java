package p302x1;

import M0.C1466a;
import M0.G;

/* JADX INFO: compiled from: TrackSampleTable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f60311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f60313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f60314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f60315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f60316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f60317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f60318h;

    public v(s sVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        C1466a.a(iArr.length == jArr2.length);
        C1466a.a(jArr.length == jArr2.length);
        C1466a.a(iArr2.length == jArr2.length);
        this.f60311a = sVar;
        this.f60313c = jArr;
        this.f60314d = iArr;
        this.f60315e = i10;
        this.f60316f = jArr2;
        this.f60317g = iArr2;
        this.f60318h = j10;
        this.f60312b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j10) {
        for (int iG = G.g(this.f60316f, j10, true, false); iG >= 0; iG--) {
            if ((this.f60317g[iG] & 1) != 0) {
                return iG;
            }
        }
        return -1;
    }

    public int b(long j10) {
        for (int iD = G.d(this.f60316f, j10, true, false); iD < this.f60316f.length; iD++) {
            if ((this.f60317g[iD] & 1) != 0) {
                return iD;
            }
        }
        return -1;
    }
}
