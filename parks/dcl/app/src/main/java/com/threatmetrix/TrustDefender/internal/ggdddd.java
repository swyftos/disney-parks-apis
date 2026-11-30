package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class ggdddd extends ddgdgd {

    /* JADX INFO: renamed from: b043804380438иии, reason: contains not printable characters */
    public static int f1456b043804380438 = 52;

    /* JADX INFO: renamed from: b04380438ииии, reason: contains not printable characters */
    private static final int f1457b04380438 = 1;

    /* JADX INFO: renamed from: b0438и0438иии, reason: contains not printable characters */
    private static final int f1458b04380438 = 127;

    /* JADX INFO: renamed from: b0438ии0438ии, reason: contains not printable characters */
    public static int f1459b04380438 = 0;

    /* JADX INFO: renamed from: bи04380438иии, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1460b04380438;

    /* JADX INFO: renamed from: bи0438и0438ии, reason: contains not printable characters */
    public static int f1461b04380438 = 2;

    /* JADX INFO: renamed from: bии0438иии, reason: contains not printable characters */
    private static final int f1462b0438 = 128;

    /* JADX INFO: renamed from: bиии0438ии, reason: contains not printable characters */
    public static int f1463b0438 = 1;

    static {
        int i = f1456b043804380438;
        int i2 = f1463b0438;
        int i3 = (i + i2) * i;
        int i4 = i * (i2 + i);
        int i5 = f1461b04380438;
        if (i4 % i5 != 0) {
            f1456b043804380438 = 89;
            f1459b04380438 = 7;
        }
        if (i3 % i5 != f1459b04380438) {
            f1456b043804380438 = 33;
            f1459b04380438 = m6249b044D044D044D();
        }
        f1460b04380438 = true;
    }

    /* JADX INFO: renamed from: b044D044D044D044Dэ044Dэ, reason: contains not printable characters */
    public static int m6248b044D044D044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dэээ044D044Dэ, reason: contains not printable characters */
    public static int m6249b044D044D044D() {
        return 36;
    }

    /* JADX INFO: renamed from: bээээ044D044Dэ, reason: contains not printable characters */
    public static int m6250b044D044D() {
        return 2;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo6213b044D044D044D() {
        int i = f1456b043804380438;
        if (((f1463b0438 + i) * i) % m6250b044D044D() != f1459b04380438) {
            f1456b043804380438 = m6249b044D044D044D();
            f1459b04380438 = 59;
        }
        int i2 = f1456b043804380438;
        if ((i2 * (f1463b0438 + i2)) % m6250b044D044D() != 0) {
            f1456b043804380438 = m6249b044D044D044D();
            f1463b0438 = m6249b044D044D044D();
        }
        return 127;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo6214b044D044D(int i) {
        int i2 = f1456b043804380438;
        int i3 = f1463b0438;
        int i4 = f1461b04380438;
        int i5 = ((i2 + i3) * i2) % i4;
        if (((i3 + i2) * i2) % i4 != f1459b04380438) {
            f1456b043804380438 = m6249b044D044D044D();
            f1459b04380438 = m6249b044D044D044D();
        }
        if (i5 != 0) {
            f1456b043804380438 = 12;
            f1459b04380438 = 35;
        }
        return i >= 1 && i < 128;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo6215b044D(int i) {
        if (((m6249b044D044D044D() + f1463b0438) * m6249b044D044D044D()) % f1461b04380438 != f1459b04380438) {
            f1456b043804380438 = 75;
            f1459b04380438 = 60;
        }
        int i2 = i - 1;
        int i3 = f1456b043804380438;
        if ((i3 * (m6248b044D044D044D044D044D() + i3)) % f1461b04380438 != 0) {
            f1456b043804380438 = m6249b044D044D044D();
            f1459b04380438 = 18;
        }
        return i2;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo6216b044D(int i) {
        int i2 = i % 127;
        if (i2 < 0) {
            i2 += 127;
        }
        int i3 = f1456b043804380438;
        if (((f1463b0438 + i3) * i3) % f1461b04380438 != f1459b04380438) {
            f1456b043804380438 = 10;
            f1459b04380438 = 5;
        }
        int i4 = i2 + 1;
        if (f1460b04380438 || i4 > 0) {
            return i4;
        }
        AssertionError assertionError = new AssertionError("An expanded codepoint is always expected to be > 0");
        int i5 = f1456b043804380438;
        if (((f1463b0438 + i5) * i5) % f1461b04380438 == f1459b04380438) {
            throw assertionError;
        }
        f1456b043804380438 = 82;
        f1459b04380438 = 52;
        throw assertionError;
    }
}
