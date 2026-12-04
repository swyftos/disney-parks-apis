package O0;

import N0.C0574a;

/* JADX INFO: compiled from: ParsableNalUnitBitArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f3330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3333d;

    public e(byte[] bArr, int i5, int i6) {
        i(bArr, i5, i6);
    }

    private void a() {
        int i5;
        int i6 = this.f3332c;
        C0574a.g(i6 >= 0 && (i6 < (i5 = this.f3331b) || (i6 == i5 && this.f3333d == 0)));
    }

    private int f() {
        int i5 = 0;
        while (!d()) {
            i5++;
        }
        return ((1 << i5) - 1) + (i5 > 0 ? e(i5) : 0);
    }

    private boolean j(int i5) {
        if (2 > i5 || i5 >= this.f3331b) {
            return false;
        }
        byte[] bArr = this.f3330a;
        return bArr[i5] == 3 && bArr[i5 + (-2)] == 0 && bArr[i5 - 1] == 0;
    }

    public boolean b(int i5) {
        int i6 = this.f3332c;
        int i7 = i5 / 8;
        int i8 = i6 + i7;
        int i9 = (this.f3333d + i5) - (i7 * 8);
        if (i9 > 7) {
            i8++;
            i9 -= 8;
        }
        while (true) {
            i6++;
            if (i6 > i8 || i8 >= this.f3331b) {
                break;
            }
            if (j(i6)) {
                i8++;
                i6 += 2;
            }
        }
        int i10 = this.f3331b;
        return i8 < i10 || (i8 == i10 && i9 == 0);
    }

    public boolean c() {
        int i5 = this.f3332c;
        int i6 = this.f3333d;
        int i7 = 0;
        while (this.f3332c < this.f3331b && !d()) {
            i7++;
        }
        boolean z4 = this.f3332c == this.f3331b;
        this.f3332c = i5;
        this.f3333d = i6;
        return !z4 && b((i7 * 2) + 1);
    }

    public boolean d() {
        boolean z4 = (this.f3330a[this.f3332c] & (128 >> this.f3333d)) != 0;
        k();
        return z4;
    }

    public int e(int i5) {
        int i6;
        this.f3333d += i5;
        int i7 = 0;
        while (true) {
            i6 = this.f3333d;
            int i8 = 2;
            if (i6 <= 8) {
                break;
            }
            int i9 = i6 - 8;
            this.f3333d = i9;
            byte[] bArr = this.f3330a;
            int i10 = this.f3332c;
            i7 |= (bArr[i10] & 255) << i9;
            if (!j(i10 + 1)) {
                i8 = 1;
            }
            this.f3332c = i10 + i8;
        }
        byte[] bArr2 = this.f3330a;
        int i11 = this.f3332c;
        int i12 = ((-1) >>> (32 - i5)) & (i7 | ((bArr2[i11] & 255) >> (8 - i6)));
        if (i6 == 8) {
            this.f3333d = 0;
            this.f3332c = i11 + (j(i11 + 1) ? 2 : 1);
        }
        a();
        return i12;
    }

    public int g() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    public int h() {
        return f();
    }

    public void i(byte[] bArr, int i5, int i6) {
        this.f3330a = bArr;
        this.f3332c = i5;
        this.f3331b = i6;
        this.f3333d = 0;
        a();
    }

    public void k() {
        int i5 = this.f3333d + 1;
        this.f3333d = i5;
        if (i5 == 8) {
            this.f3333d = 0;
            int i6 = this.f3332c;
            this.f3332c = i6 + (j(i6 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int i5) {
        int i6 = this.f3332c;
        int i7 = i5 / 8;
        int i8 = i6 + i7;
        this.f3332c = i8;
        int i9 = this.f3333d + (i5 - (i7 * 8));
        this.f3333d = i9;
        if (i9 > 7) {
            this.f3332c = i8 + 1;
            this.f3333d = i9 - 8;
        }
        while (true) {
            i6++;
            if (i6 > this.f3332c) {
                a();
                return;
            } else if (j(i6)) {
                this.f3332c++;
                i6 += 2;
            }
        }
    }
}
