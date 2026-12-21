package p042d1;

import M0.C1466a;

/* JADX INFO: compiled from: VorbisBitArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f32529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32532d;

    public Q(byte[] bArr) {
        this.f32529a = bArr;
        this.f32530b = bArr.length;
    }

    private void a() {
        int i10;
        int i11 = this.f32531c;
        C1466a.g(i11 >= 0 && (i11 < (i10 = this.f32530b) || (i11 == i10 && this.f32532d == 0)));
    }

    public int b() {
        return (this.f32531c * 8) + this.f32532d;
    }

    public boolean c() {
        boolean z10 = (((this.f32529a[this.f32531c] & 255) >> this.f32532d) & 1) == 1;
        e(1);
        return z10;
    }

    public int d(int i10) {
        int i11 = this.f32531c;
        int iMin = Math.min(i10, 8 - this.f32532d);
        int i12 = i11 + 1;
        int i13 = ((this.f32529a[i11] & 255) >> this.f32532d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f32529a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        e(i10);
        return i14;
    }

    public void e(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f32531c + i11;
        this.f32531c = i12;
        int i13 = this.f32532d + (i10 - (i11 * 8));
        this.f32532d = i13;
        if (i13 > 7) {
            this.f32531c = i12 + 1;
            this.f32532d = i13 - 8;
        }
        a();
    }
}
