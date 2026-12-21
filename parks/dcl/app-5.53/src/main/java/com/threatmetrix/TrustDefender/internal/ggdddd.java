package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class ggdddd extends ddgdgd {

    /* JADX INFO: renamed from: b043804380438иии, reason: contains not printable characters */
    public static int f1415b043804380438 = 52;

    /* JADX INFO: renamed from: b04380438ииии, reason: contains not printable characters */
    private static final int f1416b04380438 = 1;

    /* JADX INFO: renamed from: b0438и0438иии, reason: contains not printable characters */
    private static final int f1417b04380438 = 127;

    /* JADX INFO: renamed from: b0438ии0438ии, reason: contains not printable characters */
    public static int f1418b04380438 = 0;

    /* JADX INFO: renamed from: bи04380438иии, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1419b04380438;

    /* JADX INFO: renamed from: bи0438и0438ии, reason: contains not printable characters */
    public static int f1420b04380438 = 2;

    /* JADX INFO: renamed from: bии0438иии, reason: contains not printable characters */
    private static final int f1421b0438 = 128;

    /* JADX INFO: renamed from: bиии0438ии, reason: contains not printable characters */
    public static int f1422b0438 = 1;

    static {
        int i = f1415b043804380438;
        int i2 = f1422b0438;
        int i3 = (i + i2) * i;
        int i4 = i * (i2 + i);
        int i5 = f1420b04380438;
        if (i4 % i5 != 0) {
            f1415b043804380438 = 89;
            f1418b04380438 = 7;
        }
        if (i3 % i5 != f1418b04380438) {
            f1415b043804380438 = 33;
            f1418b04380438 = m1408b044D044D044D();
        }
        f1419b04380438 = true;
    }

    /* JADX INFO: renamed from: b044D044D044D044Dэ044Dэ, reason: contains not printable characters */
    public static int m1407b044D044D044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dэээ044D044Dэ, reason: contains not printable characters */
    public static int m1408b044D044D044D() {
        return 36;
    }

    /* JADX INFO: renamed from: bээээ044D044Dэ, reason: contains not printable characters */
    public static int m1409b044D044D() {
        return 2;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo1372b044D044D044D() {
        int i = f1415b043804380438;
        if (((f1422b0438 + i) * i) % m1409b044D044D() != f1418b04380438) {
            f1415b043804380438 = m1408b044D044D044D();
            f1418b04380438 = 59;
        }
        int i2 = f1415b043804380438;
        if ((i2 * (f1422b0438 + i2)) % m1409b044D044D() != 0) {
            f1415b043804380438 = m1408b044D044D044D();
            f1422b0438 = m1408b044D044D044D();
        }
        return f1417b04380438;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo1373b044D044D(int i) {
        int i2 = f1415b043804380438;
        int i3 = f1422b0438;
        int i4 = f1420b04380438;
        int i5 = ((i2 + i3) * i2) % i4;
        if (((i3 + i2) * i2) % i4 != f1418b04380438) {
            f1415b043804380438 = m1408b044D044D044D();
            f1418b04380438 = m1408b044D044D044D();
        }
        if (i5 != 0) {
            f1415b043804380438 = 12;
            f1418b04380438 = 35;
        }
        return i >= 1 && i < f1421b0438;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo1374b044D(int i) {
        if (((m1408b044D044D044D() + f1422b0438) * m1408b044D044D044D()) % f1420b04380438 != f1418b04380438) {
            f1415b043804380438 = 75;
            f1418b04380438 = 60;
        }
        int i2 = i - 1;
        int i3 = f1415b043804380438;
        if ((i3 * (m1407b044D044D044D044D044D() + i3)) % f1420b04380438 != 0) {
            f1415b043804380438 = m1408b044D044D044D();
            f1418b04380438 = 18;
        }
        return i2;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo1375b044D(int i) {
        int i2 = i % f1417b04380438;
        if (i2 < 0) {
            i2 += f1417b04380438;
        }
        int i3 = f1415b043804380438;
        if (((f1422b0438 + i3) * i3) % f1420b04380438 != f1418b04380438) {
            f1415b043804380438 = 10;
            f1418b04380438 = 5;
        }
        int i4 = i2 + 1;
        if (f1419b04380438 || i4 > 0) {
            return i4;
        }
        AssertionError assertionError = new AssertionError("An expanded codepoint is always expected to be > 0");
        int i5 = f1415b043804380438;
        if (((f1422b0438 + i5) * i5) % f1420b04380438 == f1418b04380438) {
            throw assertionError;
        }
        f1415b043804380438 = 82;
        f1418b04380438 = 52;
        throw assertionError;
    }
}
