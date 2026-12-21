package com.couchbase.lite;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class KeyStoreUtils {
    public static final String ANDROID_KEY_STORE = "AndroidKeyStore";

    private KeyStoreUtils() {
    }

    public static void importEntry(String str, InputStream inputStream, char[] cArr, String str2, char[] cArr2, String str3) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
        keyStore.load(null);
        KeyStore.PasswordProtection passwordProtection = cArr2 == null ? null : new KeyStore.PasswordProtection(cArr2);
        KeyStore keyStore2 = KeyStore.getInstance(str);
        keyStore2.load(inputStream, cArr);
        KeyStore.Entry entry = keyStore2.getEntry(str2, passwordProtection);
        if (entry == null) {
            throw new KeyStoreException("There is no entry in this keystore for alias: " + str3);
        }
        keyStore.setEntry(str3, entry, null);
    }
}
