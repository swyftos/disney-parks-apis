package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class dgddgd extends ddgdgd {

    /* JADX INFO: renamed from: b043104310431ббб, reason: contains not printable characters */
    public static int f1403b043104310431 = 2;

    /* JADX INFO: renamed from: b04310431бббб, reason: contains not printable characters */
    private static final int f1404b04310431 = 1048576;

    /* JADX INFO: renamed from: b0431б0431ббб, reason: contains not printable characters */
    public static int f1405b04310431 = 0;

    /* JADX INFO: renamed from: b0431ббббб, reason: contains not printable characters */
    private static final int f1406b0431 = 65536;

    /* JADX INFO: renamed from: bб04310431ббб, reason: contains not printable characters */
    public static int f1407b04310431 = 1;

    /* JADX INFO: renamed from: bб0431бббб, reason: contains not printable characters */
    private static final int f1408b0431 = 1114112;

    /* JADX INFO: renamed from: bбб0431ббб, reason: contains not printable characters */
    public static final /* synthetic */ boolean f1409b0431;

    /* JADX INFO: renamed from: bббб0431бб, reason: contains not printable characters */
    public static int f1410b0431 = 18;

    static {
        int iM6220b044D044D044D044D = (m6220b044D044D044D044D() + f1407b04310431) * m6220b044D044D044D044D();
        int i = f1403b043104310431;
        if (iM6220b044D044D044D044D % i != f1405b04310431) {
            int i2 = f1410b0431;
            if ((i2 * (f1407b04310431 + i2)) % i != 0) {
                f1410b0431 = m6220b044D044D044D044D();
                f1405b04310431 = m6220b044D044D044D044D();
            }
            f1410b0431 = 12;
            f1405b04310431 = m6220b044D044D044D044D();
        }
        f1409b0431 = true;
    }

    /* JADX INFO: renamed from: b044D044D044D044Dэээ, reason: contains not printable characters */
    public static int m6220b044D044D044D044D() {
        return 75;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044D044Dээээ */
    public int mo6213b044D044D044D() {
        int iM6220b044D044D044D044D = m6220b044D044D044D044D();
        int i = f1407b04310431;
        int i2 = f1410b0431;
        if ((i2 * (i2 + i)) % f1403b043104310431 != 0) {
            f1410b0431 = 24;
            f1405b04310431 = m6220b044D044D044D044D();
        }
        if (((iM6220b044D044D044D044D + i) * m6220b044D044D044D044D()) % f1403b043104310431 == f1405b04310431) {
            return 1048576;
        }
        f1405b04310431 = m6220b044D044D044D044D();
        return 1048576;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: b044D044Dэээээ */
    public boolean mo6214b044D044D(int i) {
        return i >= 65536 && i < 1114112;
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэ044Dэээээ */
    public int mo6215b044D(int i) {
        if (f1409b0431 || i >= 65536) {
            return i - 65536;
        }
        throw new AssertionError("A pre-compacted codepoint should be greater than 65536");
    }

    @Override // com.threatmetrix.TrustDefender.internal.ddgdgd
    /* JADX INFO: renamed from: bэээ044Dэээ */
    public int mo6216b044D(int i) {
        int i2 = i % 1048576;
        int i3 = f1410b0431;
        if (((f1407b04310431 + i3) * i3) % f1403b043104310431 != f1405b04310431) {
            f1410b0431 = m6220b044D044D044D044D();
            f1405b04310431 = m6220b044D044D044D044D();
        }
        int i4 = f1410b0431;
        if (((f1407b04310431 + i4) * i4) % f1403b043104310431 != f1405b04310431) {
            f1410b0431 = m6220b044D044D044D044D();
            f1405b04310431 = 47;
        }
        if (i2 < 0) {
            i2 += 1048576;
        }
        return i2 + 65536;
    }
}
