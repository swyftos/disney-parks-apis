package p023e1;

import N0.C0574a;

/* JADX INFO: compiled from: VorbisBitArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f17022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17025d;

    public Q(byte[] bArr) {
        this.f17022a = bArr;
        this.f17023b = bArr.length;
    }

    private void a() {
        int i5;
        int i6 = this.f17024c;
        C0574a.g(i6 >= 0 && (i6 < (i5 = this.f17023b) || (i6 == i5 && this.f17025d == 0)));
    }

    public int b() {
        return (this.f17024c * 8) + this.f17025d;
    }

    public boolean c() {
        boolean z4 = (((this.f17022a[this.f17024c] & 255) >> this.f17025d) & 1) == 1;
        e(1);
        return z4;
    }

    public int d(int i5) {
        int i6 = this.f17024c;
        int iMin = Math.min(i5, 8 - this.f17025d);
        int i7 = i6 + 1;
        int i8 = ((this.f17022a[i6] & 255) >> this.f17025d) & (255 >> (8 - iMin));
        while (iMin < i5) {
            i8 |= (this.f17022a[i7] & 255) << iMin;
            iMin += 8;
            i7++;
        }
        int i9 = i8 & ((-1) >>> (32 - i5));
        e(i5);
        return i9;
    }

    public void e(int i5) {
        int i6 = i5 / 8;
        int i7 = this.f17024c + i6;
        this.f17024c = i7;
        int i8 = this.f17025d + (i5 - (i6 * 8));
        this.f17025d = i8;
        if (i8 > 7) {
            this.f17024c = i7 + 1;
            this.f17025d = i8 - 8;
        }
        a();
    }
}
