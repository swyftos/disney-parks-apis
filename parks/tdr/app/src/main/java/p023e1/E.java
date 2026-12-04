package p023e1;

import N0.C0574a;
import N0.G;

/* JADX INFO: compiled from: IndexSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class E implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f16976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f16977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f16979d;

    public E(long[] jArr, long[] jArr2, long j5) {
        C0574a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z4 = length > 0;
        this.f16979d = z4;
        if (!z4 || jArr2[0] <= 0) {
            this.f16976a = jArr;
            this.f16977b = jArr2;
        } else {
            int i5 = length + 1;
            long[] jArr3 = new long[i5];
            this.f16976a = jArr3;
            long[] jArr4 = new long[i5];
            this.f16977b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f16978c = j5;
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        if (!this.f16979d) {
            return new J.a(K.f16999c);
        }
        int iG = G.g(this.f16977b, j5, true, true);
        K k5 = new K(this.f16977b[iG], this.f16976a[iG]);
        if (k5.f17000a == j5 || iG == this.f16977b.length - 1) {
            return new J.a(k5);
        }
        int i5 = iG + 1;
        return new J.a(k5, new K(this.f16977b[i5], this.f16976a[i5]));
    }

    @Override // p023e1.J
    public boolean i() {
        return this.f16979d;
    }

    @Override // p023e1.J
    public long m() {
        return this.f16978c;
    }
}
