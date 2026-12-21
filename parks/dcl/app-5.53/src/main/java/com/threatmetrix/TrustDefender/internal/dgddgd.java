package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class dgddgd extends ddgdgd {

    /* JADX INFO: renamed from: b043104310431ббб, reason: contains not printable characters */
    public static int f1362b043104310431 = 2;

    /* JADX INFO: renamed from: b04310431бббб, reason: contains not printable characters */
    private static final int f1363b04310431 = 1048576;

    /* JADX INFO: renamed from: b0431б0431ббб, reason: contains not printable characters */
    public static int f1364b04310431 = 0;

    /* JADX INFO: renamed from: b0431ббббб, reason: contains not printable characters */
    private static final int f1365b0431 = 65536;

    /* JADX INFO: renamed from: bб04310431ббб, reason: contains not printable characters */
    public static int f1366b04310431 = 1;

    /* JADX INFO: renamed from: bб0431бббб, reason: contains not printable characters */
    private static final int f1367b0431 = 1114112;

    /* JADX INFO: renamed from: bбб0431ббб, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1368b0431;

    /* JADX INFO: renamed from: bббб0431бб, reason: contains not printable characters */
    public static int f1369b0431 = 18;

    static {
        int iM1379b044D044D044D044D = (m1379b044D044D044D044D() + f1366b04310431) * m1379b044D044D044D044D();
        int i = f1362b043104310431;
        if (iM1379b044D044D044D044D % i != f1364b04310431) {
            int i2 = f1369b0431;
            if ((i2 * (f1366b04310431 + i2)) % i != 0) {
                f1369b0431 = m1379b044D044D044D044D();
                f1364b04310431 = m1379b044D044D044D044D();
            }
            f1369b0431 = 12;
            f1364b04310431 = m1379b044D044D044D044D();
        }
        f1368b0431 = true;
    }

    /* JADX INFO: renamed from: b044D044D044D044Dэээ, reason: contains not printable characters */
    public static int m1379b044D044D044D044D() {
        return 75;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo1372b044D044D044D() {
        int iM1379b044D044D044D044D = m1379b044D044D044D044D();
        int i = f1366b04310431;
        int i2 = f1369b0431;
        if ((i2 * (i2 + i)) % f1362b043104310431 != 0) {
            f1369b0431 = 24;
            f1364b04310431 = m1379b044D044D044D044D();
        }
        if (((iM1379b044D044D044D044D + i) * m1379b044D044D044D044D()) % f1362b043104310431 == f1364b04310431) {
            return 1048576;
        }
        f1364b04310431 = m1379b044D044D044D044D();
        return 1048576;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo1373b044D044D(int i) {
        return i >= 65536 && i < 1114112;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo1374b044D(int i) {
        if (f1368b0431 || i >= 65536) {
            return i - 65536;
        }
        throw new AssertionError("A pre-compacted codepoint should be greater than 65536");
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo1375b044D(int i) {
        int i2 = i % 1048576;
        int i3 = f1369b0431;
        if (((f1366b04310431 + i3) * i3) % f1362b043104310431 != f1364b04310431) {
            f1369b0431 = m1379b044D044D044D044D();
            f1364b04310431 = m1379b044D044D044D044D();
        }
        int i4 = f1369b0431;
        if (((f1366b04310431 + i4) * i4) % f1362b043104310431 != f1364b04310431) {
            f1369b0431 = m1379b044D044D044D044D();
            f1364b04310431 = 47;
        }
        if (i2 < 0) {
            i2 += 1048576;
        }
        return i2 + 65536;
    }
}
