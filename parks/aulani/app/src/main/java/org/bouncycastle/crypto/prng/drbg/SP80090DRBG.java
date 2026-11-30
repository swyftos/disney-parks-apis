package org.bouncycastle.crypto.prng.drbg;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface SP80090DRBG {
    int generate(byte[] bArr, byte[] bArr2, boolean z);

    int getBlockSize();

    void reseed(byte[] bArr);
}
