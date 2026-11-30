package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class dgdddd extends ddgdgd {

    /* JADX INFO: renamed from: b0438043804380438ии, reason: contains not printable characters */
    public static int f1395b0438043804380438 = 89;

    /* JADX INFO: renamed from: b04380438и0438ии, reason: contains not printable characters */
    private static final int f1396b043804380438 = 127;

    /* JADX INFO: renamed from: b0438и04380438ии, reason: contains not printable characters */
    private static final int f1397b043804380438 = 1921;

    /* JADX INFO: renamed from: b0438иии0438и, reason: contains not printable characters */
    public static int f1398b04380438 = 1;

    /* JADX INFO: renamed from: bи043804380438ии, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1399b043804380438;

    /* JADX INFO: renamed from: bи0438ии0438и, reason: contains not printable characters */
    public static int f1400b04380438 = 2;

    /* JADX INFO: renamed from: bии04380438ии, reason: contains not printable characters */
    private static final int f1401b04380438 = 2048;

    /* JADX INFO: renamed from: bииии0438и, reason: contains not printable characters */
    public static int f1402b0438;

    static {
        int i = f1395b0438043804380438;
        int i2 = f1398b04380438;
        int i3 = f1400b04380438;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1402b0438;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1395b0438043804380438 = 49;
                f1402b0438 = m6217b044D044D044D044D();
            }
            f1395b0438043804380438 = 37;
            f1402b0438 = 37;
        }
        f1399b043804380438 = true;
    }

    /* JADX INFO: renamed from: b044D044Dээ044D044Dэ, reason: contains not printable characters */
    public static int m6217b044D044D044D044D() {
        return 82;
    }

    /* JADX INFO: renamed from: bэ044Dээ044D044Dэ, reason: contains not printable characters */
    public static int m6218b044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: bээ044Dэ044D044Dэ, reason: contains not printable characters */
    public static int m6219b044D044D044D() {
        return 2;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo6213b044D044D044D() {
        int i = f1395b0438043804380438;
        if ((i * (m6218b044D044D044D() + i)) % m6219b044D044D044D() == 0) {
            return f1397b043804380438;
        }
        f1395b0438043804380438 = m6217b044D044D044D044D();
        f1402b0438 = 63;
        return f1397b043804380438;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo6214b044D044D(int i) {
        if (i < 0) {
            return false;
        }
        if (i > 0) {
            int i2 = f1395b0438043804380438;
            int i3 = f1398b04380438;
            int i4 = f1400b04380438;
            int i5 = ((i2 + i3) * i2) % i4;
            if ((i2 * (i3 + i2)) % i4 != 0) {
                f1395b0438043804380438 = m6217b044D044D044D044D();
                f1402b0438 = 21;
            }
            if (i5 != f1402b0438) {
                f1395b0438043804380438 = 5;
                f1402b0438 = m6217b044D044D044D044D();
            }
            if (i < 128) {
                return false;
            }
        }
        return i < 2048;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo6215b044D(int i) {
        if (i == 0) {
            return 0;
        }
        if (!f1399b043804380438) {
            int i2 = i - 127;
            int i3 = f1395b0438043804380438;
            if (((f1398b04380438 + i3) * i3) % m6219b044D044D044D() != f1402b0438) {
                f1395b0438043804380438 = 72;
                f1402b0438 = m6217b044D044D044D044D();
            }
            if (i2 <= 0) {
                AssertionError assertionError = new AssertionError("A compacted codepoint is always expected to be > 0");
                int i4 = f1395b0438043804380438;
                if (((f1398b04380438 + i4) * i4) % f1400b04380438 == f1402b0438) {
                    throw assertionError;
                }
                f1395b0438043804380438 = m6217b044D044D044D044D();
                f1402b0438 = m6217b044D044D044D044D();
                throw assertionError;
            }
        }
        return i - 127;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo6216b044D(int i) {
        int i2 = i % f1397b043804380438;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            i2 += f1397b043804380438;
        }
        int i3 = i2 + 127;
        if (f1399b043804380438 || i3 >= 127) {
            return i3;
        }
        AssertionError assertionError = new AssertionError("An expanded 11-bit code point should be greater than 127");
        int i4 = f1395b0438043804380438;
        if ((i4 * (f1398b04380438 + i4)) % f1400b04380438 == 0) {
            throw assertionError;
        }
        f1395b0438043804380438 = 27;
        f1402b0438 = m6217b044D044D044D044D();
        throw assertionError;
    }
}
