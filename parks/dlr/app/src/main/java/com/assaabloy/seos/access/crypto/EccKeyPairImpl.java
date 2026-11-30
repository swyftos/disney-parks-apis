package com.assaabloy.seos.access.crypto;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class EccKeyPairImpl implements EccKeyPair {
    private static int a = 0;
    private static int e = 1;

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public Map<Byte, SymmetricKey> deriveKeys(byte[] bArr, byte[] bArr2, byte... bArr3) {
        a = (e + 123) % 128;
        Map<Byte, SymmetricKey> mapDeriveKeys = getPrivateKey().deriveKeys(bArr, bArr2, bArr3);
        int i = e;
        int i2 = (i & (-72)) | ((~i) & 71);
        int i3 = (i & 71) << 1;
        a = ((i2 & i3) + (i3 | i2)) % 128;
        return mapDeriveKeys;
    }

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public byte[] getX() {
        a = (e + 109) % 128;
        byte[] x = getPublicKey().getX();
        int i = a;
        int i2 = i ^ 59;
        int i3 = ((i & 59) | i2) << 1;
        int i4 = -i2;
        e = (((i3 | i4) << 1) - (i3 ^ i4)) % 128;
        return x;
    }

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public byte[] getY() {
        int i = a;
        int i2 = ((i & (-10)) | ((~i) & 9)) + ((i & 9) << 1);
        e = i2 % 128;
        int i3 = i2 % 2;
        EccPublicKey publicKey = getPublicKey();
        if (i3 == 0) {
            publicKey.getY();
            throw null;
        }
        byte[] y = publicKey.getY();
        int i4 = a;
        int i5 = ((i4 | 109) << 1) - (i4 ^ 109);
        e = i5 % 128;
        if (i5 % 2 != 0) {
            return y;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public EcdsaSignature sign(byte[] bArr) {
        a = ((-2) - ((e + 38) ^ (-1))) % 128;
        EcdsaSignature ecdsaSignatureSign = getPrivateKey().sign(bArr);
        int i = a;
        int i2 = i & 55;
        int i3 = -(-((i ^ 55) | i2));
        e = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
        return ecdsaSignatureSign;
    }

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public void verify(byte[] bArr, EcdsaSignature ecdsaSignature) throws InvalidSignatureException {
        int i = e;
        int i2 = (((i & (-2)) | ((~i) & 1)) - (~(-(-((i & 1) << 1))))) - 1;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            getPublicKey().verify(bArr, ecdsaSignature);
            throw null;
        }
        getPublicKey().verify(bArr, ecdsaSignature);
        int i3 = a;
        int i4 = i3 & 15;
        e = ((((i3 | 15) & (~i4)) - (~(-(-(i4 << 1))))) - 1) % 128;
    }
}
