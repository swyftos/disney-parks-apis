package com.assaabloy.seos.access.crypto;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface EccPrivateKey {
    Map<Byte, SymmetricKey> deriveKeys(byte[] bArr, byte[] bArr2, byte... bArr3);

    byte[] getBytes();

    EcdsaSignature sign(byte[] bArr);
}
