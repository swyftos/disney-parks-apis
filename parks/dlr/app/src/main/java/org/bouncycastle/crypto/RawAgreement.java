package org.bouncycastle.crypto;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface RawAgreement {
    void calculateAgreement(CipherParameters cipherParameters, byte[] bArr, int i);

    int getAgreementSize();

    void init(CipherParameters cipherParameters);
}
