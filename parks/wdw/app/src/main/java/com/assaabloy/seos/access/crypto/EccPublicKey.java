package com.assaabloy.seos.access.crypto;

/* JADX INFO: loaded from: classes13.dex */
public interface EccPublicKey {
    byte[] getQ();

    byte[] getX();

    byte[] getY();

    byte[] uncompressedPoint();

    void verify(byte[] bArr, EcdsaSignature ecdsaSignature) throws InvalidSignatureException;
}
