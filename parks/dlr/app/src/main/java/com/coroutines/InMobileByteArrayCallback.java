package com.coroutines;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface InMobileByteArrayCallback extends InMobileCallback<byte[]> {

    /* JADX INFO: renamed from: к043Aкк043Aк043A, reason: contains not printable characters */
    public static final int f10043A043A043A = 1;

    /* JADX INFO: renamed from: кк043Aк043Aк043A, reason: contains not printable characters */
    public static final int f11043A043A043A = 2;

    /* JADX INFO: renamed from: кккк043Aк043A, reason: contains not printable characters */
    public static final int f12043A043A = 19;

    @Override // com.coroutines.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(byte[] bArr, InMobileException inMobileException) {
        int i = f12043A043A;
        int i2 = (f10043A043A043A + i) * i;
        int i3 = f11043A043A043A;
        if (i2 % i3 != 0) {
            f10043A043A043A = 44;
        }
        if ((i * (f10043A043A043A + i)) % i3 != 0) {
            f10043A043A043A = 13;
        }
        onComplete2(bArr, inMobileException);
    }

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(byte[] bArr, InMobileException inMobileException);
}
