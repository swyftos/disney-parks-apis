package androidx.media3.common.audio;

import N0.C0574a;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: Sonic.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f9867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f9868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f9869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f9873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f9874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f9876l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9877m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f9878n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9879o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9880p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9882r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9883s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f9884t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9885u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f9886v;

    public c(int i5, int i6, float f5, float f6, int i7) {
        this.f9865a = i5;
        this.f9866b = i6;
        this.f9867c = f5;
        this.f9868d = f6;
        this.f9869e = i5 / i7;
        this.f9870f = i5 / 400;
        int i8 = i5 / 65;
        this.f9871g = i8;
        int i9 = i8 * 2;
        this.f9872h = i9;
        this.f9873i = new short[i9];
        this.f9874j = new short[i9 * i6];
        this.f9876l = new short[i9 * i6];
        this.f9878n = new short[i9 * i6];
    }

    private void a(float f5, int i5) {
        int i6;
        int i7;
        if (this.f9877m == i5) {
            return;
        }
        int i8 = this.f9865a;
        int i9 = (int) (i8 / f5);
        while (true) {
            if (i9 <= 16384 && i8 <= 16384) {
                break;
            }
            i9 /= 2;
            i8 /= 2;
        }
        o(i5);
        int i10 = 0;
        while (true) {
            int i11 = this.f9879o;
            if (i10 >= i11 - 1) {
                u(i11 - 1);
                return;
            }
            while (true) {
                i6 = this.f9880p;
                int i12 = (i6 + 1) * i9;
                i7 = this.f9881q;
                if (i12 <= i7 * i8) {
                    break;
                }
                this.f9876l = f(this.f9876l, this.f9877m, 1);
                int i13 = 0;
                while (true) {
                    int i14 = this.f9866b;
                    if (i13 < i14) {
                        this.f9876l[(this.f9877m * i14) + i13] = n(this.f9878n, (i14 * i10) + i13, i8, i9);
                        i13++;
                    }
                }
                this.f9881q++;
                this.f9877m++;
            }
            int i15 = i6 + 1;
            this.f9880p = i15;
            if (i15 == i8) {
                this.f9880p = 0;
                C0574a.g(i7 == i9);
                this.f9881q = 0;
            }
            i10++;
        }
    }

    private void b(float f5) {
        int iW;
        int i5 = this.f9875k;
        if (i5 < this.f9872h) {
            return;
        }
        int i6 = 0;
        do {
            if (this.f9882r > 0) {
                iW = c(i6);
            } else {
                int iG = g(this.f9874j, i6);
                iW = ((double) f5) > 1.0d ? iG + w(this.f9874j, i6, f5, iG) : m(this.f9874j, i6, f5, iG);
            }
            i6 += iW;
        } while (this.f9872h + i6 <= i5);
        v(i6);
    }

    private int c(int i5) {
        int iMin = Math.min(this.f9872h, this.f9882r);
        d(this.f9874j, i5, iMin);
        this.f9882r -= iMin;
        return iMin;
    }

    private void d(short[] sArr, int i5, int i6) {
        short[] sArrF = f(this.f9876l, this.f9877m, i6);
        this.f9876l = sArrF;
        int i7 = this.f9866b;
        System.arraycopy(sArr, i5 * i7, sArrF, this.f9877m * i7, i7 * i6);
        this.f9877m += i6;
    }

    private void e(short[] sArr, int i5, int i6) {
        int i7 = this.f9872h / i6;
        int i8 = this.f9866b;
        int i9 = i6 * i8;
        int i10 = i5 * i8;
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                i12 += sArr[(i11 * i9) + i10 + i13];
            }
            this.f9873i[i11] = (short) (i12 / i9);
        }
    }

    private short[] f(short[] sArr, int i5, int i6) {
        int length = sArr.length;
        int i7 = this.f9866b;
        int i8 = length / i7;
        return i5 + i6 <= i8 ? sArr : Arrays.copyOf(sArr, (((i8 * 3) / 2) + i6) * i7);
    }

    private int g(short[] sArr, int i5) {
        int iH;
        int i6 = this.f9865a;
        int i7 = i6 > 4000 ? i6 / 4000 : 1;
        if (this.f9866b == 1 && i7 == 1) {
            iH = h(sArr, i5, this.f9870f, this.f9871g);
        } else {
            e(sArr, i5, i7);
            int iH2 = h(this.f9873i, 0, this.f9870f / i7, this.f9871g / i7);
            if (i7 != 1) {
                int i8 = iH2 * i7;
                int i9 = i7 * 4;
                int i10 = i8 - i9;
                int i11 = i8 + i9;
                int i12 = this.f9870f;
                if (i10 < i12) {
                    i10 = i12;
                }
                int i13 = this.f9871g;
                if (i11 > i13) {
                    i11 = i13;
                }
                if (this.f9866b == 1) {
                    iH = h(sArr, i5, i10, i11);
                } else {
                    e(sArr, i5, 1);
                    iH = h(this.f9873i, 0, i10, i11);
                }
            } else {
                iH = iH2;
            }
        }
        int i14 = q(this.f9885u, this.f9886v) ? this.f9883s : iH;
        this.f9884t = this.f9885u;
        this.f9883s = iH;
        return i14;
    }

    private int h(short[] sArr, int i5, int i6, int i7) {
        int i8 = i5 * this.f9866b;
        int i9 = 255;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        while (i6 <= i7) {
            int iAbs = 0;
            for (int i13 = 0; i13 < i6; i13++) {
                iAbs += Math.abs(sArr[i8 + i13] - sArr[(i8 + i6) + i13]);
            }
            if (iAbs * i11 < i10 * i6) {
                i11 = i6;
                i10 = iAbs;
            }
            if (iAbs * i9 > i12 * i6) {
                i9 = i6;
                i12 = iAbs;
            }
            i6++;
        }
        this.f9885u = i10 / i11;
        this.f9886v = i12 / i9;
        return i11;
    }

    private int m(short[] sArr, int i5, float f5, int i6) {
        int i7;
        if (f5 < 0.5f) {
            i7 = (int) ((i6 * f5) / (1.0f - f5));
        } else {
            this.f9882r = (int) ((i6 * ((2.0f * f5) - 1.0f)) / (1.0f - f5));
            i7 = i6;
        }
        int i8 = i6 + i7;
        short[] sArrF = f(this.f9876l, this.f9877m, i8);
        this.f9876l = sArrF;
        int i9 = this.f9866b;
        System.arraycopy(sArr, i5 * i9, sArrF, this.f9877m * i9, i9 * i6);
        p(i7, this.f9866b, this.f9876l, this.f9877m + i6, sArr, i5 + i6, sArr, i5);
        this.f9877m += i8;
        return i7;
    }

    private short n(short[] sArr, int i5, int i6, int i7) {
        short s5 = sArr[i5];
        short s6 = sArr[i5 + this.f9866b];
        int i8 = this.f9881q * i6;
        int i9 = this.f9880p;
        int i10 = i9 * i7;
        int i11 = (i9 + 1) * i7;
        int i12 = i11 - i8;
        int i13 = i11 - i10;
        return (short) (((s5 * i12) + ((i13 - i12) * s6)) / i13);
    }

    private void o(int i5) {
        int i6 = this.f9877m - i5;
        short[] sArrF = f(this.f9878n, this.f9879o, i6);
        this.f9878n = sArrF;
        short[] sArr = this.f9876l;
        int i7 = this.f9866b;
        System.arraycopy(sArr, i5 * i7, sArrF, this.f9879o * i7, i7 * i6);
        this.f9877m = i5;
        this.f9879o += i6;
    }

    private static void p(int i5, int i6, short[] sArr, int i7, short[] sArr2, int i8, short[] sArr3, int i9) {
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = (i7 * i6) + i10;
            int i12 = (i9 * i6) + i10;
            int i13 = (i8 * i6) + i10;
            for (int i14 = 0; i14 < i5; i14++) {
                sArr[i11] = (short) (((sArr2[i13] * (i5 - i14)) + (sArr3[i12] * i14)) / i5);
                i11 += i6;
                i13 += i6;
                i12 += i6;
            }
        }
    }

    private boolean q(int i5, int i6) {
        return i5 != 0 && this.f9883s != 0 && i6 <= i5 * 3 && i5 * 2 > this.f9884t * 3;
    }

    private void r() {
        int i5 = this.f9877m;
        float f5 = this.f9867c;
        float f6 = this.f9868d;
        float f7 = f5 / f6;
        float f8 = this.f9869e * f6;
        double d5 = f7;
        if (d5 > 1.00001d || d5 < 0.99999d) {
            b(f7);
        } else {
            d(this.f9874j, 0, this.f9875k);
            this.f9875k = 0;
        }
        if (f8 != 1.0f) {
            a(f8, i5);
        }
    }

    private void u(int i5) {
        if (i5 == 0) {
            return;
        }
        short[] sArr = this.f9878n;
        int i6 = this.f9866b;
        System.arraycopy(sArr, i5 * i6, sArr, 0, (this.f9879o - i5) * i6);
        this.f9879o -= i5;
    }

    private void v(int i5) {
        int i6 = this.f9875k - i5;
        short[] sArr = this.f9874j;
        int i7 = this.f9866b;
        System.arraycopy(sArr, i5 * i7, sArr, 0, i7 * i6);
        this.f9875k = i6;
    }

    private int w(short[] sArr, int i5, float f5, int i6) {
        int i7;
        if (f5 >= 2.0f) {
            i7 = (int) (i6 / (f5 - 1.0f));
        } else {
            this.f9882r = (int) ((i6 * (2.0f - f5)) / (f5 - 1.0f));
            i7 = i6;
        }
        short[] sArrF = f(this.f9876l, this.f9877m, i7);
        this.f9876l = sArrF;
        p(i7, this.f9866b, sArrF, this.f9877m, sArr, i5, sArr, i5 + i6);
        this.f9877m += i7;
        return i7;
    }

    public void i() {
        this.f9875k = 0;
        this.f9877m = 0;
        this.f9879o = 0;
        this.f9880p = 0;
        this.f9881q = 0;
        this.f9882r = 0;
        this.f9883s = 0;
        this.f9884t = 0;
        this.f9885u = 0;
        this.f9886v = 0;
    }

    public void j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f9866b, this.f9877m);
        shortBuffer.put(this.f9876l, 0, this.f9866b * iMin);
        int i5 = this.f9877m - iMin;
        this.f9877m = i5;
        short[] sArr = this.f9876l;
        int i6 = this.f9866b;
        System.arraycopy(sArr, iMin * i6, sArr, 0, i5 * i6);
    }

    public int k() {
        return this.f9877m * this.f9866b * 2;
    }

    public int l() {
        return this.f9875k * this.f9866b * 2;
    }

    public void s() {
        int i5;
        int i6 = this.f9875k;
        float f5 = this.f9867c;
        float f6 = this.f9868d;
        int i7 = this.f9877m + ((int) ((((i6 / (f5 / f6)) + this.f9879o) / (this.f9869e * f6)) + 0.5f));
        this.f9874j = f(this.f9874j, i6, (this.f9872h * 2) + i6);
        int i8 = 0;
        while (true) {
            i5 = this.f9872h;
            int i9 = this.f9866b;
            if (i8 >= i5 * 2 * i9) {
                break;
            }
            this.f9874j[(i9 * i6) + i8] = 0;
            i8++;
        }
        this.f9875k += i5 * 2;
        r();
        if (this.f9877m > i7) {
            this.f9877m = i7;
        }
        this.f9875k = 0;
        this.f9882r = 0;
        this.f9879o = 0;
    }

    public void t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i5 = this.f9866b;
        int i6 = iRemaining / i5;
        short[] sArrF = f(this.f9874j, this.f9875k, i6);
        this.f9874j = sArrF;
        shortBuffer.get(sArrF, this.f9875k * this.f9866b, ((i5 * i6) * 2) / 2);
        this.f9875k += i6;
        r();
    }
}
