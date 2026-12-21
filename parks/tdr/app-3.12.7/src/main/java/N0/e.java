package N0;

import M0.C1466a;

/* JADX INFO: compiled from: ParsableNalUnitBitArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f8968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8971d;

    public e(byte[] bArr, int i10, int i11) {
        i(bArr, i10, i11);
    }

    private void a() {
        int i10;
        int i11 = this.f8970c;
        C1466a.g(i11 >= 0 && (i11 < (i10 = this.f8969b) || (i11 == i10 && this.f8971d == 0)));
    }

    private int f() {
        int i10 = 0;
        while (!d()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? e(i10) : 0);
    }

    private boolean j(int i10) {
        if (2 > i10 || i10 >= this.f8969b) {
            return false;
        }
        byte[] bArr = this.f8968a;
        return bArr[i10] == 3 && bArr[i10 + (-2)] == 0 && bArr[i10 - 1] == 0;
    }

    public boolean b(int i10) {
        int i11 = this.f8970c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f8971d + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f8969b) {
                break;
            }
            if (j(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f8969b;
        return i13 < i15 || (i13 == i15 && i14 == 0);
    }

    public boolean c() {
        int i10 = this.f8970c;
        int i11 = this.f8971d;
        int i12 = 0;
        while (this.f8970c < this.f8969b && !d()) {
            i12++;
        }
        boolean z10 = this.f8970c == this.f8969b;
        this.f8970c = i10;
        this.f8971d = i11;
        return !z10 && b((i12 * 2) + 1);
    }

    public boolean d() {
        boolean z10 = (this.f8968a[this.f8970c] & (128 >> this.f8971d)) != 0;
        k();
        return z10;
    }

    public int e(int i10) {
        int i11;
        this.f8971d += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f8971d;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f8971d = i14;
            byte[] bArr = this.f8968a;
            int i15 = this.f8970c;
            i12 |= (bArr[i15] & 255) << i14;
            if (!j(i15 + 1)) {
                i13 = 1;
            }
            this.f8970c = i15 + i13;
        }
        byte[] bArr2 = this.f8968a;
        int i16 = this.f8970c;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f8971d = 0;
            this.f8970c = i16 + (j(i16 + 1) ? 2 : 1);
        }
        a();
        return i17;
    }

    public int g() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    public int h() {
        return f();
    }

    public void i(byte[] bArr, int i10, int i11) {
        this.f8968a = bArr;
        this.f8970c = i10;
        this.f8969b = i11;
        this.f8971d = 0;
        a();
    }

    public void k() {
        int i10 = this.f8971d + 1;
        this.f8971d = i10;
        if (i10 == 8) {
            this.f8971d = 0;
            int i11 = this.f8970c;
            this.f8970c = i11 + (j(i11 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int i10) {
        int i11 = this.f8970c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f8970c = i13;
        int i14 = this.f8971d + (i10 - (i12 * 8));
        this.f8971d = i14;
        if (i14 > 7) {
            this.f8970c = i13 + 1;
            this.f8971d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f8970c) {
                a();
                return;
            } else if (j(i11)) {
                this.f8970c++;
                i11 += 2;
            }
        }
    }
}
