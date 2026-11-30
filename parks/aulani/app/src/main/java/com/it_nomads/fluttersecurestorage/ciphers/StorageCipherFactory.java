package com.it_nomads.fluttersecurestorage.ciphers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.it_nomads.fluttersecurestorage.FlutterSecureStorageConfig;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class StorageCipherFactory {
    private static final KeyCipherAlgorithm DEFAULT_KEY_ALGORITHM = KeyCipherAlgorithm.RSA_ECB_PKCS1Padding;
    private static final StorageCipherAlgorithm DEFAULT_STORAGE_ALGORITHM = StorageCipherAlgorithm.AES_CBC_PKCS7Padding;
    private static final String ELEMENT_PREFERENCES_ALGORITHM_KEY = "FlutterSecureSAlgorithmKey";
    private static final String ELEMENT_PREFERENCES_ALGORITHM_PREFIX = "FlutterSecureSAlgorithm";
    private static final String ELEMENT_PREFERENCES_ALGORITHM_STORAGE = "FlutterSecureSAlgorithmStorage";
    private final FlutterSecureStorageConfig config;
    private final KeyCipherAlgorithm currentKeyAlgorithm;
    private final StorageCipherAlgorithm currentStorageAlgorithm;
    private final KeyCipherAlgorithm savedKeyAlgorithm;
    private final StorageCipherAlgorithm savedStorageAlgorithm;

    public StorageCipherFactory(SharedPreferences sharedPreferences, String str, String str2, FlutterSecureStorageConfig flutterSecureStorageConfig) {
        this.config = flutterSecureStorageConfig;
        String string = sharedPreferences.getString(ELEMENT_PREFERENCES_ALGORITHM_KEY, null);
        String string2 = sharedPreferences.getString(ELEMENT_PREFERENCES_ALGORITHM_STORAGE, null);
        if (string == null || string2 == null) {
            this.savedKeyAlgorithm = DEFAULT_KEY_ALGORITHM;
            this.savedStorageAlgorithm = DEFAULT_STORAGE_ALGORITHM;
        } else {
            this.savedKeyAlgorithm = KeyCipherAlgorithm.fromString(string);
            this.savedStorageAlgorithm = StorageCipherAlgorithm.fromString(string2);
        }
        StorageCipherAlgorithm storageCipherAlgorithmFromString = StorageCipherAlgorithm.fromString(str2);
        this.currentStorageAlgorithm = storageCipherAlgorithmFromString.minVersionCode > Build.VERSION.SDK_INT ? DEFAULT_STORAGE_ALGORITHM : storageCipherAlgorithmFromString;
        KeyCipherAlgorithm keyCipherAlgorithmFromString = KeyCipherAlgorithm.fromString(str);
        this.currentKeyAlgorithm = keyCipherAlgorithmFromString.minVersionCode > Build.VERSION.SDK_INT ? DEFAULT_KEY_ALGORITHM : keyCipherAlgorithmFromString;
        if (string == null || string2 == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            storeCurrentAlgorithms(editorEdit);
            editorEdit.apply();
        }
    }

    public boolean requiresReEncryption() {
        return (this.savedKeyAlgorithm == this.currentKeyAlgorithm && this.savedStorageAlgorithm == this.currentStorageAlgorithm) ? false : true;
    }

    public boolean changedKeyAlgorithm() {
        return this.savedKeyAlgorithm != this.currentKeyAlgorithm;
    }

    public StorageCipher getSavedStorageCipher(Context context, Cipher cipher) throws Exception {
        return createStorageCipher(context, this.savedKeyAlgorithm.keyCipher.apply(context, this.config), cipher, this.savedStorageAlgorithm);
    }

    public StorageCipher getCurrentStorageCipher(Context context, Cipher cipher) throws Exception {
        return createStorageCipher(context, this.currentKeyAlgorithm.keyCipher.apply(context, this.config), cipher, this.currentStorageAlgorithm);
    }

    private StorageCipher createStorageCipher(Context context, KeyCipher keyCipher, Cipher cipher, StorageCipherAlgorithm storageCipherAlgorithm) throws Exception {
        if (storageCipherAlgorithm == StorageCipherAlgorithm.AES_GCM_NoPadding) {
            if (isKeyStoreKeyCipher(keyCipher)) {
                return new StorageCipherImplementationAES23(context, keyCipher, cipher);
            }
            return new StorageCipherImplementationGCM(context, keyCipher, cipher);
        }
        if (storageCipherAlgorithm.storageCipher == null) {
            throw new Exception("No implementation available for algorithm: " + storageCipherAlgorithm.name());
        }
        return storageCipherAlgorithm.storageCipher.apply(context, keyCipher, cipher);
    }

    private boolean isKeyStoreKeyCipher(KeyCipher keyCipher) {
        return keyCipher instanceof KeyCipherImplementationAES23;
    }

    public KeyCipher getCurrentKeyCipher(Context context) throws Exception {
        return this.currentKeyAlgorithm.keyCipher.apply(context, this.config);
    }

    public KeyCipher getSavedKeyCipher(Context context) throws Exception {
        return this.savedKeyAlgorithm.keyCipher.apply(context, this.config);
    }

    public void storeCurrentAlgorithms(SharedPreferences.Editor editor) {
        editor.putString(ELEMENT_PREFERENCES_ALGORITHM_KEY, this.currentKeyAlgorithm.name());
        editor.putString(ELEMENT_PREFERENCES_ALGORITHM_STORAGE, this.currentStorageAlgorithm.name());
    }
}
