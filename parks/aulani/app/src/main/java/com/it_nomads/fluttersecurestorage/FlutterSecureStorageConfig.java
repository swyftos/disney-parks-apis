package com.it_nomads.fluttersecurestorage;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class FlutterSecureStorageConfig {
    private static final String DEFAULT_BIOMETRIC_PROMPT_SUBTITLE = "Use biometrics or device credentials";
    private static final String DEFAULT_BIOMETRIC_PROMPT_TITLE = "Authenticate to access";
    private static final String DEFAULT_KEY_CIPHER_ALGORITHM = "RSA_ECB_PKCS1Padding";
    private static final String DEFAULT_KEY_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";
    private static final String DEFAULT_PREF_NAME = "FlutterSecureStorage";
    private static final String DEFAULT_STORAGE_CIPHER_ALGORITHM = "AES_GCM_NoPadding";
    public static final String PREF_OPTION_BIOMETRIC_PROMPT_SUBTITLE = "prefOptionBiometricPromptSubtitle";
    public static final String PREF_OPTION_BIOMETRIC_PROMPT_TITLE = "prefOptionBiometricPromptTitle";
    public static final String PREF_OPTION_DELETE_ON_FAILURE = "resetOnError";
    public static final String PREF_OPTION_ENCRYPTED_SHARED_PREFERENCES = "encryptedSharedPreferences";
    public static final String PREF_OPTION_ENFORCE_BIOMETRICS = "enforceBiometrics";
    public static final String PREF_OPTION_KEY_CIPHER_ALGORITHM = "keyCipherAlgorithm";
    public static final String PREF_OPTION_MIGRATE_ON_ALGORITHM_CHANGE = "migrateOnAlgorithmChange";
    public static final String PREF_OPTION_NAME = "sharedPreferencesName";
    public static final String PREF_OPTION_PREFIX = "preferencesKeyPrefix";
    public static final String PREF_OPTION_STORAGE_CIPHER_ALGORITHM = "storageCipherAlgorithm";
    private final String biometricPromptSubtitle;
    private final String biometricPromptTitle;
    private final boolean deleteOnFailure;
    private final boolean enforceBiometrics;
    private final String keyCipherAlgorithm;
    private final boolean migrateOnAlgorithmChange;
    private final String sharedPreferencesKeyPrefix;
    private final String sharedPreferencesName;
    private final String storageCipherAlgorithm;
    private final boolean useEncryptedSharedPreferences;
    private static final Boolean DEFAULT_DELETE_ON_FAILURE = false;
    private static final Boolean DEFAULT_MIGRATE_ON_ALGORITHM_CHANGE = true;
    private static final Boolean DEFAULT_ENCRYPTED_SHARED_PREFERENCES = false;
    private static final Boolean DEFAULT_ENFORCE_BIOMETRICS = false;

    public FlutterSecureStorageConfig(Map<String, Object> map) {
        this.sharedPreferencesName = getStringOption(map, PREF_OPTION_NAME, DEFAULT_PREF_NAME);
        this.sharedPreferencesKeyPrefix = getStringOption(map, PREF_OPTION_PREFIX, DEFAULT_KEY_PREFIX);
        this.deleteOnFailure = getBooleanOption(map, PREF_OPTION_DELETE_ON_FAILURE, DEFAULT_DELETE_ON_FAILURE.booleanValue());
        this.migrateOnAlgorithmChange = getBooleanOption(map, PREF_OPTION_MIGRATE_ON_ALGORITHM_CHANGE, DEFAULT_MIGRATE_ON_ALGORITHM_CHANGE.booleanValue());
        this.useEncryptedSharedPreferences = getBooleanOption(map, PREF_OPTION_ENCRYPTED_SHARED_PREFERENCES, DEFAULT_ENCRYPTED_SHARED_PREFERENCES.booleanValue());
        this.enforceBiometrics = getBooleanOption(map, PREF_OPTION_ENFORCE_BIOMETRICS, DEFAULT_ENFORCE_BIOMETRICS.booleanValue());
        this.biometricPromptTitle = getStringOption(map, PREF_OPTION_BIOMETRIC_PROMPT_TITLE, DEFAULT_BIOMETRIC_PROMPT_TITLE);
        this.biometricPromptSubtitle = getStringOption(map, PREF_OPTION_BIOMETRIC_PROMPT_SUBTITLE, DEFAULT_BIOMETRIC_PROMPT_SUBTITLE);
        this.storageCipherAlgorithm = getStringOption(map, PREF_OPTION_STORAGE_CIPHER_ALGORITHM, DEFAULT_STORAGE_CIPHER_ALGORITHM);
        this.keyCipherAlgorithm = getStringOption(map, PREF_OPTION_KEY_CIPHER_ALGORITHM, DEFAULT_KEY_CIPHER_ALGORITHM);
    }

    private String getStringOption(Map<String, Object> map, String str, String str2) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!str3.isEmpty()) {
                    return str3;
                }
            }
        }
        return str2;
    }

    private boolean getBooleanOption(Map<String, Object> map, String str, boolean z) {
        Object obj = map.get(str);
        return obj instanceof String ? Boolean.parseBoolean((String) obj) : z;
    }

    public String getSharedPreferencesName() {
        return this.sharedPreferencesName;
    }

    public String getSharedPreferencesKeyPrefix() {
        return this.sharedPreferencesKeyPrefix;
    }

    public boolean shouldDeleteOnFailure() {
        return this.deleteOnFailure;
    }

    public boolean shouldMigrateOnAlgorithmChange() {
        return this.migrateOnAlgorithmChange;
    }

    public boolean isUseEncryptedSharedPreferences() {
        return this.useEncryptedSharedPreferences;
    }

    public boolean getEnforceBiometrics() {
        return this.enforceBiometrics;
    }

    public String getBiometricPromptTitle() {
        return this.biometricPromptTitle;
    }

    public String getPrefOptionBiometricPromptSubtitle() {
        return this.biometricPromptSubtitle;
    }

    public String getPrefOptionStorageCipherAlgorithm() {
        return this.storageCipherAlgorithm;
    }

    public String getPrefOptionKeyCipherAlgorithm() {
        return this.keyCipherAlgorithm;
    }

    public String toString() {
        return "FlutterSecureStorageConfig{sharedPreferencesName='" + this.sharedPreferencesName + "', sharedPreferencesKeyPrefix='" + this.sharedPreferencesKeyPrefix + "', deleteOnFailure=" + this.deleteOnFailure + ", migrateOnAlgorithmChange=" + this.migrateOnAlgorithmChange + ", enforceBiometrics=" + this.enforceBiometrics + '}';
    }
}
