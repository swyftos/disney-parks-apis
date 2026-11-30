package com.assaabloy.seos.access.crypto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface EccPublicKey {
    byte[] getX();

    byte[] getY();

    byte[] uncompressedPoint();

    void verify(byte[] bArr, EcdsaSignature ecdsaSignature) throws InvalidSignatureException;
}
