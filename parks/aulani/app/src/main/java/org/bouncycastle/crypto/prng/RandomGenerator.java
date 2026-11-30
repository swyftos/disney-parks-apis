package org.bouncycastle.crypto.prng;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface RandomGenerator {
    void addSeedMaterial(long j);

    void addSeedMaterial(byte[] bArr);

    void nextBytes(byte[] bArr);

    void nextBytes(byte[] bArr, int i, int i2);
}
