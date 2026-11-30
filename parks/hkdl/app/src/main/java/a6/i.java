package a6;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f718d;

    public i(byte[] bArr, int i6, int i7) {
        j(bArr, i6, i7);
    }

    private void a() {
        int i6;
        int i7 = this.f717c;
        p.y(i7 >= 0 && (i7 < (i6 = this.f716b) || (i7 == i6 && this.f718d == 0)));
    }

    private int g() {
        int i6 = 0;
        while (!e()) {
            i6++;
        }
        return ((1 << i6) - 1) + (i6 > 0 ? f(i6) : 0);
    }

    private boolean k(int i6) {
        if (2 > i6 || i6 >= this.f716b) {
            return false;
        }
        byte[] bArr = this.f715a;
        return bArr[i6] == 3 && bArr[i6 + (-2)] == 0 && bArr[i6 - 1] == 0;
    }

    public void b() {
        int i6 = this.f718d;
        if (i6 > 0) {
            m(8 - i6);
        }
    }

    public boolean c(int i6) {
        int i7 = this.f717c;
        int i8 = i6 / 8;
        int i9 = i7 + i8;
        int i10 = (this.f718d + i6) - (i8 * 8);
        if (i10 > 7) {
            i9++;
            i10 -= 8;
        }
        while (true) {
            i7++;
            if (i7 > i9 || i9 >= this.f716b) {
                break;
            }
            if (k(i7)) {
                i9++;
                i7 += 2;
            }
        }
        int i11 = this.f716b;
        return i9 < i11 || (i9 == i11 && i10 == 0);
    }

    public boolean d() {
        int i6 = this.f717c;
        int i7 = this.f718d;
        int i8 = 0;
        while (this.f717c < this.f716b && !e()) {
            i8++;
        }
        boolean z6 = this.f717c == this.f716b;
        this.f717c = i6;
        this.f718d = i7;
        return !z6 && c((i8 * 2) + 1);
    }

    public boolean e() {
        boolean z6 = (this.f715a[this.f717c] & (128 >> this.f718d)) != 0;
        l();
        return z6;
    }

    public int f(int i6) {
        int i7;
        this.f718d += i6;
        int i8 = 0;
        while (true) {
            i7 = this.f718d;
            int i9 = 2;
            if (i7 <= 8) {
                break;
            }
            int i10 = i7 - 8;
            this.f718d = i10;
            byte[] bArr = this.f715a;
            int i11 = this.f717c;
            i8 |= (bArr[i11] & 255) << i10;
            if (!k(i11 + 1)) {
                i9 = 1;
            }
            this.f717c = i11 + i9;
        }
        byte[] bArr2 = this.f715a;
        int i12 = this.f717c;
        int i13 = ((-1) >>> (32 - i6)) & (i8 | ((bArr2[i12] & 255) >> (8 - i7)));
        if (i7 == 8) {
            this.f718d = 0;
            this.f717c = i12 + (k(i12 + 1) ? 2 : 1);
        }
        a();
        return i13;
    }

    public int h() {
        int iG = g();
        return (iG % 2 == 0 ? -1 : 1) * ((iG + 1) / 2);
    }

    public int i() {
        return g();
    }

    public void j(byte[] bArr, int i6, int i7) {
        this.f715a = bArr;
        this.f717c = i6;
        this.f716b = i7;
        this.f718d = 0;
        a();
    }

    public void l() {
        int i6 = this.f718d + 1;
        this.f718d = i6;
        if (i6 == 8) {
            this.f718d = 0;
            int i7 = this.f717c;
            this.f717c = i7 + (k(i7 + 1) ? 2 : 1);
        }
        a();
    }

    public void m(int i6) {
        int i7 = this.f717c;
        int i8 = i6 / 8;
        int i9 = i7 + i8;
        this.f717c = i9;
        int i10 = this.f718d + (i6 - (i8 * 8));
        this.f718d = i10;
        if (i10 > 7) {
            this.f717c = i9 + 1;
            this.f718d = i10 - 8;
        }
        while (true) {
            i7++;
            if (i7 > this.f717c) {
                a();
                return;
            } else if (k(i7)) {
                this.f717c++;
                i7 += 2;
            }
        }
    }
}
