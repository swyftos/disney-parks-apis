package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class ddgddd {

    /* JADX INFO: renamed from: b04310431б043104310431, reason: contains not printable characters */
    public static final int f1336b04310431043104310431 = 56320;

    /* JADX INFO: renamed from: b0431б0431043104310431, reason: contains not printable characters */
    public static int f1337b04310431043104310431 = 1;

    /* JADX INFO: renamed from: b0431бб043104310431, reason: contains not printable characters */
    public static final int f1338b0431043104310431 = 55296;

    /* JADX INFO: renamed from: b0438иииии, reason: contains not printable characters */
    public static int f1339b0438 = 2;

    /* JADX INFO: renamed from: bб04310431043104310431, reason: contains not printable characters */
    public static int f1340b04310431043104310431 = 84;

    /* JADX INFO: renamed from: bб0431б043104310431, reason: contains not printable characters */
    public static final int f1341b0431043104310431 = 56320;

    /* JADX INFO: renamed from: bбб0431043104310431, reason: contains not printable characters */
    public static final int f1342b0431043104310431 = 57344;

    /* JADX INFO: renamed from: bи0438ииии, reason: contains not printable characters */
    public static int f1343b0438;

    /* JADX INFO: renamed from: b043104310431б04310431, reason: contains not printable characters */
    public final int f1344b04310431043104310431;

    /* JADX INFO: renamed from: bб04310431б04310431, reason: contains not printable characters */
    public final String f1345b0431043104310431;

    /* JADX INFO: renamed from: bббб043104310431, reason: contains not printable characters */
    private int f1346b043104310431;

    public ddgddd(String str) {
        this.f1345b0431043104310431 = str;
        this.f1344b04310431043104310431 = str.length();
    }

    /* JADX INFO: renamed from: b044Dэ044D044Dэ044Dэ, reason: contains not printable characters */
    public static int m1364b044D044D044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээ044D044Dэ044Dэ, reason: contains not printable characters */
    public static int m1365b044D044D044D() {
        return 83;
    }

    /* JADX INFO: renamed from: b044D044Dэ044Dэ044Dэ, reason: contains not printable characters */
    public boolean m1366b044D044D044D044D() {
        if (this.f1346b043104310431 < this.f1344b04310431043104310431) {
            return true;
        }
        int i = f1340b04310431043104310431;
        if (((f1337b04310431043104310431 + i) * i) % f1339b0438 == f1343b0438) {
            return false;
        }
        f1340b04310431043104310431 = 84;
        f1343b0438 = m1365b044D044D044D();
        return false;
    }

    /* JADX INFO: renamed from: bэ044D044D044Dэ044Dэ, reason: contains not printable characters */
    public int m1367b044D044D044D044D() {
        String str = this.f1345b0431043104310431;
        int i = f1340b04310431043104310431;
        if ((i * (f1337b04310431043104310431 + i)) % f1339b0438 != 0) {
            f1340b04310431043104310431 = 80;
            f1337b04310431043104310431 = m1365b044D044D044D();
        }
        char cCharAt = str.charAt(this.f1346b043104310431);
        this.f1346b043104310431++;
        int iM1365b044D044D044D = m1365b044D044D044D();
        if ((iM1365b044D044D044D * (f1337b04310431043104310431 + iM1365b044D044D044D)) % m1364b044D044D044D044D() != 0) {
            f1337b04310431043104310431 = 77;
        }
        return 65535 & cCharAt;
    }
}
