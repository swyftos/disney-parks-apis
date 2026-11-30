package com.it_nomads.fluttersecurestorage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import com.it_nomads.fluttersecurestorage.ciphers.StorageCipher;
import com.it_nomads.fluttersecurestorage.ciphers.StorageCipherFactory;
import com.it_nomads.fluttersecurestorage.crypto.EncryptedSharedPreferences;
import com.it_nomads.fluttersecurestorage.crypto.MasterKey;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class FlutterSecureStorage {
    private static final String SHARED_PREFERENCES_CONFIG_NAME = "FlutterSecureStorageConfiguration";
    private static final String TAG = "FlutterSecureStorage";
    private static final Charset charset = StandardCharsets.UTF_8;
    private FlutterSecureStorageConfig config;
    private final Context context;
    private SharedPreferences preferences;
    private StorageCipher storageCipher;
    private StorageCipherFactory storageCipherFactory;

    public FlutterSecureStorage(Context context) {
        this.context = context.getApplicationContext();
    }

    public String addPrefixToKey(String str) {
        return this.config.getSharedPreferencesKeyPrefix() + "_" + str;
    }

    public boolean containsKey(String str) {
        return this.preferences.contains(str);
    }

    public String read(String str) throws Exception {
        try {
            return readUnsafe(str);
        } catch (Exception e) {
            if (handleStorageError("read", str, e)) {
                return readUnsafe(str);
            }
            throw e;
        }
    }

    private String readUnsafe(String str) throws Exception {
        String string = this.preferences.getString(str, null);
        return (!this.config.isUseEncryptedSharedPreferences() || this.config.shouldMigrateOnAlgorithmChange()) ? decodeRawValue(string) : string;
    }

    public Map<String, String> readAll() throws Exception {
        try {
            return readAllUnsafe();
        } catch (Exception e) {
            if (handleStorageError("readAll", null, e)) {
                return readAllUnsafe();
            }
            throw e;
        }
    }

    private Map<String, String> readAllUnsafe() throws Exception {
        Map<String, ?> all = this.preferences.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains(this.config.getSharedPreferencesKeyPrefix())) {
                String strReplaceFirst = entry.getKey().replaceFirst(this.config.getSharedPreferencesKeyPrefix() + '_', "");
                if (this.config.isUseEncryptedSharedPreferences() && !this.config.shouldMigrateOnAlgorithmChange()) {
                    map.put(strReplaceFirst, (String) entry.getValue());
                } else {
                    map.put(strReplaceFirst, decodeRawValue((String) entry.getValue()));
                }
            }
        }
        return map;
    }

    public void write(String str, String str2) throws Exception {
        try {
            writeUnsafe(str, str2);
        } catch (Exception e) {
            if (handleStorageError("write", str, e)) {
                writeUnsafe(str, str2);
                return;
            }
            throw e;
        }
    }

    private void writeUnsafe(String str, String str2) throws Exception {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        if (this.config.isUseEncryptedSharedPreferences() && !this.config.shouldMigrateOnAlgorithmChange()) {
            editorEdit.putString(str, str2);
        } else {
            editorEdit.putString(str, Base64.encodeToString(this.storageCipher.encrypt(str2.getBytes(charset)), 0));
        }
        editorEdit.apply();
    }

    public void delete(String str) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public void deleteAll() {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    protected void initialize(FlutterSecureStorageConfig flutterSecureStorageConfig, final SecurePreferencesCallback<Void> securePreferencesCallback) {
        FlutterSecureStorage flutterSecureStorage;
        SecurePreferencesCallback<Void> securePreferencesCallback2;
        this.config = flutterSecureStorageConfig;
        if (this.preferences != null) {
            securePreferencesCallback.onSuccess(null);
            return;
        }
        final SharedPreferences sharedPreferences = this.context.getSharedPreferences(flutterSecureStorageConfig.getSharedPreferencesName(), 0);
        final SharedPreferences sharedPreferences2 = this.context.getSharedPreferences(SHARED_PREFERENCES_CONFIG_NAME, 0);
        Boolean encryptedPrefsMigrated = getEncryptedPrefsMigrated(sharedPreferences2);
        if (encryptedPrefsMigrated.booleanValue()) {
            flutterSecureStorage = this;
            securePreferencesCallback2 = securePreferencesCallback;
        } else {
            try {
                final SharedPreferences sharedPreferencesInitializeEncryptedSharedPreferencesManager = initializeEncryptedSharedPreferencesManager(this.context);
                try {
                    if (hasDataInEncryptedSharedPreferences(sharedPreferencesInitializeEncryptedSharedPreferencesManager)) {
                        Log.w(TAG, "Found data in EncryptedSharedPreferences (deprecated)");
                        Log.w(TAG, "EncryptedSharedPreferences is DEPRECATED and will be removed in a later version");
                        Log.w(TAG, "The Jetpack Security library has been deprecated by Google.");
                        if (!flutterSecureStorageConfig.shouldMigrateOnAlgorithmChange()) {
                            Log.w(TAG, "Data found in EncryptedSharedPreferences, but migrateOnAlgorithmChange is set to false.");
                            Log.w(TAG, "Set migrateOnAlgorithmChange=true to migrate to custom cipher storage.");
                            if (flutterSecureStorageConfig.isUseEncryptedSharedPreferences()) {
                                Log.i(TAG, "Using EncryptedSharedPreferences (migration disabled).");
                                this.preferences = sharedPreferencesInitializeEncryptedSharedPreferencesManager;
                                securePreferencesCallback.onSuccess(null);
                                return;
                            } else {
                                Log.e(TAG, "Data exists in EncryptedSharedPreferences but encryptedSharedPreferences=false and migrateOnAlgorithmChange=false.");
                                Log.e(TAG, "Either set encryptedSharedPreferences=true to use the old data, or set migrateOnAlgorithmChange=true to migrate it.");
                                securePreferencesCallback.onError(new Exception("EncryptedSharedPreferences data found but migration is disabled. Set migrateOnAlgorithmChange=true to migrate."));
                                return;
                            }
                        }
                        Log.i(TAG, "Migrating data from EncryptedSharedPreferences to custom cipher storage...");
                        if (flutterSecureStorageConfig.isUseEncryptedSharedPreferences()) {
                            Log.w(TAG, "Your data will be automatically migrated. You can safely remove encryptedSharedPreferences from your config after migration.");
                        }
                        Log.i(TAG, "Migrating data from EncryptedSharedPreferences to selected custom cipher storage...");
                        initializeStorageCipher(sharedPreferences2, new SecurePreferencesCallback<Void>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.1
                            @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                            public void onSuccess(Void r5) {
                                try {
                                    FlutterSecureStorage.this.migrateFromEncryptedSharedPreferences(sharedPreferencesInitializeEncryptedSharedPreferencesManager, sharedPreferences);
                                    FlutterSecureStorage.this.preferences = sharedPreferences;
                                    Log.i(FlutterSecureStorage.TAG, "Migration completed successfully. Now using custom cipher storage.");
                                    FlutterSecureStorage.this.setEncryptedPrefsMigrated(sharedPreferences2);
                                    securePreferencesCallback.onSuccess(null);
                                } catch (Exception e) {
                                    Log.e(FlutterSecureStorage.TAG, "Migration failed. Falling back to EncryptedSharedPreferences.", e);
                                    FlutterSecureStorage.this.preferences = sharedPreferencesInitializeEncryptedSharedPreferencesManager;
                                    securePreferencesCallback.onSuccess(null);
                                }
                            }

                            @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                            public void onError(Exception exc) {
                                Log.e(FlutterSecureStorage.TAG, "Cipher initialization failed during migration. Using EncryptedSharedPreferences.", exc);
                                FlutterSecureStorage.this.preferences = sharedPreferencesInitializeEncryptedSharedPreferencesManager;
                                securePreferencesCallback.onSuccess(null);
                            }
                        });
                        return;
                    }
                    flutterSecureStorage = this;
                    securePreferencesCallback2 = securePreferencesCallback;
                    Log.d(TAG, "No data found in EncryptedSharedPreferences.");
                    if (flutterSecureStorageConfig.isUseEncryptedSharedPreferences() && !flutterSecureStorageConfig.shouldMigrateOnAlgorithmChange()) {
                        Log.w(TAG, "Using EncryptedSharedPreferences (deprecated). Consider migrating to custom ciphers.");
                        flutterSecureStorage.preferences = sharedPreferencesInitializeEncryptedSharedPreferencesManager;
                        securePreferencesCallback2.onSuccess(null);
                        return;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e(TAG, "EncryptedSharedPreferences initialization failed. Falling back to custom ciphers.", e);
                }
            } catch (Exception e2) {
                e = e2;
                flutterSecureStorage = this;
                securePreferencesCallback2 = securePreferencesCallback;
            }
        }
        if (flutterSecureStorage.preferences == null) {
            if (flutterSecureStorageConfig.isUseEncryptedSharedPreferences() && encryptedPrefsMigrated.booleanValue()) {
                Log.i(TAG, "Data already migrated, encryptedSharedPreferences ignored and can be safely removed.");
            }
            flutterSecureStorage.preferences = sharedPreferences;
            flutterSecureStorage.initializeStorageCipher(sharedPreferences2, securePreferencesCallback2);
        }
    }

    private void initializeStorageCipher(SharedPreferences sharedPreferences, final SecurePreferencesCallback<Void> securePreferencesCallback) {
        try {
            StorageCipherFactory storageCipherFactory = new StorageCipherFactory(sharedPreferences, this.config.getPrefOptionKeyCipherAlgorithm(), this.config.getPrefOptionStorageCipherAlgorithm(), this.config);
            this.storageCipherFactory = storageCipherFactory;
            if (storageCipherFactory.requiresReEncryption()) {
                Log.w(TAG, "Algorithm changed detected.");
                handleKeyMismatch(sharedPreferences, securePreferencesCallback, null, "Algorithm changed detected");
                return;
            }
            Cipher cipher = this.storageCipherFactory.getCurrentKeyCipher(this.context).getCipher(this.context);
            boolean enforceBiometrics = this.config.getEnforceBiometrics();
            boolean zIsDeviceSecure = isDeviceSecure();
            if (cipher != null && (enforceBiometrics || zIsDeviceSecure)) {
                authenticateUser(cipher, new SecurePreferencesCallback<BiometricPrompt.AuthenticationResult>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.2
                    @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                    public void onSuccess(BiometricPrompt.AuthenticationResult authenticationResult) {
                        try {
                            FlutterSecureStorage flutterSecureStorage = FlutterSecureStorage.this;
                            flutterSecureStorage.storageCipher = flutterSecureStorage.storageCipherFactory.getCurrentStorageCipher(FlutterSecureStorage.this.context, authenticationResult.getCryptoObject().getCipher());
                            Log.d(FlutterSecureStorage.TAG, "Biometric authentication succeeded");
                        } catch (Exception e) {
                            Log.e(FlutterSecureStorage.TAG, "Failed to initialize storage cipher after authentication", e);
                            securePreferencesCallback.onError(e);
                        }
                        securePreferencesCallback.onSuccess(null);
                    }

                    @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                    public void onError(Exception exc) {
                        securePreferencesCallback.onError(exc);
                    }
                });
                return;
            }
            this.storageCipher = this.storageCipherFactory.getCurrentStorageCipher(this.context, cipher);
            securePreferencesCallback.onSuccess(null);
        } catch (InvalidKeyException e) {
            handleKeyMismatch(sharedPreferences, securePreferencesCallback, e, "Invalid key, key type incompatible with cipher");
        } catch (NoSuchAlgorithmException e2) {
            Log.e(TAG, "Cryptographic algorithm not available on this device", e2);
            securePreferencesCallback.onError(new Exception("Required cryptographic algorithm not supported by device.", e2));
        } catch (BadPaddingException e3) {
            handleKeyMismatch(sharedPreferences, securePreferencesCallback, e3, "Bad padding, wrong key for cipher algorithm");
        } catch (IllegalBlockSizeException e4) {
            handleKeyMismatch(sharedPreferences, securePreferencesCallback, e4, "Illegal block size, wrong cipher configuration");
        } catch (Exception e5) {
            Log.e(TAG, "Failed to initialize storage cipher", e5);
            securePreferencesCallback.onError(e5);
        }
    }

    private void migrateData(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, SecurePreferencesCallback<Void> securePreferencesCallback) {
        SecurePreferencesCallback<Void> securePreferencesCallback2;
        Exception exc;
        Log.i(TAG, "Starting data migration from saved to current cipher algorithms...");
        try {
            String string = this.storageCipherFactory.getSavedKeyCipher(this.context).toString();
            String prefOptionStorageCipherAlgorithm = this.config.getPrefOptionStorageCipherAlgorithm();
            boolean zIsBiometricAlgorithm = isBiometricAlgorithm(string);
            boolean zIsBiometricAlgorithm2 = isBiometricAlgorithm(prefOptionStorageCipherAlgorithm);
            if (zIsBiometricAlgorithm || zIsBiometricAlgorithm2) {
                Log.i(TAG, "Detected biometric migration: FROM=" + string + ", TO=" + prefOptionStorageCipherAlgorithm);
                securePreferencesCallback2 = securePreferencesCallback;
                try {
                    migrateBiometric(sharedPreferences, sharedPreferences2, zIsBiometricAlgorithm, zIsBiometricAlgorithm2, securePreferencesCallback2);
                    return;
                } catch (Exception e) {
                    e = e;
                }
            } else {
                try {
                    Log.i(TAG, "Detected non-biometric migration: FROM=" + string + ", TO=" + prefOptionStorageCipherAlgorithm);
                    migrateNonBiometric(sharedPreferences, sharedPreferences2, securePreferencesCallback);
                    return;
                } catch (Exception e2) {
                    exc = e2;
                    securePreferencesCallback2 = securePreferencesCallback;
                }
            }
        } catch (Exception e3) {
            e = e3;
            securePreferencesCallback2 = securePreferencesCallback;
        }
        exc = e;
        Log.e(TAG, "Failed to start migration", exc);
        securePreferencesCallback2.onError(new Exception("Migration initialization failed", exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> decryptAllWithSavedCipher(SharedPreferences sharedPreferences, StorageCipher storageCipher) throws Exception {
        HashMap map = new HashMap();
        int i = 0;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof String) && key.contains(this.config.getSharedPreferencesKeyPrefix())) {
                try {
                    map.put(key, new String(storageCipher.decrypt(Base64.decode((String) value, 0)), charset));
                    i++;
                } catch (Exception e) {
                    Log.e(TAG, "Failed to decrypt key: " + key, e);
                    throw new Exception("Failed to decrypt existing data with saved cipher for key: " + key, e);
                }
            }
        }
        Log.d(TAG, "Successfully decrypted " + i + " items with saved cipher");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void encryptAllWithCurrentCipher(Map<String, String> map, SharedPreferences sharedPreferences, StorageCipher storageCipher) throws Exception {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                editorEdit.putString(entry.getKey(), Base64.encodeToString(storageCipher.encrypt(entry.getValue().getBytes(charset)), 0));
                i++;
            } catch (Exception e) {
                Log.e(TAG, "Failed to encrypt key: " + entry.getKey(), e);
                throw new Exception("Failed to encrypt data with current cipher for key: " + entry.getKey(), e);
            }
        }
        editorEdit.apply();
        Log.d(TAG, "Successfully encrypted and saved " + i + " items with current cipher");
    }

    private boolean isBiometricAlgorithm(String str) {
        return str != null && str.contains("BIOMETRIC");
    }

    private void migrateNonBiometric(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, SecurePreferencesCallback<Void> securePreferencesCallback) {
        Log.i(TAG, "Starting non-biometric migration (no authentication required)...");
        try {
            Log.d(TAG, "Step 1/6: Initializing saved cipher...");
            StorageCipher savedStorageCipher = this.storageCipherFactory.getSavedStorageCipher(this.context, null);
            Log.d(TAG, "Step 2/6: Decrypting all data with saved cipher...");
            Map<String, String> mapDecryptAllWithSavedCipher = decryptAllWithSavedCipher(sharedPreferences2, savedStorageCipher);
            Log.d(TAG, "Step 3/6: Deleting old RSA key from Android KeyStore...");
            if (this.storageCipherFactory.changedKeyAlgorithm()) {
                try {
                    this.storageCipherFactory.getSavedKeyCipher(this.context).deleteKey();
                    savedStorageCipher.deleteKey(this.context);
                    Log.d(TAG, "Old key deleted from KeyStore");
                } catch (Exception e) {
                    Log.w(TAG, "Failed to delete old key from KeyStore (may not exist)", e);
                }
            }
            Log.d(TAG, "Step 4/6: Updating algorithm markers to current...");
            updateAlgorithmMarkers(sharedPreferences);
            Log.d(TAG, "Step 5/6: Initializing current cipher with fresh AES key...");
            StorageCipher currentStorageCipher = this.storageCipherFactory.getCurrentStorageCipher(this.context, null);
            if (mapDecryptAllWithSavedCipher.isEmpty()) {
                Log.i(TAG, "Step 6/6: No data to migrate, continuing...");
            } else {
                Log.d(TAG, "Step 6/6: Encrypting all data with current cipher...");
                encryptAllWithCurrentCipher(mapDecryptAllWithSavedCipher, sharedPreferences2, currentStorageCipher);
            }
            this.storageCipher = currentStorageCipher;
            Log.i(TAG, "Non-biometric migration completed successfully! Migrated " + mapDecryptAllWithSavedCipher.size() + " items.");
            securePreferencesCallback.onSuccess(null);
        } catch (Exception e2) {
            Log.e(TAG, "Non-biometric migration failed", e2);
            securePreferencesCallback.onError(new Exception("Non-biometric migration failed", e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAlgorithmMarkers(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        this.storageCipherFactory.storeCurrentAlgorithms(editorEdit);
        editorEdit.commit();
        Log.d(TAG, "Algorithm markers updated to current");
    }

    private void migrateBiometric(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, boolean z, boolean z2, SecurePreferencesCallback<Void> securePreferencesCallback) {
        Log.i(TAG, "Starting biometric migration (authentication required)...");
        Log.i(TAG, "Migration direction: FROM biometric=" + z + ", TO biometric=" + z2);
        try {
            if (z && !z2) {
                Log.i(TAG, "You will be prompted to authenticate with your OLD biometric settings to decrypt existing data.");
                migrateFromBiometricToNonBiometric(sharedPreferences, sharedPreferences2, securePreferencesCallback);
            } else if (!z && z2) {
                Log.i(TAG, "You will be prompted to authenticate with your NEW biometric settings to encrypt data.");
                migrateFromNonBiometricToBiometric(sharedPreferences, sharedPreferences2, securePreferencesCallback);
            } else {
                Log.i(TAG, "You will be prompted to authenticate twice (once for decrypt, once for encrypt).");
                migrateBiometricToBiometric(sharedPreferences, sharedPreferences2, securePreferencesCallback);
            }
        } catch (Exception e) {
            Log.e(TAG, "Biometric migration failed", e);
            securePreferencesCallback.onError(new Exception("Biometric migration failed", e));
        }
    }

    private void migrateFromBiometricToNonBiometric(final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final SecurePreferencesCallback<Void> securePreferencesCallback) {
        try {
            Log.d(TAG, "Step 1/6: Getting saved biometric cipher...");
            final Cipher cipher = this.storageCipherFactory.getSavedKeyCipher(this.context).getCipher(this.context);
            try {
                if (cipher != null) {
                    Log.i(TAG, "Authenticating with OLD biometric cipher to decrypt data...");
                    authenticateUser(cipher, new SecurePreferencesCallback<BiometricPrompt.AuthenticationResult>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.3
                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                        public void onSuccess(BiometricPrompt.AuthenticationResult authenticationResult) {
                            try {
                                Log.d(FlutterSecureStorage.TAG, "Step 2/6: Decrypting all data with saved biometric cipher...");
                                StorageCipher savedStorageCipher = FlutterSecureStorage.this.storageCipherFactory.getSavedStorageCipher(FlutterSecureStorage.this.context, cipher);
                                Map mapDecryptAllWithSavedCipher = FlutterSecureStorage.this.decryptAllWithSavedCipher(sharedPreferences2, savedStorageCipher);
                                Log.d(FlutterSecureStorage.TAG, "Step 3/6: Deleting old biometric AES key from Android KeyStore...");
                                if (FlutterSecureStorage.this.storageCipherFactory.changedKeyAlgorithm()) {
                                    try {
                                        FlutterSecureStorage.this.storageCipherFactory.getSavedKeyCipher(FlutterSecureStorage.this.context).deleteKey();
                                        savedStorageCipher.deleteKey(FlutterSecureStorage.this.context);
                                        Log.d(FlutterSecureStorage.TAG, "Old key deleted from KeyStore");
                                    } catch (Exception e) {
                                        Log.w(FlutterSecureStorage.TAG, "Failed to delete old key from KeyStore (may not exist)", e);
                                    }
                                }
                                Log.d(FlutterSecureStorage.TAG, "Step 4/6: Updating algorithm markers to current...");
                                FlutterSecureStorage.this.updateAlgorithmMarkers(sharedPreferences);
                                Log.d(FlutterSecureStorage.TAG, "Step 5/6: Initializing current non-biometric cipher...");
                                StorageCipher currentStorageCipher = FlutterSecureStorage.this.storageCipherFactory.getCurrentStorageCipher(FlutterSecureStorage.this.context, null);
                                Log.d(FlutterSecureStorage.TAG, "Step 6/6: Encrypting all data with current cipher...");
                                FlutterSecureStorage.this.encryptAllWithCurrentCipher(mapDecryptAllWithSavedCipher, sharedPreferences2, currentStorageCipher);
                                FlutterSecureStorage.this.storageCipher = currentStorageCipher;
                                Log.i(FlutterSecureStorage.TAG, "Biometric→Non-biometric migration completed! Data no longer requires biometric authentication.");
                                securePreferencesCallback.onSuccess(null);
                            } catch (Exception e2) {
                                Log.e(FlutterSecureStorage.TAG, "Failed to complete migration after authentication", e2);
                                securePreferencesCallback.onError(e2);
                            }
                        }

                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                        public void onError(Exception exc) {
                            Log.e(FlutterSecureStorage.TAG, "Biometric authentication failed for migration", exc);
                            securePreferencesCallback.onError(new Exception("Migration cancelled: Biometric authentication failed", exc));
                        }
                    });
                    return;
                }
                throw new Exception("Failed to get saved biometric cipher");
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        Exception exc = e;
        Log.e(TAG, "Failed to initialize biometric migration", exc);
        securePreferencesCallback.onError(exc);
    }

    private void migrateFromNonBiometricToBiometric(SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final SecurePreferencesCallback<Void> securePreferencesCallback) {
        Exception exc;
        try {
            Log.d(TAG, "Step 1/6: Decrypting all data with saved non-biometric cipher...");
            StorageCipher savedStorageCipher = this.storageCipherFactory.getSavedStorageCipher(this.context, null);
            final Map<String, String> mapDecryptAllWithSavedCipher = decryptAllWithSavedCipher(sharedPreferences2, savedStorageCipher);
            Log.d(TAG, "Step 2/6: Deleting old RSA key from Android KeyStore...");
            if (this.storageCipherFactory.changedKeyAlgorithm()) {
                try {
                    this.storageCipherFactory.getSavedKeyCipher(this.context).deleteKey();
                    savedStorageCipher.deleteKey(this.context);
                    Log.d(TAG, "Old key deleted from KeyStore");
                } catch (Exception e) {
                    try {
                        Log.w(TAG, "Failed to delete old key from KeyStore (may not exist)", e);
                    } catch (Exception e2) {
                        exc = e2;
                    }
                }
            }
            Log.d(TAG, "Step 3/6: Updating algorithm markers to current...");
            updateAlgorithmMarkers(sharedPreferences);
            Log.d(TAG, "Step 4/6: Getting current biometric cipher...");
            final Cipher cipher = this.storageCipherFactory.getCurrentKeyCipher(this.context).getCipher(this.context);
            try {
                if (cipher != null) {
                    Log.i(TAG, "Authenticating with NEW biometric cipher to encrypt data...");
                    authenticateUser(cipher, new SecurePreferencesCallback<BiometricPrompt.AuthenticationResult>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.4
                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                        public void onSuccess(BiometricPrompt.AuthenticationResult authenticationResult) {
                            try {
                                Log.d(FlutterSecureStorage.TAG, "Step 5/6: Initializing current biometric cipher...");
                                StorageCipher currentStorageCipher = FlutterSecureStorage.this.storageCipherFactory.getCurrentStorageCipher(FlutterSecureStorage.this.context, cipher);
                                Log.d(FlutterSecureStorage.TAG, "Step 6/6: Encrypting all data with current biometric cipher...");
                                FlutterSecureStorage.this.encryptAllWithCurrentCipher(mapDecryptAllWithSavedCipher, sharedPreferences2, currentStorageCipher);
                                FlutterSecureStorage.this.storageCipher = currentStorageCipher;
                                Log.i(FlutterSecureStorage.TAG, "Non-biometric→Biometric migration completed! Data now requires biometric authentication.");
                                securePreferencesCallback.onSuccess(null);
                            } catch (Exception e3) {
                                Log.e(FlutterSecureStorage.TAG, "Failed to complete migration after authentication", e3);
                                securePreferencesCallback.onError(e3);
                            }
                        }

                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                        public void onError(Exception exc2) {
                            Log.e(FlutterSecureStorage.TAG, "Biometric authentication failed for migration", exc2);
                            securePreferencesCallback.onError(new Exception("Migration cancelled: Biometric authentication failed", exc2));
                        }
                    });
                    return;
                }
                throw new Exception("Failed to get current biometric cipher");
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
        }
        exc = e;
        Log.e(TAG, "Failed to initialize biometric migration", exc);
        securePreferencesCallback.onError(exc);
    }

    private void migrateBiometricToBiometric(final SharedPreferences sharedPreferences, final SharedPreferences sharedPreferences2, final SecurePreferencesCallback<Void> securePreferencesCallback) {
        try {
            Log.d(TAG, "Step 1/7: Getting saved biometric cipher...");
            final Cipher cipher = this.storageCipherFactory.getSavedKeyCipher(this.context).getCipher(this.context);
            try {
                if (cipher != null) {
                    Log.i(TAG, "Authenticating with OLD biometric cipher to decrypt data...");
                    authenticateUser(cipher, new SecurePreferencesCallback<BiometricPrompt.AuthenticationResult>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.5
                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                        public void onSuccess(BiometricPrompt.AuthenticationResult authenticationResult) {
                            try {
                                Log.d(FlutterSecureStorage.TAG, "Step 2/7: Decrypting all data with saved biometric cipher...");
                                StorageCipher savedStorageCipher = FlutterSecureStorage.this.storageCipherFactory.getSavedStorageCipher(FlutterSecureStorage.this.context, cipher);
                                final Map mapDecryptAllWithSavedCipher = FlutterSecureStorage.this.decryptAllWithSavedCipher(sharedPreferences2, savedStorageCipher);
                                Log.d(FlutterSecureStorage.TAG, "Step 3/7: Deleting old biometric AES key from Android KeyStore...");
                                if (FlutterSecureStorage.this.storageCipherFactory.changedKeyAlgorithm()) {
                                    try {
                                        FlutterSecureStorage.this.storageCipherFactory.getSavedKeyCipher(FlutterSecureStorage.this.context).deleteKey();
                                        savedStorageCipher.deleteKey(FlutterSecureStorage.this.context);
                                        Log.d(FlutterSecureStorage.TAG, "Old key deleted from KeyStore");
                                    } catch (Exception e) {
                                        Log.w(FlutterSecureStorage.TAG, "Failed to delete old key from KeyStore (may not exist)", e);
                                    }
                                }
                                Log.d(FlutterSecureStorage.TAG, "Step 4/7: Updating algorithm markers to current...");
                                FlutterSecureStorage.this.updateAlgorithmMarkers(sharedPreferences);
                                Log.d(FlutterSecureStorage.TAG, "Step 5/7: Getting current biometric cipher...");
                                final Cipher cipher2 = FlutterSecureStorage.this.storageCipherFactory.getCurrentKeyCipher(FlutterSecureStorage.this.context).getCipher(FlutterSecureStorage.this.context);
                                if (cipher2 != null) {
                                    Log.i(FlutterSecureStorage.TAG, "Authenticating with NEW biometric cipher to encrypt data...");
                                    FlutterSecureStorage.this.authenticateUser(cipher2, new SecurePreferencesCallback<BiometricPrompt.AuthenticationResult>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.5.1
                                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                                        public void onSuccess(BiometricPrompt.AuthenticationResult authenticationResult2) {
                                            try {
                                                Log.d(FlutterSecureStorage.TAG, "Step 6/7: Initializing current biometric cipher...");
                                                StorageCipher currentStorageCipher = FlutterSecureStorage.this.storageCipherFactory.getCurrentStorageCipher(FlutterSecureStorage.this.context, cipher2);
                                                Log.d(FlutterSecureStorage.TAG, "Step 7/7: Encrypting all data with current biometric cipher...");
                                                FlutterSecureStorage.this.encryptAllWithCurrentCipher(mapDecryptAllWithSavedCipher, sharedPreferences2, currentStorageCipher);
                                                FlutterSecureStorage.this.storageCipher = currentStorageCipher;
                                                Log.i(FlutterSecureStorage.TAG, "Biometric→Biometric migration completed! Data now uses new biometric cipher.");
                                                securePreferencesCallback.onSuccess(null);
                                            } catch (Exception e2) {
                                                Log.e(FlutterSecureStorage.TAG, "Failed to complete migration after second authentication", e2);
                                                securePreferencesCallback.onError(e2);
                                            }
                                        }

                                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                                        public void onError(Exception exc) {
                                            Log.e(FlutterSecureStorage.TAG, "Second biometric authentication failed for migration", exc);
                                            securePreferencesCallback.onError(new Exception("Migration cancelled: Second biometric authentication failed", exc));
                                        }
                                    });
                                    return;
                                }
                                throw new Exception("Failed to get current biometric cipher");
                            } catch (Exception e2) {
                                Log.e(FlutterSecureStorage.TAG, "Failed after first authentication", e2);
                                securePreferencesCallback.onError(e2);
                            }
                        }

                        @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                        public void onError(Exception exc) {
                            Log.e(FlutterSecureStorage.TAG, "First biometric authentication failed for migration", exc);
                            securePreferencesCallback.onError(new Exception("Migration cancelled: First biometric authentication failed", exc));
                        }
                    });
                    return;
                }
                throw new Exception("Failed to get saved biometric cipher");
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        Exception exc = e;
        Log.e(TAG, "Failed to initialize biometric-to-biometric migration", exc);
        securePreferencesCallback.onError(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEncryptedPrefsMigrated(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("ENCRYPTED_PREFERENCES_MIGRATED", true);
        editorEdit.commit();
    }

    private Boolean getEncryptedPrefsMigrated(SharedPreferences sharedPreferences) {
        return Boolean.valueOf(sharedPreferences.getBoolean("ENCRYPTED_PREFERENCES_MIGRATED", false));
    }

    private void handleKeyMismatch(final SharedPreferences sharedPreferences, final SecurePreferencesCallback<Void> securePreferencesCallback, Exception exc, final String str) {
        Log.e(TAG, "Key mismatch detected during cipher initialization: " + str, exc);
        Log.e(TAG, "This typically occurs after an algorithm change.");
        Log.e(TAG, "Stored key cannot be decrypted with current algorithm.");
        if (this.config.shouldMigrateOnAlgorithmChange()) {
            Log.i(TAG, "migrateOnAlgorithmChange is enabled. Attempting data migration...");
            migrateData(sharedPreferences, this.context.getSharedPreferences(this.config.getSharedPreferencesName(), 0), new SecurePreferencesCallback<Void>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.6
                @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                public void onSuccess(Void r2) {
                    Log.i(FlutterSecureStorage.TAG, "Data migration completed successfully!");
                    FlutterSecureStorage.this.setEncryptedPrefsMigrated(sharedPreferences);
                    securePreferencesCallback.onSuccess(null);
                }

                @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                public void onError(Exception exc2) {
                    Log.e(FlutterSecureStorage.TAG, "Data migration failed: " + exc2.getMessage(), exc2);
                    if (FlutterSecureStorage.this.config.shouldDeleteOnFailure()) {
                        Log.w(FlutterSecureStorage.TAG, "resetOnError is enabled. Deleting all data as fallback...");
                        FlutterSecureStorage.this.deleteAllDataAndKeys(sharedPreferences, securePreferencesCallback);
                        FlutterSecureStorage.this.setEncryptedPrefsMigrated(sharedPreferences);
                    } else {
                        Log.e(FlutterSecureStorage.TAG, "Set resetOnError=true to automatically delete data after migration failure.");
                        securePreferencesCallback.onError(new Exception(String.format("Migration failed after algorithm change (%s). Enable resetOnError=true or call deleteAll().", str), exc2));
                    }
                }
            });
            return;
        }
        Log.w(TAG, "migrateOnAlgorithmChange is disabled. Skipping data migration.");
        if (this.config.shouldDeleteOnFailure()) {
            Log.w(TAG, "resetOnError is enabled. Deleting all data and keys to recover.");
            deleteAllDataAndKeys(sharedPreferences, securePreferencesCallback);
        } else {
            Log.e(TAG, "Set resetOnError=true to automatically delete data and recover.");
            Log.e(TAG, "Or set migrateOnAlgorithmChange=true to preserve data during algorithm changes.");
            securePreferencesCallback.onError(new Exception(String.format("Key mismatch after algorithm change (%s). Enable migrateOnAlgorithmChange=true to preserve data, or resetOnError=true to delete.", str), exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteAllDataAndKeys(SharedPreferences sharedPreferences, SecurePreferencesCallback<Void> securePreferencesCallback) {
        try {
            try {
                this.storageCipherFactory.getCurrentKeyCipher(this.context).deleteKey();
                Log.i(TAG, "Deleted key from AndroidKeyStore");
            } catch (Exception e) {
                Log.w(TAG, "Failed to delete key from AndroidKeyStore (may not exist)", e);
            }
            this.context.getSharedPreferences(this.config.getSharedPreferencesName(), 0).edit().clear().apply();
            Log.d(TAG, "Deleted all encrypted data");
            this.context.getSharedPreferences("FlutterSecureKeyStorage", 0).edit().clear().apply();
            Log.d(TAG, "Deleted wrapped keys from SharedPreferences");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            this.storageCipherFactory.storeCurrentAlgorithms(editorEdit);
            editorEdit.apply();
            Log.d(TAG, "Updated algorithm markers to current");
            Log.w(TAG, "All data deleted. Reinitializing with new algorithm...");
            initializeStorageCipher(sharedPreferences, securePreferencesCallback);
        } catch (Exception e2) {
            Log.e(TAG, "Failed to clean up after key mismatch", e2);
            securePreferencesCallback.onError(e2);
        }
    }

    public boolean isBiometricAvailable() {
        BiometricManager biometricManager = (BiometricManager) this.context.getSystemService(BiometricManager.class);
        return biometricManager != null && biometricManager.canAuthenticate(32783) == 0 && isDeviceSecure();
    }

    public boolean isDeviceSecure() {
        KeyguardManager keyguardManager = (KeyguardManager) this.context.getSystemService("keyguard");
        return keyguardManager != null && keyguardManager.isDeviceSecure();
    }

    private void ensureBiometricAvailable(boolean z) throws Exception {
        if (!isDeviceSecure()) {
            if (z) {
                throw new Exception("BIOMETRIC_UNAVAILABLE: Device has no PIN, pattern, password, or biometric enrolled. Please secure your device in Settings.");
            }
            Log.w(TAG, "Device has no security. Biometric authentication will be skipped (enforceBiometrics=false).");
            return;
        }
        BiometricManager biometricManager = (BiometricManager) this.context.getSystemService(BiometricManager.class);
        if (biometricManager == null) {
            if (z) {
                throw new Exception("BIOMETRIC_UNAVAILABLE: BiometricManager not available on this device");
            }
            return;
        }
        int iCanAuthenticate = biometricManager.canAuthenticate(32783);
        if (iCanAuthenticate != 0) {
            if (iCanAuthenticate != 1) {
                if (iCanAuthenticate != 11) {
                    if (iCanAuthenticate != 12) {
                        if (iCanAuthenticate != 15) {
                            if (z) {
                                throw new Exception("BIOMETRIC_UNAVAILABLE: Unknown biometric status (code: " + iCanAuthenticate + ")");
                            }
                        } else if (z) {
                            throw new Exception("BIOMETRIC_UNAVAILABLE: Security update required for biometric authentication");
                        }
                    } else if (z) {
                        throw new Exception("BIOMETRIC_UNAVAILABLE: No biometric hardware detected on this device");
                    }
                } else if (z) {
                    throw new Exception("BIOMETRIC_UNAVAILABLE: No fingerprint or face enrolled. Please enroll in Settings.");
                }
            } else if (z) {
                throw new Exception("BIOMETRIC_UNAVAILABLE: Biometric hardware temporarily unavailable");
            }
            Log.w(TAG, "Biometric check failed with code " + iCanAuthenticate + ", but continuing (enforceBiometrics=false)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authenticateUser(Cipher cipher, final SecurePreferencesCallback<BiometricPrompt.AuthenticationResult> securePreferencesCallback) throws Exception {
        ensureBiometricAvailable(this.config.getEnforceBiometrics());
        BiometricPrompt.CryptoObject cryptoObject = new BiometricPrompt.CryptoObject(cipher);
        BiometricPrompt.Builder subtitle = new BiometricPrompt.Builder(this.context).setTitle(this.config.getBiometricPromptTitle()).setSubtitle(this.config.getPrefOptionBiometricPromptSubtitle());
        subtitle.setAllowedAuthenticators(32783);
        subtitle.build().authenticate(cryptoObject, new CancellationSignal(), Executors.newSingleThreadExecutor(), new BiometricPrompt.AuthenticationCallback() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStorage.7
            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                super.onAuthenticationSucceeded(authenticationResult);
                securePreferencesCallback.onSuccess(authenticationResult);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                Log.w(FlutterSecureStorage.TAG, "Biometric authentication failed, user not recognized");
                securePreferencesCallback.onError(new Exception("Biometric authentication failed, user not recognized"));
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                super.onAuthenticationError(i, charSequence);
                Log.e(FlutterSecureStorage.TAG, "Biometric authentication error [" + i + "]: " + ((Object) charSequence));
                securePreferencesCallback.onError(new Exception("Biometric authentication error [" + i + "]: " + ((Object) charSequence)));
            }
        });
    }

    private boolean hasDataInEncryptedSharedPreferences(SharedPreferences sharedPreferences) {
        Iterator<String> it = sharedPreferences.getAll().keySet().iterator();
        while (it.hasNext()) {
            if (it.next().contains(this.config.getSharedPreferencesKeyPrefix())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void migrateFromEncryptedSharedPreferences(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) throws Exception {
        int i = 0;
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            if (value instanceof String) {
                String str = (String) value;
                if (key.contains(this.config.getSharedPreferencesKeyPrefix())) {
                    sharedPreferences2.edit().putString(key, Base64.encodeToString(this.storageCipher.encrypt(str.getBytes(charset)), 0)).apply();
                    sharedPreferences.edit().remove(key).apply();
                    i++;
                    Log.d(TAG, "Migrated key: " + key.replaceFirst(this.config.getSharedPreferencesKeyPrefix() + '_', ""));
                }
            }
        }
        Log.i(TAG, "Migration complete: " + i + " items migrated from EncryptedSharedPreferences to custom cipher storage");
    }

    private SharedPreferences initializeEncryptedSharedPreferencesManager(Context context) throws GeneralSecurityException, IOException {
        return EncryptedSharedPreferences.create(context, this.config.getSharedPreferencesName(), new MasterKey.Builder(context).setKeyGenParameterSpec(new KeyGenParameterSpec.Builder(MasterKey.DEFAULT_MASTER_KEY_ALIAS, 3).setEncryptionPaddings("NoPadding").setBlockModes("GCM").setKeySize(256).build()).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    private boolean handleStorageError(String str, String str2, Exception exc) {
        String str3;
        boolean zShouldDeleteOnFailure = this.config.shouldDeleteOnFailure();
        String str4 = str2 != null ? "key '" + str2 + "'" : "all data";
        if (zShouldDeleteOnFailure) {
            str3 = "Attempting to delete corrupted data and retry...";
        } else {
            str3 = "Set resetOnError=true to automatically delete corrupted data.";
        }
        Log.e(TAG, String.format("Storage operation '%s' failed for %s. %s", str, str4, str3), exc);
        if (!zShouldDeleteOnFailure) {
            return false;
        }
        try {
            if (str2 != null) {
                delete(str2);
            } else {
                deleteAll();
            }
            Log.w(TAG, String.format("%s completed. Retrying operation...", str2 != null ? "Data for key has been deleted" : "All data has been deleted"));
            return true;
        } catch (Exception e) {
            Log.e(TAG, String.format("Failed to %s during error handling.", str2 != null ? "delete data for key" : "delete all data"), e);
            return false;
        }
    }

    private String decodeRawValue(String str) throws Exception {
        if (str == null) {
            return null;
        }
        return new String(this.storageCipher.decrypt(Base64.decode(str, 0)), charset);
    }
}
