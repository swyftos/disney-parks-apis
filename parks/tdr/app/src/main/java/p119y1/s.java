package p119y1;

import K0.r;

/* JADX INFO: compiled from: Track.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f21638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f21640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f21641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t[] f21643k;

    public s(int i5, int i6, long j5, long j6, long j7, r rVar, int i7, t[] tVarArr, int i8, long[] jArr, long[] jArr2) {
        this.f21633a = i5;
        this.f21634b = i6;
        this.f21635c = j5;
        this.f21636d = j6;
        this.f21637e = j7;
        this.f21638f = rVar;
        this.f21639g = i7;
        this.f21643k = tVarArr;
        this.f21642j = i8;
        this.f21640h = jArr;
        this.f21641i = jArr2;
    }

    public t a(int i5) {
        t[] tVarArr = this.f21643k;
        if (tVarArr == null) {
            return null;
        }
        return tVarArr[i5];
    }
}
