package com.disney.wdpro.locationservices.location_regions.security;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoResult;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoWorker;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.RSACryptoWorker;
import com.google.android.gms.vision.barcode.Barcode;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Calendar;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import javax.inject.Singleton;
import javax.security.auth.x500.X500Principal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u0016H\u0097@¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\u000e\u0010 \u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0017J\u000e\u0010!\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0017J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0002R\u0016\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManagerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "sharedPrefs", "Landroid/content/SharedPreferences;", "rsaCryptoWorker", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoWorker;", "keyStore", "Ljava/security/KeyStore;", "aesKey", "Ljava/security/Key;", "aesIV", "Ljavax/crypto/spec/IvParameterSpec;", "encodeAsBase64String", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "initialize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkForKeys", "generateAESKey", "Ljavax/crypto/SecretKey;", "generateAESIV", "generateRSAKeyPair", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getKey", "getFixedIV", "getDecryptedKeyFromSharedPrefs", "getDecryptedIVFromSharedPrefs", "getRSAKeyPair", "Ljava/security/KeyPair;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KeyStoreManagerImpl implements KeyStoreManager {

    @NotNull
    private static final String AES_IV_ALIAS = "aes_iv_alias";

    @NotNull
    private static final String AES_KEY_ALIAS = "aes_key_alias";

    @NotNull
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";

    @NotNull
    private static final String KEYSTORE_ALIAS = "disney-location-services-db";

    @NotNull
    private static final String RSA_ALGORITHM = "RSA";

    @NotNull
    private static final String SHARED_PREF_NAME = "disney-location-location-regions-keys";
    private IvParameterSpec aesIV;
    private Key aesKey;
    private final Context appContext;
    private KeyStore keyStore;

    @NotNull
    private final CryptoWorker rsaCryptoWorker;
    private final SharedPreferences sharedPrefs;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl$getDecryptedIVFromSharedPrefs$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl", f = "KeyStoreManager.kt", i = {0, 0, 0, 0}, l = {208}, m = "getDecryptedIVFromSharedPrefs", n = {"sharedPrefs", "encryptedKeyB64", "encryptedKey", "keyPair"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyStoreManagerImpl.this.getDecryptedIVFromSharedPrefs(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl$getDecryptedKeyFromSharedPrefs$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl", f = "KeyStoreManager.kt", i = {0, 0, 0, 0}, l = {193}, m = "getDecryptedKeyFromSharedPrefs", n = {"sharedPrefs", "encryptedKeyB64", "encryptedKey", "keyPair"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C00461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00461(Continuation<? super C00461> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyStoreManagerImpl.this.getDecryptedKeyFromSharedPrefs(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl$initialize$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl$initialize$2", f = "KeyStoreManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 3}, l = {86, 98, 115, 116}, m = "invokeSuspend", n = {"keyPair", "aesKey", "newKeysGenerated", "keyPair", "aesKey", "encryptedKeyBase64String", "aesIV", "newKeysGenerated", "newKeysGenerated", "newKeysGenerated"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nKeyStoreManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyStoreManager.kt\ncom/disney/wdpro/locationservices/location_regions/security/KeyStoreManagerImpl$initialize$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,257:1\n1#2:258\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KeyStoreManagerImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:48:0x0181 A[PHI: r0 r1 r2
  0x0181: PHI (r0v36 int) = (r0v24 int), (r0v46 int) binds: [B:46:0x017e, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0181: PHI (r1v16 com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl) = 
  (r1v8 com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl)
  (r1v27 com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl)
 binds: [B:46:0x017e, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0181: PHI (r2v13 java.lang.Object) = (r2v10 java.lang.Object), (r2v20 java.lang.Object) binds: [B:46:0x017e, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x010e, code lost:
        
            if (r0 == r7) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0192, code lost:
        
            if (r2 == r7) goto L50;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            int i;
            SecretKey secretKeyGenerateAESKey;
            Object objEncrypt$default;
            int i2;
            KeyPair keyPair;
            String strEncodeAsBase64String;
            Object objEncrypt$default2;
            KeyStoreManagerImpl keyStoreManagerImpl;
            Object decryptedKeyFromSharedPrefs;
            KeyStoreManagerImpl keyStoreManagerImpl2;
            Object decryptedIVFromSharedPrefs;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                KeyStoreManagerImpl keyStoreManagerImpl3 = KeyStoreManagerImpl.this;
                KeyStore keyStore = KeyStore.getInstance(KeyStoreManagerImpl.ANDROID_KEYSTORE);
                keyStore.load(null);
                Intrinsics.checkNotNullExpressionValue(keyStore, "apply(...)");
                keyStoreManagerImpl3.keyStore = keyStore;
                if (KeyStoreManagerImpl.this.checkForKeys()) {
                    i = 0;
                    keyStoreManagerImpl = KeyStoreManagerImpl.this;
                    this.L$0 = keyStoreManagerImpl;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = i;
                    this.label = 3;
                    decryptedKeyFromSharedPrefs = keyStoreManagerImpl.getDecryptedKeyFromSharedPrefs(this);
                    if (decryptedKeyFromSharedPrefs != coroutine_suspended) {
                        keyStoreManagerImpl.aesKey = (Key) decryptedKeyFromSharedPrefs;
                        keyStoreManagerImpl2 = KeyStoreManagerImpl.this;
                        this.L$0 = keyStoreManagerImpl2;
                        this.I$0 = i;
                        this.label = 4;
                        decryptedIVFromSharedPrefs = keyStoreManagerImpl2.getDecryptedIVFromSharedPrefs(this);
                    }
                } else {
                    KeyStoreManagerImpl.this.generateRSAKeyPair();
                    KeyPair rSAKeyPair = KeyStoreManagerImpl.this.getRSAKeyPair();
                    if (rSAKeyPair == null) {
                        throw new IllegalStateException("RSAKeyPair does not exist");
                    }
                    secretKeyGenerateAESKey = KeyStoreManagerImpl.this.generateAESKey();
                    CryptoWorker cryptoWorker = KeyStoreManagerImpl.this.rsaCryptoWorker;
                    PublicKey publicKey = rSAKeyPair.getPublic();
                    Intrinsics.checkNotNullExpressionValue(publicKey, "getPublic(...)");
                    byte[] encoded = secretKeyGenerateAESKey.getEncoded();
                    Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
                    this.L$0 = rSAKeyPair;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(secretKeyGenerateAESKey);
                    this.I$0 = 0;
                    this.label = 1;
                    objEncrypt$default = CryptoWorker.encrypt$default(cryptoWorker, publicKey, null, encoded, this, 2, null);
                    if (objEncrypt$default != coroutine_suspended) {
                        i2 = 0;
                        keyPair = rSAKeyPair;
                    }
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                int i4 = this.I$0;
                SecretKey secretKey = (SecretKey) this.L$1;
                keyPair = (KeyPair) this.L$0;
                ResultKt.throwOnFailure(obj);
                secretKeyGenerateAESKey = secretKey;
                i2 = i4;
                objEncrypt$default = obj;
            } else {
                if (i3 == 2) {
                    String str = (String) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    strEncodeAsBase64String = str;
                    objEncrypt$default2 = obj;
                    CryptoResult cryptoResult = (CryptoResult) objEncrypt$default2;
                    if (!(cryptoResult instanceof CryptoResult.Success)) {
                        if (cryptoResult instanceof CryptoResult.Error) {
                            throw ((CryptoResult.Error) cryptoResult).getException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    KeyStoreManagerImpl.this.sharedPrefs.edit().putString(KeyStoreManagerImpl.AES_KEY_ALIAS, strEncodeAsBase64String).putString(KeyStoreManagerImpl.AES_IV_ALIAS, KeyStoreManagerImpl.this.encodeAsBase64String((byte[]) ((CryptoResult.Success) cryptoResult).getData())).commit();
                    i = 1;
                    keyStoreManagerImpl = KeyStoreManagerImpl.this;
                    this.L$0 = keyStoreManagerImpl;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = i;
                    this.label = 3;
                    decryptedKeyFromSharedPrefs = keyStoreManagerImpl.getDecryptedKeyFromSharedPrefs(this);
                    if (decryptedKeyFromSharedPrefs != coroutine_suspended) {
                        keyStoreManagerImpl.aesKey = (Key) decryptedKeyFromSharedPrefs;
                        keyStoreManagerImpl2 = KeyStoreManagerImpl.this;
                        this.L$0 = keyStoreManagerImpl2;
                        this.I$0 = i;
                        this.label = 4;
                        decryptedIVFromSharedPrefs = keyStoreManagerImpl2.getDecryptedIVFromSharedPrefs(this);
                    }
                    return coroutine_suspended;
                }
                if (i3 == 3) {
                    i = this.I$0;
                    keyStoreManagerImpl = (KeyStoreManagerImpl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    decryptedKeyFromSharedPrefs = obj;
                    keyStoreManagerImpl.aesKey = (Key) decryptedKeyFromSharedPrefs;
                    keyStoreManagerImpl2 = KeyStoreManagerImpl.this;
                    this.L$0 = keyStoreManagerImpl2;
                    this.I$0 = i;
                    this.label = 4;
                    decryptedIVFromSharedPrefs = keyStoreManagerImpl2.getDecryptedIVFromSharedPrefs(this);
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    keyStoreManagerImpl2 = (KeyStoreManagerImpl) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    decryptedIVFromSharedPrefs = obj;
                }
            }
            keyStoreManagerImpl2.aesIV = (IvParameterSpec) decryptedIVFromSharedPrefs;
            return Boxing.boxBoolean(i != 0);
            CryptoResult cryptoResult2 = (CryptoResult) objEncrypt$default;
            if (!(cryptoResult2 instanceof CryptoResult.Success)) {
                if (cryptoResult2 instanceof CryptoResult.Error) {
                    throw ((CryptoResult.Error) cryptoResult2).getException();
                }
                throw new NoWhenBranchMatchedException();
            }
            strEncodeAsBase64String = KeyStoreManagerImpl.this.encodeAsBase64String((byte[]) ((CryptoResult.Success) cryptoResult2).getData());
            byte[] bArrGenerateAESIV = KeyStoreManagerImpl.this.generateAESIV();
            CryptoWorker cryptoWorker2 = KeyStoreManagerImpl.this.rsaCryptoWorker;
            PublicKey publicKey2 = keyPair.getPublic();
            Intrinsics.checkNotNullExpressionValue(publicKey2, "getPublic(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(keyPair);
            this.L$1 = SpillingKt.nullOutSpilledVariable(secretKeyGenerateAESKey);
            this.L$2 = strEncodeAsBase64String;
            this.L$3 = SpillingKt.nullOutSpilledVariable(bArrGenerateAESIV);
            this.I$0 = i2;
            this.label = 2;
            objEncrypt$default2 = CryptoWorker.encrypt$default(cryptoWorker2, publicKey2, null, bArrGenerateAESIV, this, 2, null);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public KeyStoreManagerImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.sharedPrefs = applicationContext.getSharedPreferences(SHARED_PREF_NAME, 0);
        this.rsaCryptoWorker = new RSACryptoWorker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkForKeys() {
        SharedPreferences sharedPreferences = this.appContext.getSharedPreferences(SHARED_PREF_NAME, 0);
        KeyStore keyStore = null;
        boolean z = sharedPreferences.getString(AES_KEY_ALIAS, null) != null;
        boolean z2 = sharedPreferences.getString(AES_IV_ALIAS, null) != null;
        KeyStore keyStore2 = this.keyStore;
        if (keyStore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyStore");
        } else {
            keyStore = keyStore2;
        }
        return keyStore.containsAlias(KEYSTORE_ALIAS) && getRSAKeyPair() != null && z && z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String encodeAsBase64String(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] generateAESIV() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        byte[] iv = new IvParameterSpec(bArr).getIV();
        Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        return iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SecretKey generateAESKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(Barcode.QR_CODE);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateRSAKeyPair() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.add(1, 200);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(KEYSTORE_ALIAS, 3).setCertificateSubject(new X500Principal("CN=disney-location-services-db")).setCertificateSerialNumber(BigInteger.TEN).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).setRandomizedEncryptionRequired(false).setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(RSA_ALGORITHM, ANDROID_KEYSTORE);
        Intrinsics.checkNotNullExpressionValue(keyPairGenerator, "getInstance(...)");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getDecryptedIVFromSharedPrefs(Continuation<? super IvParameterSpec> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objDecrypt$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDecrypt$default);
            SharedPreferences sharedPreferences = this.appContext.getSharedPreferences(SHARED_PREF_NAME, 0);
            String string = sharedPreferences.getString(AES_IV_ALIAS, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
            byte[] bArrDecode = Base64.decode(string, 2);
            KeyPair rSAKeyPair = getRSAKeyPair();
            if (rSAKeyPair == null) {
                throw new IllegalStateException("RSAKeyPair does not exist");
            }
            CryptoWorker cryptoWorker = this.rsaCryptoWorker;
            PrivateKey privateKey = rSAKeyPair.getPrivate();
            Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
            Intrinsics.checkNotNull(bArrDecode);
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(sharedPreferences);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(string);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(bArrDecode);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(rSAKeyPair);
            anonymousClass2.label = 1;
            objDecrypt$default = CryptoWorker.decrypt$default(cryptoWorker, privateKey, null, bArrDecode, anonymousClass2, 2, null);
            if (objDecrypt$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDecrypt$default);
        }
        CryptoResult cryptoResult = (CryptoResult) objDecrypt$default;
        if (cryptoResult instanceof CryptoResult.Success) {
            return new IvParameterSpec((byte[]) ((CryptoResult.Success) cryptoResult).getData());
        }
        if (cryptoResult instanceof CryptoResult.Error) {
            throw ((CryptoResult.Error) cryptoResult).getException();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getDecryptedKeyFromSharedPrefs(Continuation<? super Key> continuation) throws Exception {
        C00461 c00461;
        if (continuation instanceof C00461) {
            c00461 = (C00461) continuation;
            int i = c00461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00461.label = i - Integer.MIN_VALUE;
            } else {
                c00461 = new C00461(continuation);
            }
        } else {
            c00461 = new C00461(continuation);
        }
        C00461 c00462 = c00461;
        Object objDecrypt$default = c00462.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00462.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDecrypt$default);
            SharedPreferences sharedPreferences = this.appContext.getSharedPreferences(SHARED_PREF_NAME, 0);
            String string = sharedPreferences.getString(AES_KEY_ALIAS, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
            byte[] bArrDecode = Base64.decode(string, 2);
            KeyPair rSAKeyPair = getRSAKeyPair();
            if (rSAKeyPair == null) {
                throw new IllegalStateException("RSAKeyPair does not exist");
            }
            CryptoWorker cryptoWorker = this.rsaCryptoWorker;
            PrivateKey privateKey = rSAKeyPair.getPrivate();
            Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
            Intrinsics.checkNotNull(bArrDecode);
            c00462.L$0 = SpillingKt.nullOutSpilledVariable(sharedPreferences);
            c00462.L$1 = SpillingKt.nullOutSpilledVariable(string);
            c00462.L$2 = SpillingKt.nullOutSpilledVariable(bArrDecode);
            c00462.L$3 = SpillingKt.nullOutSpilledVariable(rSAKeyPair);
            c00462.label = 1;
            objDecrypt$default = CryptoWorker.decrypt$default(cryptoWorker, privateKey, null, bArrDecode, c00462, 2, null);
            if (objDecrypt$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDecrypt$default);
        }
        CryptoResult cryptoResult = (CryptoResult) objDecrypt$default;
        if (cryptoResult instanceof CryptoResult.Success) {
            return new SecretKeySpec((byte[]) ((CryptoResult.Success) cryptoResult).getData(), "AES");
        }
        if (cryptoResult instanceof CryptoResult.Error) {
            throw ((CryptoResult.Error) cryptoResult).getException();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyPair getRSAKeyPair() {
        PublicKey publicKey;
        try {
            KeyStore keyStore = this.keyStore;
            if (keyStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                keyStore = null;
            }
            Key key = keyStore.getKey(KEYSTORE_ALIAS, null);
            if (key != null) {
                KeyStore keyStore2 = this.keyStore;
                if (keyStore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyStore");
                    keyStore2 = null;
                }
                publicKey = keyStore2.getCertificate(KEYSTORE_ALIAS).getPublicKey();
            } else {
                publicKey = null;
            }
            if (key != null && publicKey != null) {
                return new KeyPair(publicKey, (PrivateKey) key);
            }
        } catch (GeneralSecurityException unused) {
        }
        return null;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager
    @NotNull
    public IvParameterSpec getFixedIV() {
        IvParameterSpec ivParameterSpec = this.aesIV;
        if (ivParameterSpec != null) {
            return ivParameterSpec;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aesIV");
        return null;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager
    @NotNull
    public Key getKey() {
        Key key = this.aesKey;
        if (key != null) {
            return key;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aesKey");
        return null;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager
    @SuppressLint({"ApplySharedPref"})
    @Nullable
    public Object initialize(@NotNull Continuation<? super Boolean> continuation) {
        return i.g(g1.a(), new AnonymousClass2(null), continuation);
    }
}
