package com.threatmetrix.TrustDefender.internal;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ddgdgd {

    /* JADX INFO: renamed from: b041504150415Е04150415, reason: contains not printable characters */
    public static int f1388b04150415041504150415 = 1;

    /* JADX INFO: renamed from: b04150415ЕЕ04150415, reason: contains not printable characters */
    public static final ddgdgd f1389b0415041504150415;

    /* JADX INFO: renamed from: b0415Е0415Е04150415, reason: contains not printable characters */
    public static int f1390b0415041504150415 = 2;

    /* JADX INFO: renamed from: b0415ЕЕЕ04150415, reason: contains not printable characters */
    public static final ddgdgd f1391b041504150415 = new ggdddd();

    /* JADX INFO: renamed from: bЕ04150415Е04150415, reason: contains not printable characters */
    public static int f1392b0415041504150415 = 0;

    /* JADX INFO: renamed from: bЕ0415ЕЕ04150415, reason: contains not printable characters */
    public static final ddgdgd f1393b041504150415;

    /* JADX INFO: renamed from: bЕЕ0415Е04150415, reason: contains not printable characters */
    public static int f1394b041504150415 = 71;

    static {
        dgdddd dgddddVar = new dgdddd();
        int i = f1394b041504150415;
        int i2 = f1388b04150415041504150415;
        int i3 = (i + i2) * i;
        int i4 = f1390b0415041504150415;
        if (i3 % i4 != f1392b0415041504150415) {
            f1394b041504150415 = 16;
            f1392b0415041504150415 = 90;
        }
        f1393b041504150415 = dgddddVar;
        int i5 = f1394b041504150415;
        if (((i2 + i5) * i5) % i4 != m6209b044D044D()) {
            f1394b041504150415 = m6211b044D044D();
            f1392b0415041504150415 = 5;
        }
        f1389b0415041504150415 = new ggddgd();
    }

    /* JADX INFO: renamed from: b044Dэ044Dээээ, reason: contains not printable characters */
    public static int m6209b044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: b044Dээ044Dэээ, reason: contains not printable characters */
    public static int m6210b044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: bэ044D044Dээээ, reason: contains not printable characters */
    public static int m6211b044D044D() {
        return 85;
    }

    /* JADX INFO: renamed from: bээ044Dээээ, reason: contains not printable characters */
    public static ddgdgd m6212b044D(int i) {
        int i2 = f1394b041504150415;
        if ((i2 * (m6210b044D044D() + i2)) % f1390b0415041504150415 != 0) {
            f1394b041504150415 = 91;
            f1390b0415041504150415 = 39;
            if (((91 + m6210b044D044D()) * f1394b041504150415) % f1390b0415041504150415 != f1392b0415041504150415) {
                f1394b041504150415 = 14;
                f1392b0415041504150415 = m6211b044D044D();
            }
        }
        if (i == 0) {
            return f1393b041504150415;
        }
        if ((63488 & i) != 0) {
            return f1389b0415041504150415;
        }
        return (i & 1920) != 0 ? f1393b041504150415 : f1391b041504150415;
    }

    /* JADX INFO: renamed from: b044D044D044Dээээ, reason: contains not printable characters */
    public abstract int mo6213b044D044D044D();

    /* JADX INFO: renamed from: b044D044Dэээээ, reason: contains not printable characters */
    public abstract boolean mo6214b044D044D(int i);

    /* JADX INFO: renamed from: bэ044Dэээээ, reason: contains not printable characters */
    public abstract int mo6215b044D(int i);

    /* JADX INFO: renamed from: bэээ044Dэээ, reason: contains not printable characters */
    public abstract int mo6216b044D(int i);
}
