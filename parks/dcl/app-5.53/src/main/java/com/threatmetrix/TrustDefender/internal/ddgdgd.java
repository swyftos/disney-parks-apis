package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class ddgdgd {

    /* JADX INFO: renamed from: b041504150415Е04150415, reason: contains not printable characters */
    public static int f1347b04150415041504150415 = 1;

    /* JADX INFO: renamed from: b04150415ЕЕ04150415, reason: contains not printable characters */
    public static final ddgdgd f1348b0415041504150415;

    /* JADX INFO: renamed from: b0415Е0415Е04150415, reason: contains not printable characters */
    public static int f1349b0415041504150415 = 2;

    /* JADX INFO: renamed from: b0415ЕЕЕ04150415, reason: contains not printable characters */
    public static final ddgdgd f1350b041504150415 = new ggdddd();

    /* JADX INFO: renamed from: bЕ04150415Е04150415, reason: contains not printable characters */
    public static int f1351b0415041504150415 = 0;

    /* JADX INFO: renamed from: bЕ0415ЕЕ04150415, reason: contains not printable characters */
    public static final ddgdgd f1352b041504150415;

    /* JADX INFO: renamed from: bЕЕ0415Е04150415, reason: contains not printable characters */
    public static int f1353b041504150415 = 71;

    static {
        dgdddd dgddddVar = new dgdddd();
        int i = f1353b041504150415;
        int i2 = f1347b04150415041504150415;
        int i3 = (i + i2) * i;
        int i4 = f1349b0415041504150415;
        if (i3 % i4 != f1351b0415041504150415) {
            f1353b041504150415 = 16;
            f1351b0415041504150415 = 90;
        }
        f1352b041504150415 = dgddddVar;
        int i5 = f1353b041504150415;
        if (((i2 + i5) * i5) % i4 != m1368b044D044D()) {
            f1353b041504150415 = m1370b044D044D();
            f1351b0415041504150415 = 5;
        }
        f1348b0415041504150415 = new ggddgd();
    }

    /* JADX INFO: renamed from: b044Dэ044Dээээ, reason: contains not printable characters */
    public static int m1368b044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: b044Dээ044Dэээ, reason: contains not printable characters */
    public static int m1369b044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: bэ044D044Dээээ, reason: contains not printable characters */
    public static int m1370b044D044D() {
        return 85;
    }

    /* JADX INFO: renamed from: bээ044Dээээ, reason: contains not printable characters */
    public static ddgdgd m1371b044D(int i) {
        int i2 = f1353b041504150415;
        if ((i2 * (m1369b044D044D() + i2)) % f1349b0415041504150415 != 0) {
            f1353b041504150415 = 91;
            f1349b0415041504150415 = 39;
            if (((91 + m1369b044D044D()) * f1353b041504150415) % f1349b0415041504150415 != f1351b0415041504150415) {
                f1353b041504150415 = 14;
                f1351b0415041504150415 = m1370b044D044D();
            }
        }
        if (i == 0) {
            return f1352b041504150415;
        }
        if ((63488 & i) != 0) {
            return f1348b0415041504150415;
        }
        return (i & 1920) != 0 ? f1352b041504150415 : f1350b041504150415;
    }

    /* JADX INFO: renamed from: b044D044D044Dээээ, reason: contains not printable characters */
    public abstract int mo1372b044D044D044D();

    /* JADX INFO: renamed from: b044D044Dэээээ, reason: contains not printable characters */
    public abstract boolean mo1373b044D044D(int i);

    /* JADX INFO: renamed from: bэ044Dэээээ, reason: contains not printable characters */
    public abstract int mo1374b044D(int i);

    /* JADX INFO: renamed from: bэээ044Dэээ, reason: contains not printable characters */
    public abstract int mo1375b044D(int i);
}
