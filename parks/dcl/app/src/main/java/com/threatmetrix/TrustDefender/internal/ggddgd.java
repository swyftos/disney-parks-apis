package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class ggddgd extends ddgdgd {

    /* JADX INFO: renamed from: b04150415Е041504150415, reason: contains not printable characters */
    public static int f1464b04150415041504150415 = 1;

    /* JADX INFO: renamed from: b0415Е0415041504150415, reason: contains not printable characters */
    public static int f1465b04150415041504150415 = 30;

    /* JADX INFO: renamed from: b0415ЕЕ041504150415, reason: contains not printable characters */
    private static final int f1466b0415041504150415 = 65536;

    /* JADX INFO: renamed from: bЕ04150415041504150415, reason: contains not printable characters */
    public static int f1467b04150415041504150415 = 0;

    /* JADX INFO: renamed from: bЕ0415Е041504150415, reason: contains not printable characters */
    private static final int f1468b0415041504150415 = 63488;

    /* JADX INFO: renamed from: bЕЕ0415041504150415, reason: contains not printable characters */
    public static int f1469b0415041504150415 = 2;

    /* JADX INFO: renamed from: bЕЕЕ041504150415, reason: contains not printable characters */
    private static final int f1470b041504150415 = 2048;

    /* JADX INFO: renamed from: b044D044Dэ044Dэээ, reason: contains not printable characters */
    public static int m6251b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dэ044D044Dэээ, reason: contains not printable characters */
    private static int m6252b044D044D044D(int i, int i2) {
        int i3 = i % i2;
        if (((m6253b044D044D044D() + f1464b04150415041504150415) * m6253b044D044D044D()) % f1469b0415041504150415 != m6255b044D044D()) {
            f1464b04150415041504150415 = m6253b044D044D044D();
        }
        if (i3 < 0) {
            i3 += i2;
            int i4 = f1465b04150415041504150415;
            if ((i4 * (f1464b04150415041504150415 + i4)) % f1469b0415041504150415 != 0) {
                f1465b04150415041504150415 = m6253b044D044D044D();
                f1464b04150415041504150415 = 40;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: bэ044D044D044Dэээ, reason: contains not printable characters */
    public static int m6253b044D044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bэ044Dэ044Dэээ, reason: contains not printable characters */
    public static int m6254b044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044D044Dэээ, reason: contains not printable characters */
    public static int m6255b044D044D() {
        return 0;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo6213b044D044D044D() {
        int iM6253b044D044D044D = m6253b044D044D044D();
        if ((iM6253b044D044D044D * (m6251b044D044D044D() + iM6253b044D044D044D)) % f1469b0415041504150415 == 0) {
            return f1468b0415041504150415;
        }
        f1465b04150415041504150415 = 53;
        f1464b04150415041504150415 = 16;
        return f1468b0415041504150415;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo6214b044D044D(int i) {
        if (i < 2048) {
            return false;
        }
        int i2 = f1465b04150415041504150415;
        if ((i2 * (f1464b04150415041504150415 + i2)) % f1469b0415041504150415 != 0) {
            f1465b04150415041504150415 = 12;
            f1467b04150415041504150415 = m6253b044D044D044D();
        }
        if (i < 65536) {
            return true;
        }
        int i3 = f1465b04150415041504150415;
        if (((f1464b04150415041504150415 + i3) * i3) % f1469b0415041504150415 != f1467b04150415041504150415) {
            f1465b04150415041504150415 = m6253b044D044D044D();
            f1467b04150415041504150415 = 94;
        }
        return false;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo6215b044D(int i) {
        int i2 = f1465b04150415041504150415;
        if (((f1464b04150415041504150415 + i2) * i2) % f1469b0415041504150415 != f1467b04150415041504150415) {
            f1465b04150415041504150415 = m6253b044D044D044D();
            f1467b04150415041504150415 = 81;
        }
        return i - 2048;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo6216b044D(int i) {
        int iM6252b044D044D044D = m6252b044D044D044D(i, f1468b0415041504150415) + 2048;
        int i2 = f1465b04150415041504150415;
        int i3 = f1464b04150415041504150415;
        int i4 = i2 + i3;
        if ((i2 * (i3 + i2)) % f1469b0415041504150415 != 0) {
            f1465b04150415041504150415 = m6253b044D044D044D();
            f1467b04150415041504150415 = 95;
        }
        if ((i4 * f1465b04150415041504150415) % f1469b0415041504150415 != f1467b04150415041504150415) {
            f1465b04150415041504150415 = 91;
            f1467b04150415041504150415 = 1;
        }
        return iM6252b044D044D044D;
    }
}
