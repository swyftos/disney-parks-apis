package org.bouncycastle.crypto;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface DerivationFunction {
    int generateBytes(byte[] bArr, int i, int i2) throws DataLengthException, IllegalArgumentException;

    void init(DerivationParameters derivationParameters);
}
