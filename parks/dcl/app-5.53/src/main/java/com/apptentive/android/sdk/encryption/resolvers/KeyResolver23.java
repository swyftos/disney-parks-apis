package com.apptentive.android.sdk.encryption.resolvers;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import com.apptentive.android.sdk.encryption.EncryptionKey;
import com.apptentive.android.sdk.util.ObjectUtils;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class KeyResolver23 implements KeyResolver {
    private static final String CIPHER_TRANSFORMATION = "AES/CBC/PKCS7Padding";
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";

    KeyResolver23() {
    }

    @Override // com.apptentive.android.sdk.encryption.resolvers.KeyResolver
    public EncryptionKey resolveKey(Context context, String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        return new EncryptionKey(resolveSecretKey(str), CIPHER_TRANSFORMATION);
    }

    private SecretKey resolveSecretKey(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKeyLoadExistingKey = loadExistingKey(str);
        return secretKeyLoadExistingKey != null ? secretKeyLoadExistingKey : generateKey(str);
    }

    private SecretKey loadExistingKey(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) ObjectUtils.as(keyStore.getEntry(str, null), KeyStore.SecretKeyEntry.class);
        if (secretKeyEntry != null) {
            return secretKeyEntry.getSecretKey();
        }
        return null;
    }

    private SecretKey generateKey(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(apptentive.com.android.encryption.KeyResolver23.ALGORITHM, "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes(apptentive.com.android.encryption.KeyResolver23.BLOCK_MODE).setEncryptionPaddings(apptentive.com.android.encryption.KeyResolver23.PADDING).setRandomizedEncryptionRequired(false).build());
        return keyGenerator.generateKey();
    }
}
