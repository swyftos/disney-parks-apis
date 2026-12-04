package com.uecc;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class UEccUtility {
    static {
        System.loadLibrary("micro_ecc");
    }

    private static native byte jniMakeKey(byte[] bArr, byte[] bArr2);

    private static native byte jniSharedSecret(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native byte jniVerify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public boolean a(byte[] bArr, byte[] bArr2) {
        return jniMakeKey(bArr, bArr2) != 0;
    }

    public boolean b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return jniSharedSecret(bArr, bArr2, bArr3) != 0;
    }

    public boolean c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return jniVerify(bArr, bArr2, bArr3) != 0;
    }
}
