package org.bouncycastle.crypto;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface AsymmetricCipherKeyPairGenerator {
    AsymmetricCipherKeyPair generateKeyPair();

    void init(KeyGenerationParameters keyGenerationParameters);
}
