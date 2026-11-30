package org.bouncycastle.crypto;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface DerivationFunction {
    int generateBytes(byte[] bArr, int i, int i2) throws DataLengthException, IllegalArgumentException;

    void init(DerivationParameters derivationParameters);
}
