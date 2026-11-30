package apptentive.com.android.encryption;

import android.security.keystore.KeyGenParameterSpec;
import apptentive.com.android.core.l;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import cb.a;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/encryption/KeyResolver23;", "Lapptentive/com/android/encryption/KeyResolver;", "<init>", "()V", "", "user", "Ljavax/crypto/SecretKey;", "getWrapperKey", "(Ljava/lang/String;)Ljavax/crypto/SecretKey;", "getKey", "()Ljavax/crypto/SecretKey;", "keyAlias", "createKey", "Lapptentive/com/android/encryption/EncryptionKey;", "resolveKey", "()Lapptentive/com/android/encryption/EncryptionKey;", "resolveMultiUserWrapperKey", "(Ljava/lang/String;)Lapptentive/com/android/encryption/EncryptionKey;", "Ljava/security/KeyStore;", "kotlin.jvm.PlatformType", "keyStore", "Ljava/security/KeyStore;", "Lcb/a;", "androidProxy$delegate", "Lkotlin/Lazy;", "getAndroidProxy", "()Lcb/a;", "androidProxy", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KeyResolver23 implements KeyResolver {

    @NotNull
    public static final String ALGORITHM = "AES";

    @NotNull
    public static final String BLOCK_MODE = "CBC";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String KEYSTORE_PROVIDER = "AndroidKeyStore";

    @NotNull
    public static final String KEY_ALIAS = "apptentive-crypto-key-SDK";
    public static final int KEY_LENGTH = 256;

    @NotNull
    public static final String PADDING = "PKCS7Padding";

    /* JADX INFO: renamed from: androidProxy$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy androidProxy;
    private final KeyStore keyStore;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lapptentive/com/android/encryption/KeyResolver23$Companion;", "", "()V", "ALGORITHM", "", "BLOCK_MODE", "KEYSTORE_PROVIDER", "KEY_ALIAS", "KEY_LENGTH", "", "PADDING", "getTransformation", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getTransformation() {
            return "AES/CBC/PKCS7Padding";
        }

        private Companion() {
        }
    }

    public KeyResolver23() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
        keyStore.load(null);
        this.keyStore = keyStore;
        this.androidProxy = LazyKt.lazy(new Function0<a>() { // from class: apptentive.com.android.encryption.KeyResolver23$androidProxy$2
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m57invoke() throws p {
                s<?> sVar = l.f7988a.b().get(a.class);
                if (sVar != null) {
                    Object obj = sVar.get();
                    if (obj != null) {
                        return (a) obj;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                }
                throw new p("Provider is not registered: " + a.class, null, 2, null);
            }
        });
    }

    private final SecretKey createKey(String keyAlias) throws EncryptionException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM, KEYSTORE_PROVIDER);
            keyGenerator.init(new KeyGenParameterSpec.Builder(keyAlias, 3).setKeySize(256).setBlockModes(BLOCK_MODE).setEncryptionPaddings(PADDING).setUserAuthenticationRequired(false).setRandomizedEncryptionRequired(false).build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "{\n            KeyGenerat…}.generateKey()\n        }");
            return secretKeyGenerateKey;
        } catch (Exception e6) {
            throw new EncryptionException("Exception thrown at the key creation", e6);
        }
    }

    private final a getAndroidProxy() {
        return (a) this.androidProxy.getValue();
    }

    private final SecretKey getKey() throws NoSuchAlgorithmException, KeyStoreException, EncryptionException, UnrecoverableEntryException {
        KeyStore.Entry entry = this.keyStore.getEntry(a.a.c(getAndroidProxy(), "com.apptentive.sdk.coreinfo", "crypto.key.alias", (String) null, 4, (Object) null), null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if ((secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null) != null) {
            SecretKey secretKey = secretKeyEntry.getSecretKey();
            Intrinsics.checkNotNullExpressionValue(secretKey, "{\n            existingKey.secretKey\n        }");
            return secretKey;
        }
        String str = KEY_ALIAS + UUID.randomUUID();
        getAndroidProxy().i("com.apptentive.sdk.coreinfo", "crypto.key.alias", str);
        return createKey(str);
    }

    private final SecretKey getWrapperKey(String user) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entry = this.keyStore.getEntry(a.a.c(getAndroidProxy(), "com.apptentive.sdk.coreinfo", user + "_crypto.key.wrapper.alias", (String) null, 4, (Object) null), null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if ((secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null) != null) {
            SecretKey secretKey = secretKeyEntry.getSecretKey();
            Intrinsics.checkNotNullExpressionValue(secretKey, "{\n            exitingKey.secretKey\n        }");
            return secretKey;
        }
        String str = KEY_ALIAS + UUID.randomUUID();
        getAndroidProxy().i("com.apptentive.sdk.coreinfo", user + "_crypto.key.wrapper.alias", str);
        return createKey(str);
    }

    @Override // apptentive.com.android.encryption.KeyResolver
    @NotNull
    public EncryptionKey resolveKey() throws EncryptionException {
        return new EncryptionKey(getKey(), INSTANCE.getTransformation());
    }

    @Override // apptentive.com.android.encryption.KeyResolver
    @NotNull
    public EncryptionKey resolveMultiUserWrapperKey(@NotNull String user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return new EncryptionKey(getWrapperKey(user), INSTANCE.getTransformation());
    }
}
