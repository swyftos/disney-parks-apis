package O0;

import K0.C0401h;
import N0.C0574a;
import N0.m;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3286a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f3287b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f3288c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f3289d = new int[10];

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3294e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3295f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3296g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[] f3297h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f3298i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f3299j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f3300k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f3301l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final float f3302m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f3303n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f3304o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f3305p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f3306q;

        public a(int i5, boolean z4, int i6, int i7, int i8, int i9, int i10, int[] iArr, int i11, int i12, int i13, int i14, float f5, int i15, int i16, int i17, int i18) {
            this.f3290a = i5;
            this.f3291b = z4;
            this.f3292c = i6;
            this.f3293d = i7;
            this.f3294e = i8;
            this.f3295f = i9;
            this.f3296g = i10;
            this.f3297h = iArr;
            this.f3298i = i11;
            this.f3299j = i12;
            this.f3300k = i13;
            this.f3301l = i14;
            this.f3302m = f5;
            this.f3303n = i15;
            this.f3304o = i16;
            this.f3305p = i17;
            this.f3306q = i18;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f3309c;

        public b(int i5, int i6, boolean z4) {
            this.f3307a = i5;
            this.f3308b = i6;
            this.f3309c = z4;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3314e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3315f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3316g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f3317h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f3318i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f3319j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f3320k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f3321l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f3322m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f3323n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f3324o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f3325p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f3326q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f3327r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f3328s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f3329t;

        public c(int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f5, int i12, int i13, boolean z4, boolean z5, int i14, int i15, int i16, boolean z6, int i17, int i18, int i19, int i20) {
            this.f3310a = i5;
            this.f3311b = i6;
            this.f3312c = i7;
            this.f3313d = i8;
            this.f3314e = i9;
            this.f3315f = i10;
            this.f3316g = i11;
            this.f3317h = f5;
            this.f3318i = i12;
            this.f3319j = i13;
            this.f3320k = z4;
            this.f3321l = z5;
            this.f3322m = i14;
            this.f3323n = i15;
            this.f3324o = i16;
            this.f3325p = z6;
            this.f3326q = i17;
            this.f3327r = i18;
            this.f3328s = i19;
            this.f3329t = i20;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = i5 + 1;
            if (i7 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i8 = byteBuffer.get(i5) & 255;
            if (i6 == 3) {
                if (i8 == 1 && (byteBuffer.get(i7) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i5 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i8 == 0) {
                i6++;
            }
            if (i8 != 0) {
                i6 = 0;
            }
            i5 = i7;
        }
    }

    public static int c(byte[] bArr, int i5, int i6, boolean[] zArr) {
        int i7 = i6 - i5;
        C0574a.g(i7 >= 0);
        if (i7 == 0) {
            return i6;
        }
        if (zArr[0]) {
            a(zArr);
            return i5 - 3;
        }
        if (i7 > 1 && zArr[1] && bArr[i5] == 1) {
            a(zArr);
            return i5 - 2;
        }
        if (i7 > 2 && zArr[2] && bArr[i5] == 0 && bArr[i5 + 1] == 1) {
            a(zArr);
            return i5 - 1;
        }
        int i8 = i6 - 1;
        int i9 = i5 + 2;
        while (i9 < i8) {
            byte b5 = bArr[i9];
            if ((b5 & 254) == 0) {
                int i10 = i9 - 2;
                if (bArr[i10] == 0 && bArr[i9 - 1] == 0 && b5 == 1) {
                    a(zArr);
                    return i10;
                }
                i9 -= 2;
            }
            i9 += 3;
        }
        zArr[0] = i7 <= 2 ? !(i7 != 2 ? !(zArr[1] && bArr[i8] == 1) : !(zArr[2] && bArr[i6 + (-2)] == 0 && bArr[i8] == 1)) : bArr[i6 + (-3)] == 0 && bArr[i6 + (-2)] == 0 && bArr[i8] == 1;
        zArr[1] = i7 <= 1 ? zArr[2] && bArr[i8] == 0 : bArr[i6 + (-2)] == 0 && bArr[i8] == 0;
        zArr[2] = bArr[i8] == 0;
        return i6;
    }

    private static int d(byte[] bArr, int i5, int i6) {
        while (i5 < i6 - 2) {
            if (bArr[i5] == 0 && bArr[i5 + 1] == 0 && bArr[i5 + 2] == 3) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static int e(byte[] bArr, int i5) {
        return (bArr[i5 + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i5) {
        return bArr[i5 + 3] & 31;
    }

    public static boolean g(String str, byte b5) {
        return ("video/avc".equals(str) && (b5 & 31) == 6) || ("video/hevc".equals(str) && ((b5 & 126) >> 1) == 39);
    }

    public static a h(byte[] bArr, int i5, int i6) {
        return i(bArr, i5 + 2, i6);
    }

    public static a i(byte[] bArr, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int iK;
        int i11;
        e eVar = new e(bArr, i5, i6);
        eVar.l(4);
        int iE = eVar.e(3);
        eVar.k();
        int iE2 = eVar.e(2);
        boolean zD = eVar.d();
        int iE3 = eVar.e(5);
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            if (eVar.d()) {
                i12 |= 1 << i13;
            }
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = eVar.e(8);
        }
        int iE4 = eVar.e(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iE; i16++) {
            if (eVar.d()) {
                i15 += 89;
            }
            if (eVar.d()) {
                i15 += 8;
            }
        }
        eVar.l(i15);
        if (iE > 0) {
            eVar.l((8 - iE) * 2);
        }
        int iH = eVar.h();
        int iH2 = eVar.h();
        if (iH2 == 3) {
            eVar.k();
        }
        int iH3 = eVar.h();
        int iH4 = eVar.h();
        if (eVar.d()) {
            int iH5 = eVar.h();
            int iH6 = eVar.h();
            int iH7 = eVar.h();
            int iH8 = eVar.h();
            iH3 -= ((iH2 == 1 || iH2 == 2) ? 2 : 1) * (iH5 + iH6);
            iH4 -= (iH2 == 1 ? 2 : 1) * (iH7 + iH8);
        }
        int iH9 = eVar.h();
        int iH10 = eVar.h();
        int iH11 = eVar.h();
        int iJ = -1;
        int iMax = -1;
        for (int i17 = eVar.d() ? 0 : iE; i17 <= iE; i17++) {
            eVar.h();
            iMax = Math.max(eVar.h(), iMax);
            eVar.h();
        }
        eVar.h();
        eVar.h();
        eVar.h();
        eVar.h();
        eVar.h();
        eVar.h();
        if (eVar.d() && eVar.d()) {
            n(eVar);
        }
        eVar.l(2);
        if (eVar.d()) {
            eVar.l(8);
            eVar.h();
            eVar.h();
            eVar.k();
        }
        q(eVar);
        if (eVar.d()) {
            int iH12 = eVar.h();
            for (int i18 = 0; i18 < iH12; i18++) {
                eVar.l(iH11 + 5);
            }
        }
        eVar.l(2);
        float f5 = 1.0f;
        if (eVar.d()) {
            if (eVar.d()) {
                int iE5 = eVar.e(8);
                if (iE5 == 255) {
                    int iE6 = eVar.e(16);
                    int iE7 = eVar.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f5 = iE6 / iE7;
                    }
                } else {
                    float[] fArr = f3287b;
                    if (iE5 < fArr.length) {
                        f5 = fArr[iE5];
                    } else {
                        m.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE5);
                    }
                }
            }
            if (eVar.d()) {
                eVar.k();
            }
            if (eVar.d()) {
                eVar.l(3);
                i11 = eVar.d() ? 1 : 2;
                if (eVar.d()) {
                    int iE8 = eVar.e(8);
                    int iE9 = eVar.e(8);
                    eVar.l(8);
                    iJ = C0401h.j(iE8);
                    iK = C0401h.k(iE9);
                } else {
                    iK = -1;
                }
            } else {
                iK = -1;
                i11 = -1;
            }
            if (eVar.d()) {
                eVar.h();
                eVar.h();
            }
            eVar.k();
            if (eVar.d()) {
                iH4 *= 2;
            }
            i10 = iK;
            i9 = i11;
            i7 = iH4;
            i8 = iJ;
        } else {
            i7 = iH4;
            i8 = -1;
            i9 = -1;
            i10 = -1;
        }
        return new a(iE2, zD, iE3, i12, iH2, iH9, iH10, iArr, iE4, iH, iH3, i7, f5, iMax, i8, i9, i10);
    }

    public static b j(byte[] bArr, int i5, int i6) {
        return k(bArr, i5 + 1, i6);
    }

    public static b k(byte[] bArr, int i5, int i6) {
        e eVar = new e(bArr, i5, i6);
        int iH = eVar.h();
        int iH2 = eVar.h();
        eVar.k();
        return new b(iH, iH2, eVar.d());
    }

    public static c l(byte[] bArr, int i5, int i6) {
        return m(bArr, i5 + 1, i6);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203  */
    /* JADX WARN: Code duplicated, block: B:122:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    public static c m(byte[] bArr, int i5, int i6) {
        int iH;
        boolean zD;
        int iH2;
        int i7;
        int i8;
        boolean z4;
        int iH3;
        int i9;
        float f5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean zD2;
        boolean zD3;
        int i16;
        int i17;
        e eVar = new e(bArr, i5, i6);
        int iE = eVar.e(8);
        int iE2 = eVar.e(8);
        int iE3 = eVar.e(8);
        int iH4 = eVar.h();
        if (iE == 100 || iE == 110 || iE == 122 || iE == 244 || iE == 44 || iE == 83 || iE == 86 || iE == 118 || iE == 128 || iE == 138) {
            iH = eVar.h();
            zD = iH == 3 ? eVar.d() : false;
            iH2 = eVar.h();
            int iH5 = eVar.h();
            eVar.k();
            if (eVar.d()) {
                int i18 = iH != 3 ? 8 : 12;
                i7 = 16;
                int i19 = 0;
                while (i19 < i18) {
                    if (eVar.d()) {
                        p(eVar, i19 < 6 ? 16 : 64);
                    }
                    i19++;
                }
            } else {
                i7 = 16;
            }
            i8 = iH5;
        } else {
            iH = 1;
            i7 = 16;
            i8 = 0;
            zD = false;
            iH2 = 0;
        }
        int iH6 = eVar.h() + 4;
        int iH7 = eVar.h();
        if (iH7 == 0) {
            iH3 = eVar.h() + 4;
            iE = iE;
            iH7 = iH7;
            z4 = false;
        } else {
            if (iH7 == 1) {
                boolean zD4 = eVar.d();
                eVar.g();
                eVar.g();
                long jH = eVar.h();
                for (int i20 = 0; i20 < jH; i20++) {
                    eVar.h();
                }
                z4 = zD4;
            } else {
                z4 = false;
            }
            iH3 = 0;
        }
        int iH8 = eVar.h();
        eVar.k();
        int iH9 = eVar.h() + 1;
        int iH10 = eVar.h() + 1;
        boolean zD5 = eVar.d();
        int i21 = (2 - (zD5 ? 1 : 0)) * iH10;
        if (!zD5) {
            eVar.k();
        }
        eVar.k();
        int i22 = iH9 * 16;
        int i23 = i21 * 16;
        if (eVar.d()) {
            int iH11 = eVar.h();
            int iH12 = eVar.h();
            int iH13 = eVar.h();
            int iH14 = eVar.h();
            if (iH == 0) {
                i17 = 2 - (zD5 ? 1 : 0);
                i16 = 1;
            } else {
                i16 = iH == 3 ? 1 : 2;
                i17 = (iH == 1 ? 2 : 1) * (2 - (zD5 ? 1 : 0));
            }
            i22 -= (iH11 + iH12) * i16;
            i23 -= (iH13 + iH14) * i17;
        }
        int i24 = i22;
        int i25 = iE;
        int iH15 = ((i25 == 44 || i25 == 86 || i25 == 100 || i25 == 110 || i25 == 122 || i25 == 244) && (iE2 & 16) != 0) ? 0 : i7;
        float f6 = 1.0f;
        if (eVar.d()) {
            if (eVar.d()) {
                int iE4 = eVar.e(8);
                if (iE4 == 255) {
                    int i26 = i7;
                    int iE5 = eVar.e(i26);
                    int iE6 = eVar.e(i26);
                    if (iE5 != 0 && iE6 != 0) {
                        f6 = iE5 / iE6;
                    }
                } else {
                    float[] fArr = f3287b;
                    if (iE4 < fArr.length) {
                        f6 = fArr[iE4];
                    } else {
                        m.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE4);
                    }
                }
            }
            if (eVar.d()) {
                eVar.k();
            }
            if (eVar.d()) {
                eVar.l(3);
                i14 = eVar.d() ? 1 : 2;
                if (eVar.d()) {
                    int iE7 = eVar.e(8);
                    int iE8 = eVar.e(8);
                    eVar.l(8);
                    int iJ = C0401h.j(iE7);
                    int iK = C0401h.k(iE8);
                    i15 = iJ;
                    i13 = iK;
                } else {
                    i13 = -1;
                }
                if (eVar.d()) {
                    eVar.h();
                    eVar.h();
                }
                if (eVar.d()) {
                    eVar.l(65);
                }
                zD2 = eVar.d();
                if (zD2) {
                    o(eVar);
                }
                zD3 = eVar.d();
                if (zD3) {
                    o(eVar);
                }
                if (zD2 || zD3) {
                    eVar.k();
                }
                eVar.k();
                if (eVar.d()) {
                    eVar.k();
                    eVar.h();
                    eVar.h();
                    eVar.h();
                    eVar.h();
                    iH15 = eVar.h();
                    eVar.h();
                }
                i12 = i13;
                i11 = i14;
                i9 = iH15;
                f5 = f6;
                i10 = i15;
            } else {
                i13 = -1;
                i14 = -1;
            }
            i15 = -1;
            if (eVar.d()) {
                eVar.h();
                eVar.h();
            }
            if (eVar.d()) {
                eVar.l(65);
            }
            zD2 = eVar.d();
            if (zD2) {
                o(eVar);
            }
            zD3 = eVar.d();
            if (zD3) {
                o(eVar);
            }
            if (zD2) {
                eVar.k();
            } else {
                eVar.k();
            }
            eVar.k();
            if (eVar.d()) {
                eVar.k();
                eVar.h();
                eVar.h();
                eVar.h();
                eVar.h();
                iH15 = eVar.h();
                eVar.h();
            }
            i12 = i13;
            i11 = i14;
            i9 = iH15;
            f5 = f6;
            i10 = i15;
        } else {
            i9 = iH15;
            f5 = 1.0f;
            i10 = -1;
            i11 = -1;
            i12 = -1;
        }
        return new c(i25, iE2, iE3, iH4, iH8, i24, i23, f5, iH2, i8, zD, zD5, iH6, iH7, iH3, z4, i10, i11, i12, i9);
    }

    private static void n(e eVar) {
        for (int i5 = 0; i5 < 4; i5++) {
            int i6 = 0;
            while (i6 < 6) {
                int i7 = 1;
                if (eVar.d()) {
                    int iMin = Math.min(64, 1 << ((i5 << 1) + 4));
                    if (i5 > 1) {
                        eVar.g();
                    }
                    for (int i8 = 0; i8 < iMin; i8++) {
                        eVar.g();
                    }
                } else {
                    eVar.h();
                }
                if (i5 == 3) {
                    i7 = 3;
                }
                i6 += i7;
            }
        }
    }

    private static void o(e eVar) {
        int iH = eVar.h() + 1;
        eVar.l(8);
        for (int i5 = 0; i5 < iH; i5++) {
            eVar.h();
            eVar.h();
            eVar.k();
        }
        eVar.l(20);
    }

    private static void p(e eVar, int i5) {
        int iG = 8;
        int i6 = 8;
        for (int i7 = 0; i7 < i5; i7++) {
            if (iG != 0) {
                iG = ((eVar.g() + i6) + 256) % 256;
            }
            if (iG != 0) {
                i6 = iG;
            }
        }
    }

    private static void q(e eVar) {
        int iH = eVar.h();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i5 = -1;
        int i6 = -1;
        for (int i7 = 0; i7 < iH; i7++) {
            if (i7 == 0 || !eVar.d()) {
                int iH2 = eVar.h();
                int iH3 = eVar.h();
                int[] iArr2 = new int[iH2];
                int i8 = 0;
                while (i8 < iH2) {
                    iArr2[i8] = (i8 > 0 ? iArr2[i8 - 1] : 0) - (eVar.h() + 1);
                    eVar.k();
                    i8++;
                }
                int[] iArr3 = new int[iH3];
                int i9 = 0;
                while (i9 < iH3) {
                    iArr3[i9] = (i9 > 0 ? iArr3[i9 - 1] : 0) + eVar.h() + 1;
                    eVar.k();
                    i9++;
                }
                i5 = iH2;
                iArr = iArr2;
                i6 = iH3;
                iArrCopyOf = iArr3;
            } else {
                int i10 = i5 + i6;
                int iH4 = (1 - ((eVar.d() ? 1 : 0) * 2)) * (eVar.h() + 1);
                int i11 = i10 + 1;
                boolean[] zArr = new boolean[i11];
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (eVar.d()) {
                        zArr[i12] = true;
                    } else {
                        zArr[i12] = eVar.d();
                    }
                }
                int[] iArr4 = new int[i11];
                int[] iArr5 = new int[i11];
                int i13 = 0;
                for (int i14 = i6 - 1; i14 >= 0; i14--) {
                    int i15 = iArrCopyOf[i14] + iH4;
                    if (i15 < 0 && zArr[i5 + i14]) {
                        iArr4[i13] = i15;
                        i13++;
                    }
                }
                if (iH4 < 0 && zArr[i10]) {
                    iArr4[i13] = iH4;
                    i13++;
                }
                for (int i16 = 0; i16 < i5; i16++) {
                    int i17 = iArr[i16] + iH4;
                    if (i17 < 0 && zArr[i16]) {
                        iArr4[i13] = i17;
                        i13++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i13);
                int i18 = 0;
                for (int i19 = i5 - 1; i19 >= 0; i19--) {
                    int i20 = iArr[i19] + iH4;
                    if (i20 > 0 && zArr[i19]) {
                        iArr5[i18] = i20;
                        i18++;
                    }
                }
                if (iH4 > 0 && zArr[i10]) {
                    iArr5[i18] = iH4;
                    i18++;
                }
                for (int i21 = 0; i21 < i6; i21++) {
                    int i22 = iArrCopyOf[i21] + iH4;
                    if (i22 > 0 && zArr[i5 + i21]) {
                        iArr5[i18] = i22;
                        i18++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i18);
                iArr = iArrCopyOf2;
                i5 = i13;
                i6 = i18;
            }
        }
    }

    public static int r(byte[] bArr, int i5) {
        int i6;
        synchronized (f3288c) {
            int iD = 0;
            int i7 = 0;
            while (iD < i5) {
                try {
                    iD = d(bArr, iD, i5);
                    if (iD < i5) {
                        int[] iArr = f3289d;
                        if (iArr.length <= i7) {
                            f3289d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f3289d[i7] = iD;
                        iD += 3;
                        i7++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i6 = i5 - i7;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                int i11 = f3289d[i10] - i9;
                System.arraycopy(bArr, i9, bArr, i8, i11);
                int i12 = i8 + i11;
                int i13 = i12 + 1;
                bArr[i12] = 0;
                i8 = i12 + 2;
                bArr[i13] = 0;
                i9 += i11 + 3;
            }
            System.arraycopy(bArr, i9, bArr, i8, i6 - i8);
        }
        return i6;
    }
}
