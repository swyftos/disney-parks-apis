package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class GenesisPrivacyKeyset implements PrivacyKeyset {

    static class GenesisSymmetricKey extends SymmetricKeyBc {
        private static final byte[] EMPTY_OID_AND_DIVERSIFIER = {6, 0, -49, 0};

        /* JADX WARN: Illegal instructions before constructor call */
        GenesisSymmetricKey() {
            EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
            super(encryptionAlgorithm, new byte[encryptionAlgorithm.blockSize()]);
        }

        @Override // com.assaabloy.seos.access.crypto.SymmetricKeyBc, com.assaabloy.seos.access.crypto.SymmetricKey
        public byte[] cmac(byte[] bArr) {
            return null;
        }

        @Override // com.assaabloy.seos.access.crypto.SymmetricKeyBc, com.assaabloy.seos.access.crypto.SymmetricKey
        public byte[] decrypt(byte[] bArr, byte[] bArr2, boolean z) {
            byte[] bArr3 = EMPTY_OID_AND_DIVERSIFIER;
            return Arrays.copyOf(bArr3, bArr3.length);
        }

        @Override // com.assaabloy.seos.access.crypto.SymmetricKeyBc, com.assaabloy.seos.access.crypto.SymmetricKey
        public byte[] encrypt(byte[] bArr, byte[] bArr2, boolean z) {
            return new byte[0];
        }
    }

    @Override // com.assaabloy.seos.access.auth.PrivacyKeyset
    public final byte keyReference() {
        return (byte) 0;
    }

    @Override // com.assaabloy.seos.access.auth.PrivacyKeyset
    public final SymmetricKeyPair privacyKeys(EncryptionAlgorithm encryptionAlgorithm) {
        return new SymmetricKeyPair(new GenesisSymmetricKey(), new GenesisSymmetricKey());
    }
}
