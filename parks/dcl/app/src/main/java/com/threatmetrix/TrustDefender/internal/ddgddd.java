package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class ddgddd {

    /* JADX INFO: renamed from: b04310431б043104310431, reason: contains not printable characters */
    public static final int f1377b04310431043104310431 = 56320;

    /* JADX INFO: renamed from: b0431б0431043104310431, reason: contains not printable characters */
    public static int f1378b04310431043104310431 = 1;

    /* JADX INFO: renamed from: b0431бб043104310431, reason: contains not printable characters */
    public static final int f1379b0431043104310431 = 55296;

    /* JADX INFO: renamed from: b0438иииии, reason: contains not printable characters */
    public static int f1380b0438 = 2;

    /* JADX INFO: renamed from: bб04310431043104310431, reason: contains not printable characters */
    public static int f1381b04310431043104310431 = 84;

    /* JADX INFO: renamed from: bб0431б043104310431, reason: contains not printable characters */
    public static final int f1382b0431043104310431 = 56320;

    /* JADX INFO: renamed from: bбб0431043104310431, reason: contains not printable characters */
    public static final int f1383b0431043104310431 = 57344;

    /* JADX INFO: renamed from: bи0438ииии, reason: contains not printable characters */
    public static int f1384b0438;

    /* JADX INFO: renamed from: b043104310431б04310431, reason: contains not printable characters */
    public final int f1385b04310431043104310431;

    /* JADX INFO: renamed from: bб04310431б04310431, reason: contains not printable characters */
    public final String f1386b0431043104310431;

    /* JADX INFO: renamed from: bббб043104310431, reason: contains not printable characters */
    private int f1387b043104310431;

    public ddgddd(String str) {
        this.f1386b0431043104310431 = str;
        this.f1385b04310431043104310431 = str.length();
    }

    /* JADX INFO: renamed from: b044Dэ044D044Dэ044Dэ, reason: contains not printable characters */
    public static int m6205b044D044D044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044D044Dэ044Dэ, reason: contains not printable characters */
    public static int m6206b044D044D044D() {
        return 83;
    }

    /* JADX INFO: renamed from: b044D044Dэ044Dэ044Dэ, reason: contains not printable characters */
    public boolean m6207b044D044D044D044D() {
        if (this.f1387b043104310431 < this.f1385b04310431043104310431) {
            return true;
        }
        int i = f1381b04310431043104310431;
        if (((f1378b04310431043104310431 + i) * i) % f1380b0438 == f1384b0438) {
            return false;
        }
        f1381b04310431043104310431 = 84;
        f1384b0438 = m6206b044D044D044D();
        return false;
    }

    /* JADX INFO: renamed from: bэ044D044D044Dэ044Dэ, reason: contains not printable characters */
    public int m6208b044D044D044D044D() {
        String str = this.f1386b0431043104310431;
        int i = f1381b04310431043104310431;
        if ((i * (f1378b04310431043104310431 + i)) % f1380b0438 != 0) {
            f1381b04310431043104310431 = 80;
            f1378b04310431043104310431 = m6206b044D044D044D();
        }
        char cCharAt = str.charAt(this.f1387b043104310431);
        this.f1387b043104310431++;
        int iM6206b044D044D044D = m6206b044D044D044D();
        if ((iM6206b044D044D044D * (f1378b04310431043104310431 + iM6206b044D044D044D)) % m6205b044D044D044D044D() != 0) {
            f1378b04310431043104310431 = 77;
        }
        return 65535 & cCharAt;
    }
}
