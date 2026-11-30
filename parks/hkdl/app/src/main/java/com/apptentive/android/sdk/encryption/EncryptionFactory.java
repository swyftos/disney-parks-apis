package com.apptentive.android.sdk.encryption;

import com.apptentive.android.sdk.Encryption;
import com.apptentive.android.sdk.util.ObjectUtils;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class EncryptionFactory {
    public static final Encryption NULL = new NullEncryption();

    private static class NullEncryption implements Encryption {
        private NullEncryption() {
        }

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] decrypt(byte[] bArr) {
            return bArr;
        }

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] encrypt(byte[] bArr) {
            return bArr;
        }
    }

    private static class NullSafeEncryption implements Encryption {
        private final Encryption target;

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] decrypt(byte[] bArr) throws EncryptionException {
            return ObjectUtils.isNullOrEmpty(bArr) ? bArr : this.target.decrypt(bArr);
        }

        @Override // com.apptentive.android.sdk.Encryption
        public byte[] encrypt(byte[] bArr) throws EncryptionException {
            return ObjectUtils.isNullOrEmpty(bArr) ? bArr : this.target.encrypt(bArr);
        }

        private NullSafeEncryption(Encryption encryption) {
            if (encryption == null) {
                throw new IllegalArgumentException("Target is null");
            }
            this.target = encryption;
        }
    }

    public static Encryption createEncryption(String str, String str2) {
        return createEncryption(new EncryptionKey(str, str2));
    }

    public static Encryption wrapNullSafe(Encryption encryption) {
        if (encryption != null) {
            return new NullSafeEncryption(encryption);
        }
        throw new IllegalArgumentException("Encryption is null");
    }

    public static Encryption createEncryption(EncryptionKey encryptionKey) {
        if (encryptionKey.isNull()) {
            return NULL;
        }
        EncryptionKey.Transformation transformation = EncryptionKey.Transformation.parse(encryptionKey.getTransformation());
        String str = transformation.algorithm;
        String str2 = transformation.mode;
        if (str.equals("AES") && str2.equals("CBC")) {
            return new AesCBCEncryption(encryptionKey.getSecretKey(), encryptionKey.getTransformation());
        }
        throw new IllegalArgumentException("Unsupported transformation: '" + transformation + "'");
    }
}
