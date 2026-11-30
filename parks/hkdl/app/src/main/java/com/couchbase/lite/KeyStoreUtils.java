package com.couchbase.lite;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
        if (entry != null) {
            keyStore.setEntry(str3, entry, null);
            return;
        }
        throw new KeyStoreException("There is no entry in this keystore for alias: " + str3);
    }
}
