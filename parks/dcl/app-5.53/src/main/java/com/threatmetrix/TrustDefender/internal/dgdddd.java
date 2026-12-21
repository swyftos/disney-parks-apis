package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class dgdddd extends ddgdgd {

    /* JADX INFO: renamed from: b0438043804380438ии, reason: contains not printable characters */
    public static int f1354b0438043804380438 = 89;

    /* JADX INFO: renamed from: b04380438и0438ии, reason: contains not printable characters */
    private static final int f1355b043804380438 = 127;

    /* JADX INFO: renamed from: b0438и04380438ии, reason: contains not printable characters */
    private static final int f1356b043804380438 = 1921;

    /* JADX INFO: renamed from: b0438иии0438и, reason: contains not printable characters */
    public static int f1357b04380438 = 1;

    /* JADX INFO: renamed from: bи043804380438ии, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1358b043804380438;

    /* JADX INFO: renamed from: bи0438ии0438и, reason: contains not printable characters */
    public static int f1359b04380438 = 2;

    /* JADX INFO: renamed from: bии04380438ии, reason: contains not printable characters */
    private static final int f1360b04380438 = 2048;

    /* JADX INFO: renamed from: bииии0438и, reason: contains not printable characters */
    public static int f1361b0438;

    static {
        int i = f1354b0438043804380438;
        int i2 = f1357b04380438;
        int i3 = f1359b04380438;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1361b0438;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1354b0438043804380438 = 49;
                f1361b0438 = m1376b044D044D044D044D();
            }
            f1354b0438043804380438 = 37;
            f1361b0438 = 37;
        }
        f1358b043804380438 = true;
    }

    /* JADX INFO: renamed from: b044D044Dээ044D044Dэ, reason: contains not printable characters */
    public static int m1376b044D044D044D044D() {
        return 82;
    }

    /* JADX INFO: renamed from: bэ044Dээ044D044Dэ, reason: contains not printable characters */
    public static int m1377b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: bээ044Dэ044D044Dэ, reason: contains not printable characters */
    public static int m1378b044D044D044D() {
        return 2;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo1372b044D044D044D() {
        int i = f1354b0438043804380438;
        if ((i * (m1377b044D044D044D() + i)) % m1378b044D044D044D() == 0) {
            return f1356b043804380438;
        }
        f1354b0438043804380438 = m1376b044D044D044D044D();
        f1361b0438 = 63;
        return f1356b043804380438;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo1373b044D044D(int i) {
        if (i < 0) {
            return false;
        }
        if (i > 0) {
            int i2 = f1354b0438043804380438;
            int i3 = f1357b04380438;
            int i4 = f1359b04380438;
            int i5 = ((i2 + i3) * i2) % i4;
            if ((i2 * (i3 + i2)) % i4 != 0) {
                f1354b0438043804380438 = m1376b044D044D044D044D();
                f1361b0438 = 21;
            }
            if (i5 != f1361b0438) {
                f1354b0438043804380438 = 5;
                f1361b0438 = m1376b044D044D044D044D();
            }
            if (i < 128) {
                return false;
            }
        }
        return i < f1360b04380438;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo1374b044D(int i) {
        if (i == 0) {
            return 0;
        }
        if (!f1358b043804380438) {
            int i2 = i - 127;
            int i3 = f1354b0438043804380438;
            if (((f1357b04380438 + i3) * i3) % m1378b044D044D044D() != f1361b0438) {
                f1354b0438043804380438 = 72;
                f1361b0438 = m1376b044D044D044D044D();
            }
            if (i2 <= 0) {
                AssertionError assertionError = new AssertionError("A compacted codepoint is always expected to be > 0");
                int i4 = f1354b0438043804380438;
                if (((f1357b04380438 + i4) * i4) % f1359b04380438 == f1361b0438) {
                    throw assertionError;
                }
                f1354b0438043804380438 = m1376b044D044D044D044D();
                f1361b0438 = m1376b044D044D044D044D();
                throw assertionError;
            }
        }
        return i - 127;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo1375b044D(int i) {
        int i2 = i % f1356b043804380438;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            i2 += f1356b043804380438;
        }
        int i3 = i2 + f1355b043804380438;
        if (f1358b043804380438 || i3 >= f1355b043804380438) {
            return i3;
        }
        AssertionError assertionError = new AssertionError("An expanded 11-bit code point should be greater than 127");
        int i4 = f1354b0438043804380438;
        if ((i4 * (f1357b04380438 + i4)) % f1359b04380438 == 0) {
            throw assertionError;
        }
        f1354b0438043804380438 = 27;
        f1361b0438 = m1376b044D044D044D044D();
        throw assertionError;
    }
}
