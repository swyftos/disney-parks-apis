package org.bouncycastle.crypto;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface EncapsulatedSecretExtractor {
    byte[] extractSecret(byte[] bArr);

    int getEncapsulationLength();
}
