package org.bouncycastle.crypto;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface SignerWithRecovery extends Signer {
    byte[] getRecoveredMessage();

    boolean hasFullMessage();

    void updateWithRecoveredMessage(byte[] bArr) throws InvalidCipherTextException;
}
