package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class ggddgd extends ddgdgd {

    /* JADX INFO: renamed from: b04150415Е041504150415, reason: contains not printable characters */
    public static int f1423b04150415041504150415 = 1;

    /* JADX INFO: renamed from: b0415Е0415041504150415, reason: contains not printable characters */
    public static int f1424b04150415041504150415 = 30;

    /* JADX INFO: renamed from: b0415ЕЕ041504150415, reason: contains not printable characters */
    private static final int f1425b0415041504150415 = 65536;

    /* JADX INFO: renamed from: bЕ04150415041504150415, reason: contains not printable characters */
    public static int f1426b04150415041504150415 = 0;

    /* JADX INFO: renamed from: bЕ0415Е041504150415, reason: contains not printable characters */
    private static final int f1427b0415041504150415 = 63488;

    /* JADX INFO: renamed from: bЕЕ0415041504150415, reason: contains not printable characters */
    public static int f1428b0415041504150415 = 2;

    /* JADX INFO: renamed from: bЕЕЕ041504150415, reason: contains not printable characters */
    private static final int f1429b041504150415 = 2048;

    /* JADX INFO: renamed from: b044D044Dэ044Dэээ, reason: contains not printable characters */
    public static int m1410b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dэ044D044Dэээ, reason: contains not printable characters */
    private static int m1411b044D044D044D(int i, int i2) {
        int i3 = i % i2;
        if (((m1412b044D044D044D() + f1423b04150415041504150415) * m1412b044D044D044D()) % f1428b0415041504150415 != m1414b044D044D()) {
            f1423b04150415041504150415 = m1412b044D044D044D();
        }
        if (i3 < 0) {
            i3 += i2;
            int i4 = f1424b04150415041504150415;
            if ((i4 * (f1423b04150415041504150415 + i4)) % f1428b0415041504150415 != 0) {
                f1424b04150415041504150415 = m1412b044D044D044D();
                f1423b04150415041504150415 = 40;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: bэ044D044D044Dэээ, reason: contains not printable characters */
    public static int m1412b044D044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bэ044Dэ044Dэээ, reason: contains not printable characters */
    public static int m1413b044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044D044Dэээ, reason: contains not printable characters */
    public static int m1414b044D044D() {
        return 0;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo1372b044D044D044D() {
        int iM1412b044D044D044D = m1412b044D044D044D();
        if ((iM1412b044D044D044D * (m1410b044D044D044D() + iM1412b044D044D044D)) % f1428b0415041504150415 == 0) {
            return f1427b0415041504150415;
        }
        f1424b04150415041504150415 = 53;
        f1423b04150415041504150415 = 16;
        return f1427b0415041504150415;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo1373b044D044D(int i) {
        if (i < f1429b041504150415) {
            return false;
        }
        int i2 = f1424b04150415041504150415;
        if ((i2 * (f1423b04150415041504150415 + i2)) % f1428b0415041504150415 != 0) {
            f1424b04150415041504150415 = 12;
            f1426b04150415041504150415 = m1412b044D044D044D();
        }
        if (i < 65536) {
            return true;
        }
        int i3 = f1424b04150415041504150415;
        if (((f1423b04150415041504150415 + i3) * i3) % f1428b0415041504150415 != f1426b04150415041504150415) {
            f1424b04150415041504150415 = m1412b044D044D044D();
            f1426b04150415041504150415 = 94;
        }
        return false;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo1374b044D(int i) {
        int i2 = f1424b04150415041504150415;
        if (((f1423b04150415041504150415 + i2) * i2) % f1428b0415041504150415 != f1426b04150415041504150415) {
            f1424b04150415041504150415 = m1412b044D044D044D();
            f1426b04150415041504150415 = 81;
        }
        return i - 2048;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo1375b044D(int i) {
        int iM1411b044D044D044D = m1411b044D044D044D(i, f1427b0415041504150415) + f1429b041504150415;
        int i2 = f1424b04150415041504150415;
        int i3 = f1423b04150415041504150415;
        int i4 = i2 + i3;
        if ((i2 * (i3 + i2)) % f1428b0415041504150415 != 0) {
            f1424b04150415041504150415 = m1412b044D044D044D();
            f1426b04150415041504150415 = 95;
        }
        if ((i4 * f1424b04150415041504150415) % f1428b0415041504150415 != f1426b04150415041504150415) {
            f1424b04150415041504150415 = 91;
            f1426b04150415041504150415 = 1;
        }
        return iM1411b044D044D044D;
    }
}
