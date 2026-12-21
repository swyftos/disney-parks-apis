package com.go.disney.disneycruise.util;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class KeyStoreHelper {
    public static final String TAG = "KeyStoreHelper";
    private final AppMetricsHelper appMetricsHelper;
    private final KeyStore keyStore;
    private final KeyGenParameterSpec spec;

    @Inject
    public KeyStoreHelper(KeyStore keyStore, KeyGenParameterSpec keyGenParameterSpec, AppMetricsHelper appMetricsHelper) {
        this.keyStore = keyStore;
        this.spec = keyGenParameterSpec;
        this.appMetricsHelper = appMetricsHelper;
    }

    private void createKey() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(this.spec);
            keyGenerator.generateKey();
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e) {
            LogInstrumentation.e(TAG, "createKey failed with error: " + e.getMessage());
            this.appMetricsHelper.recordHandledException(e);
        }
    }

    private Key getSecretKey() {
        try {
            return this.keyStore.getKey("DCL-V3", null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException e) {
            LogInstrumentation.e(TAG, "initializeKeyPair failed with error: " + e.getMessage());
            this.appMetricsHelper.recordHandledException(e);
            return null;
        }
    }

    private boolean isKeySigned() {
        try {
            return this.keyStore.containsAlias("DCL-V3");
        } catch (KeyStoreException e) {
            e.printStackTrace();
            this.appMetricsHelper.recordHandledException(e);
            return false;
        }
    }

    public synchronized String encrypt(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher;
        try {
            if (!isKeySigned()) {
                createKey();
            }
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, getSecretKey());
        } catch (Throwable th) {
            throw th;
        }
        return (Base64.encodeToString(cipher.getIV(), 0) + "]") + Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
    }

    public synchronized String decrypt(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher;
        String str2;
        try {
            if (!isKeySigned()) {
                createKey();
            }
            String[] strArrSplit = str.split("]");
            if (strArrSplit.length == 2) {
                cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String str3 = strArrSplit[0];
                str2 = strArrSplit[1];
                cipher.init(2, getSecretKey(), new GCMParameterSpec(128, Base64.decode(str3, 0)));
            } else {
                throw new IllegalArgumentException("Passed data is incorrect. There was no IV specified with it.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return new String(cipher.doFinal(Base64.decode(str2, 0)), StandardCharsets.UTF_8);
    }
}
