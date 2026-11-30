package com.venuenext.vncoredata.data.storage.crypto.keystore;

import android.annotation.SuppressLint;
import android.app.Application;
import android.security.keystore.KeyGenParameterSpec;
import com.venuenext.vncoredata.data.storage.database.SQLiteStorage;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class AndroidMAndHighKeyStore extends KeyStore {
    private String blockMode;
    private String encryptionPadding;

    public AndroidMAndHighKeyStore(Application application, SQLiteStorage sQLiteStorage, KeyStore.Listener listener, String str, String str2, String str3) {
        super(application, sQLiteStorage, listener, str);
        this.blockMode = str2;
        this.encryptionPadding = str3;
    }

    @SuppressLint({"NewApi"})
    private void generateKey() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(this.keyAlias, 3).setBlockModes(this.blockMode).setUserAuthenticationRequired(false).setEncryptionPaddings(this.encryptionPadding).build());
        keyGenerator.generateKey();
    }

    private SecretKey getKey(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias(str)) {
            return (SecretKey) keyStore.getKey(str, null);
        }
        return null;
    }

    @Override // com.venuenext.vncoredata.data.storage.crypto.keystore.KeyStore
    public void prepareAKSSecretKey() {
        try {
            SecretKey key = getKey(this.keyAlias);
            this.secretKey = key;
            if (key == null) {
                this.listener.onGenerateSecretKey();
                generateKey();
                this.secretKey = getKey(this.keyAlias);
            }
        } catch (Exception e) {
            onAKSSecretKeyError(e);
        }
    }
}
