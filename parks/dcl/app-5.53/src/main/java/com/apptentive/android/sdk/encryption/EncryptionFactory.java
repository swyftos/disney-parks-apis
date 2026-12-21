package com.apptentive.android.sdk.encryption;

import apptentive.com.android.encryption.KeyResolver23;
import com.apptentive.android.sdk.Encryption;
import com.apptentive.android.sdk.util.ObjectUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class EncryptionFactory {
    public static final Encryption NULL = new NullEncryption();

    public static Encryption wrapNullSafe(Encryption encryption) {
        if (encryption == null) {
            throw new IllegalArgumentException("Encryption is null");
        }
        return new NullSafeEncryption(encryption);
    }

    public static Encryption createEncryption(String str, String str2) {
        return createEncryption(new EncryptionKey(str, str2));
    }

    public static Encryption createEncryption(EncryptionKey encryptionKey) {
        if (encryptionKey.isNull()) {
            return NULL;
        }
        EncryptionKey.Transformation transformation = EncryptionKey.Transformation.parse(encryptionKey.getTransformation());
        String str = transformation.algorithm;
        String str2 = transformation.mode;
        if (str.equals(KeyResolver23.ALGORITHM) && str2.equals(KeyResolver23.BLOCK_MODE)) {
            return new AesCBCEncryption(encryptionKey.getSecretKey(), encryptionKey.getTransformation());
        }
        throw new IllegalArgumentException("Unsupported transformation: '" + transformation + "'");
    }

    private static class NullEncryption implements Encryption {
        @Override // com.apptentive.android.sdk.Encryption
        public byte[] decrypt(byte[] bArr) {
            return bArr;
        }

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] encrypt(byte[] bArr) {
            return bArr;
        }

        private NullEncryption() {
        }
    }

    private static class NullSafeEncryption implements Encryption {
        private final Encryption target;

        private NullSafeEncryption(Encryption encryption) {
            if (encryption == null) {
                throw new IllegalArgumentException("Target is null");
            }
            this.target = encryption;
        }

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] encrypt(byte[] bArr) throws EncryptionException {
            return ObjectUtils.isNullOrEmpty(bArr) ? bArr : this.target.encrypt(bArr);
        }

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] decrypt(byte[] bArr) throws EncryptionException {
            return ObjectUtils.isNullOrEmpty(bArr) ? bArr : this.target.decrypt(bArr);
        }
    }
}
