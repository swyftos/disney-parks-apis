package com.assaabloy.seos.access.crypto;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface EccPublicKey {
    byte[] getQ();

    byte[] getX();

    byte[] getY();

    byte[] uncompressedPoint();

    void verify(byte[] bArr, EcdsaSignature ecdsaSignature) throws InvalidSignatureException;
}
