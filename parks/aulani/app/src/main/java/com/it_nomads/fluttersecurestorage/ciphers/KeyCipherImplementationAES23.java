package com.it_nomads.fluttersecurestorage.ciphers;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import com.it_nomads.fluttersecurestorage.FlutterSecureStorageConfig;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
class KeyCipherImplementationAES23 implements KeyCipher {
    private static final int IV_SIZE = 16;
    private static final String KEYSTORE_PROVIDER_ANDROID = "AndroidKeyStore";
    private static final int KEY_SIZE = 256;
    private static final String SHARED_PREFERENCES_KEY = "KeyStoreIV1";
    private static final String SHARED_PREFERENCES_NAME = "FlutterSecureKeyStorage";
    private static final String TAG = "AESCipher23";
    protected final FlutterSecureStorageConfig config;
    protected final Context context;
    protected final String keyAlias;

    public KeyCipherImplementationAES23(Context context, FlutterSecureStorageConfig flutterSecureStorageConfig) throws Exception {
        this.context = context;
        this.config = flutterSecureStorageConfig;
        String strCreateKeyAlias = createKeyAlias(context);
        this.keyAlias = strCreateKeyAlias;
        KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER_ANDROID);
        keyStore.load(null);
        if (keyStore.getKey(strCreateKeyAlias, null) == null) {
            generateSymmetricKey();
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipher
    public byte[] wrap(Key key) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("AES symmetric keys in AndroidKeyStore cannot wrap other keys");
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipher
    public Key unwrap(byte[] bArr, String str) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("AES symmetric keys in AndroidKeyStore cannot unwrap other keys");
    }

    protected String createKeyAlias(Context context) {
        return context.getPackageName() + ".FlutterSecureStoragePluginKey";
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipher
    public void deleteKey() throws Exception {
        KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER_ANDROID);
        keyStore.load(null);
        keyStore.deleteEntry(this.keyAlias);
        this.context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit().remove(SHARED_PREFERENCES_KEY).apply();
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.KeyCipher
    public Cipher getCipher(Context context) throws Exception {
        KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER_ANDROID);
        keyStore.load(null);
        Key key = keyStore.getKey(this.keyAlias, null);
        if (key == null) {
            generateSymmetricKey();
            return getEncryptionCipher(context, keyStore.getKey(this.keyAlias, null));
        }
        return getEncryptionCipher(context, key);
    }

    public Cipher getEncryptionCipher(Context context, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0);
        String string = sharedPreferences.getString(SHARED_PREFERENCES_KEY, null);
        if (string != null) {
            cipher.init(2, key, new GCMParameterSpec(128, Base64.decode(string, 0)));
            return cipher;
        }
        cipher.init(1, key);
        byte[] iv = cipher.getIV();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(SHARED_PREFERENCES_KEY, Base64.encodeToString(iv, 0));
        editorEdit.apply();
        return cipher;
    }

    protected boolean isStrongBoxAvailable() {
        return this.context.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore");
    }

    protected boolean isDeviceSecure() {
        KeyguardManager keyguardManager = (KeyguardManager) this.context.getSystemService("keyguard");
        return keyguardManager != null && keyguardManager.isDeviceSecure();
    }

    public void generateSymmetricKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", KEYSTORE_PROVIDER_ANDROID);
        boolean zIsDeviceSecure = isDeviceSecure();
        if (this.config.getEnforceBiometrics() && !zIsDeviceSecure) {
            throw new Exception("BIOMETRIC_UNAVAILABLE: Biometric enforcement enabled but device has no PIN, pattern, password, or biometric enrolled. Cannot generate secure key.");
        }
        if (!zIsDeviceSecure) {
            Log.w(TAG, "Device has no PIN/biometric security. Generating key without user authentication requirement (enforceBiometrics=false).");
        }
        KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(this.keyAlias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256);
        if (zIsDeviceSecure) {
            keySize.setUserAuthenticationRequired(true);
            keySize.setUserAuthenticationParameters(0, 3);
            keySize.setInvalidatedByBiometricEnrollment(true);
        } else {
            keySize.setUserAuthenticationRequired(false);
        }
        keySize.setUnlockedDeviceRequired(true);
        if (!isStrongBoxAvailable()) {
            Log.w(TAG, "StrongBox requested but not available on this device. Using standard TEE.");
        } else {
            keySize.setIsStrongBoxBacked(true);
            Log.d(TAG, "StrongBox is available and enabled for biometric key");
        }
        try {
            keyGenerator.init(keySize.build());
            keyGenerator.generateKey();
        } catch (Exception e) {
            if (isStrongBoxAvailable()) {
                Log.w(TAG, " Key generation failed with StrongBox. Retrying without StrongBox.", e);
                KeyGenParameterSpec.Builder unlockedDeviceRequired = new KeyGenParameterSpec.Builder(this.keyAlias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setUnlockedDeviceRequired(true);
                if (zIsDeviceSecure) {
                    unlockedDeviceRequired.setUserAuthenticationRequired(true);
                    unlockedDeviceRequired.setUserAuthenticationParameters(0, 3);
                    unlockedDeviceRequired.setInvalidatedByBiometricEnrollment(true);
                }
                keyGenerator.init(unlockedDeviceRequired.build());
                keyGenerator.generateKey();
                Log.d(TAG, "Key generation succeeded without StrongBox");
                return;
            }
            throw e;
        }
    }

    private void configureLegacyAuth(KeyGenParameterSpec.Builder builder) {
        builder.setUserAuthenticationValidityDurationSeconds(-1);
    }
}
