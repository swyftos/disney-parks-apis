package p119y1;

import N0.C0574a;
import N0.G;

/* JADX INFO: compiled from: TrackSampleTable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f21667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f21669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f21670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f21672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f21673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f21674h;

    public v(s sVar, long[] jArr, int[] iArr, int i5, long[] jArr2, int[] iArr2, long j5) {
        C0574a.a(iArr.length == jArr2.length);
        C0574a.a(jArr.length == jArr2.length);
        C0574a.a(iArr2.length == jArr2.length);
        this.f21667a = sVar;
        this.f21669c = jArr;
        this.f21670d = iArr;
        this.f21671e = i5;
        this.f21672f = jArr2;
        this.f21673g = iArr2;
        this.f21674h = j5;
        this.f21668b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j5) {
        for (int iG = G.g(this.f21672f, j5, true, false); iG >= 0; iG--) {
            if ((this.f21673g[iG] & 1) != 0) {
                return iG;
            }
        }
        return -1;
    }

    public int b(long j5) {
        for (int iD = G.d(this.f21672f, j5, true, false); iD < this.f21672f.length; iD++) {
            if ((this.f21673g[iD] & 1) != 0) {
                return iD;
            }
        }
        return -1;
    }
}
