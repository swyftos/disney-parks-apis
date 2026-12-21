package p042d1;

import M0.C1466a;
import M0.G;

/* JADX INFO: compiled from: IndexSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class E implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f32483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f32484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f32486d;

    public E(long[] jArr, long[] jArr2, long j10) {
        C1466a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f32486d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f32483a = jArr;
            this.f32484b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f32483a = jArr3;
            long[] jArr4 = new long[i10];
            this.f32484b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f32485c = j10;
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        if (!this.f32486d) {
            return new J.a(K.f32506c);
        }
        int iG = G.g(this.f32484b, j10, true, true);
        K k10 = new K(this.f32484b[iG], this.f32483a[iG]);
        if (k10.f32507a == j10 || iG == this.f32484b.length - 1) {
            return new J.a(k10);
        }
        int i10 = iG + 1;
        return new J.a(k10, new K(this.f32484b[i10], this.f32483a[i10]));
    }

    @Override // p042d1.J
    public boolean g() {
        return this.f32486d;
    }

    @Override // p042d1.J
    public long m() {
        return this.f32485c;
    }
}
