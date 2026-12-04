package org.bouncycastle.pqc.crypto.newhope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
abstract class Reduce {
    static short barrett(short s) {
        int i = s & 65535;
        return (short) (i - (((i * 5) >>> 16) * 12289));
    }

    static short montgomery(int i) {
        return (short) (((((i * 12287) & 262143) * 12289) + i) >>> 18);
    }
}
