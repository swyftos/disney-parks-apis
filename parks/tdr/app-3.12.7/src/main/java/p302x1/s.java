package p302x1;

import J0.r;

/* JADX INFO: compiled from: Track.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f60279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f60280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f60281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f60282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f60283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f60284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long[] f60285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f60286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t[] f60287k;

    public s(int i10, int i11, long j10, long j11, long j12, r rVar, int i12, t[] tVarArr, int i13, long[] jArr, long[] jArr2) {
        this.f60277a = i10;
        this.f60278b = i11;
        this.f60279c = j10;
        this.f60280d = j11;
        this.f60281e = j12;
        this.f60282f = rVar;
        this.f60283g = i12;
        this.f60287k = tVarArr;
        this.f60286j = i13;
        this.f60284h = jArr;
        this.f60285i = jArr2;
    }

    public t a(int i10) {
        t[] tVarArr = this.f60287k;
        if (tVarArr == null) {
            return null;
        }
        return tVarArr[i10];
    }
}
