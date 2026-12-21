package apptentive.com.android.encryption;

import android.security.keystore.KeyGenParameterSpec;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.UUID;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyResolver23.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u000fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/encryption/KeyResolver23;", "Lapptentive/com/android/encryption/KeyResolver;", "()V", "androidProxy", "Lapptentive/com/android/platform/AndroidSharedPrefDataStore;", "getAndroidProxy", "()Lapptentive/com/android/platform/AndroidSharedPrefDataStore;", "androidProxy$delegate", "Lkotlin/Lazy;", "keyStore", "Ljava/security/KeyStore;", "kotlin.jvm.PlatformType", "createKey", "Ljavax/crypto/SecretKey;", "keyAlias", "", "getKey", "getWrapperKey", "user", "resolveKey", "Lapptentive/com/android/encryption/EncryptionKey;", "resolveMultiUserWrapperKey", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KeyResolver23 implements KeyResolver {
    public static final String ALGORITHM = "AES";
    public static final String BLOCK_MODE = "CBC";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    public static final String KEY_ALIAS = "apptentive-crypto-key-SDK";
    public static final int KEY_LENGTH = 256;
    public static final String PADDING = "PKCS7Padding";

    /* JADX INFO: renamed from: androidProxy$delegate, reason: from kotlin metadata */
    private final Lazy androidProxy;
    private final KeyStore keyStore;

    public KeyResolver23() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
        keyStore.load(null);
        this.keyStore = keyStore;
        this.androidProxy = LazyKt.lazy(new Function0<AndroidSharedPrefDataStore>() { // from class: apptentive.com.android.encryption.KeyResolver23$androidProxy$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AndroidSharedPrefDataStore m3060invoke() throws MissingProviderException {
                Provider<?> provider = DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
                if (provider == null) {
                    throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, null, 2, null);
                }
                Object obj = provider.get();
                if (obj != null) {
                    return (AndroidSharedPrefDataStore) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
        });
    }

    private final AndroidSharedPrefDataStore getAndroidProxy() {
        return (AndroidSharedPrefDataStore) this.androidProxy.getValue();
    }

    @Override // apptentive.com.android.encryption.KeyResolver
    public EncryptionKey resolveKey() throws EncryptionException {
        return new EncryptionKey(getKey(), INSTANCE.getTransformation());
    }

    @Override // apptentive.com.android.encryption.KeyResolver
    public EncryptionKey resolveMultiUserWrapperKey(String user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return new EncryptionKey(getWrapperKey(user), INSTANCE.getTransformation());
    }

    private final SecretKey getWrapperKey(String user) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entry = this.keyStore.getEntry(AndroidSharedPrefDataStore.DefaultImpls.getString$default(getAndroidProxy(), "com.apptentive.sdk.coreinfo", user + "_crypto.key.wrapper.alias", (String) null, 4, (Object) null), null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if ((secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null) == null) {
            String str = KEY_ALIAS + UUID.randomUUID();
            getAndroidProxy().putString("com.apptentive.sdk.coreinfo", user + "_crypto.key.wrapper.alias", str);
            return createKey(str);
        }
        SecretKey secretKey = secretKeyEntry.getSecretKey();
        Intrinsics.checkNotNullExpressionValue(secretKey, "{\n            exitingKey.secretKey\n        }");
        return secretKey;
    }

    private final SecretKey getKey() throws NoSuchAlgorithmException, KeyStoreException, EncryptionException, UnrecoverableEntryException {
        KeyStore.Entry entry = this.keyStore.getEntry(AndroidSharedPrefDataStore.DefaultImpls.getString$default(getAndroidProxy(), "com.apptentive.sdk.coreinfo", "crypto.key.alias", (String) null, 4, (Object) null), null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if ((secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null) == null) {
            String str = KEY_ALIAS + UUID.randomUUID();
            getAndroidProxy().putString("com.apptentive.sdk.coreinfo", "crypto.key.alias", str);
            return createKey(str);
        }
        SecretKey secretKey = secretKeyEntry.getSecretKey();
        Intrinsics.checkNotNullExpressionValue(secretKey, "{\n            existingKey.secretKey\n        }");
        return secretKey;
    }

    private final SecretKey createKey(String keyAlias) throws EncryptionException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM, KEYSTORE_PROVIDER);
            keyGenerator.init(new KeyGenParameterSpec.Builder(keyAlias, 3).setKeySize(KEY_LENGTH).setBlockModes(BLOCK_MODE).setEncryptionPaddings(PADDING).setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(false).build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "{\n            KeyGenerat…}.generateKey()\n        }");
            return secretKeyGenerateKey;
        } catch (Exception e) {
            throw new EncryptionException("Exception thrown at the key creation", e);
        }
    }

    /* JADX INFO: compiled from: KeyResolver23.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lapptentive/com/android/encryption/KeyResolver23$Companion;", "", "()V", "ALGORITHM", "", "BLOCK_MODE", "KEYSTORE_PROVIDER", "KEY_ALIAS", "KEY_LENGTH", "", "PADDING", "getTransformation", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTransformation() {
            return "AES/CBC/PKCS7Padding";
        }
    }
}
