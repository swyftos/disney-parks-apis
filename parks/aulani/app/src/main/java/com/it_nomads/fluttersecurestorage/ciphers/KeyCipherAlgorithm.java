package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import com.it_nomads.fluttersecurestorage.FlutterSecureStorageConfig;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
enum KeyCipherAlgorithm {
    RSA_ECB_PKCS1Padding(new KeyCipherFunction() { // from class: com.it_nomads.fluttersecurestorage.ciphers.KeyCipherAlgorithm$$ExternalSyntheticLambda0
        @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipherFunction
        public final KeyCipher apply(Context context, FlutterSecureStorageConfig flutterSecureStorageConfig) {
            return new KeyCipherImplementationRSA18(context, flutterSecureStorageConfig);
        }
    }, 1),
    RSA_ECB_OAEPwithSHA_256andMGF1Padding(new KeyCipherFunction() { // from class: com.it_nomads.fluttersecurestorage.ciphers.KeyCipherAlgorithm$$ExternalSyntheticLambda1
        @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipherFunction
        public final KeyCipher apply(Context context, FlutterSecureStorageConfig flutterSecureStorageConfig) {
            return new KeyCipherImplementationRSAOAEP(context, flutterSecureStorageConfig);
        }
    }, 23),
    AES_GCM_NoPadding(new KeyCipherFunction() { // from class: com.it_nomads.fluttersecurestorage.ciphers.KeyCipherAlgorithm$$ExternalSyntheticLambda2
        @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipherFunction
        public final KeyCipher apply(Context context, FlutterSecureStorageConfig flutterSecureStorageConfig) {
            return new KeyCipherImplementationAES23(context, flutterSecureStorageConfig);
        }
    }, 23);

    final KeyCipherFunction keyCipher;
    final int minVersionCode;

    KeyCipherAlgorithm(KeyCipherFunction keyCipherFunction, int i) {
        this.keyCipher = keyCipherFunction;
        this.minVersionCode = i;
    }

    public static KeyCipherAlgorithm fromString(String str) {
        if ("AES_GCM_NoPadding_BIOMETRIC".equals(str)) {
            return AES_GCM_NoPadding;
        }
        return valueOf(str);
    }
}
