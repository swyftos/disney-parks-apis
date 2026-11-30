package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
enum StorageCipherAlgorithm {
    AES_CBC_PKCS7Padding(new StorageCipherFunction() { // from class: com.it_nomads.fluttersecurestorage.ciphers.StorageCipherAlgorithm$$ExternalSyntheticLambda0
        @Override // com.it_nomads.fluttersecurestorage.ciphers.StorageCipherFunction
        public final StorageCipher apply(Context context, KeyCipher keyCipher, Cipher cipher) {
            return new StorageCipherImplementationAES18(context, keyCipher, cipher);
        }
    }, 1),
    AES_GCM_NoPadding(null, 23);

    final int minVersionCode;
    final StorageCipherFunction storageCipher;

    StorageCipherAlgorithm(StorageCipherFunction storageCipherFunction, int i) {
        this.storageCipher = storageCipherFunction;
        this.minVersionCode = i;
    }

    public static StorageCipherAlgorithm fromString(String str) {
        if ("AES_GCM_NoPadding_BIOMETRIC".equals(str)) {
            return AES_GCM_NoPadding;
        }
        return valueOf(str);
    }
}
