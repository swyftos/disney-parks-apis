package rrdmyaixwdidvtq;

import android.annotation.TargetApi;
import android.content.pm.PackageManager;
import android.security.keystore.KeyGenParameterSpec;
import apptentive.com.android.encryption.KeyResolver23;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.security.auth.x500.X500Principal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππππλππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\rJ\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0018J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0012J'\u0010,\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010-R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl;", "Lcom/inmobile/sse/core/crypto/ICrypto;", "<init>", "()V", "", "createRsaKeyIfNotExisting", "Ljavax/crypto/SecretKey;", "secretKey", "", "data", "decryptAes", "(Ljavax/crypto/SecretKey;[B)[B", "iv", "(Ljavax/crypto/SecretKey;[B[B)[B", "", "keyAlias", "(Ljava/lang/String;[B)[B", "decryptRsa", "([B)[B", "destroyAesKey", "(Ljava/lang/String;)V", "destroyRsaKey", "encryptAes", "Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "([B)Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "publicKeyBytes", "encryptRsa", "([B[B)[B", "generateAesKey", "getRandomIv", "()[B", "Ljava/security/PrivateKey;", "getRsaPrivateKey", "()Ljava/security/PrivateKey;", "Ljava/security/PublicKey;", "getRsaPublicKey", "()Ljava/security/PublicKey;", "Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "lookupRsaKeyPair", "()Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "requireRsaKeyPair", "signRsa", "signatureBytes", "", "verifySignatureLegacy", "([B[B[B)Z", "verifySignatureWithPSS", "Ljava/security/KeyStore;", "keystore", "Ljava/security/KeyStore;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@TargetApi(23)
@SourceDebugExtension({"SMAP\nSseKeystoreCryptoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SseKeystoreCryptoImpl.kt\ncom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n*L\n1#1,331:1\n1#2:332\n6#3,10:333\n*S KotlinDebug\n*F\n+ 1 SseKeystoreCryptoImpl.kt\ncom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl\n*L\n74#1:333,10\n*E\n"})
public final class C0552 implements InterfaceC0540 {

    /* JADX INFO: renamed from: ЛЛ041B041BЛ041B041B, reason: contains not printable characters */
    public static int f3927041B041B041B041B = 1;

    /* JADX INFO: renamed from: ЛЛ041BЛЛ041B041B, reason: contains not printable characters */
    public static int f3928041B041B041B = 72;

    /* JADX INFO: renamed from: ЛЛЛ041BЛ041B041B, reason: contains not printable characters */
    public static int f3929041B041B041B = 2;

    /* JADX INFO: renamed from: ЛЛЛЛ041B041B041B, reason: contains not printable characters */
    public static int f3930041B041B041B;

    /* JADX INFO: renamed from: ЫЫЫЫЫ042BЫ, reason: contains not printable characters */
    public static final C0553 f3931042B;

    /* JADX INFO: renamed from: Ы042BЫЫЫ042BЫ, reason: contains not printable characters */
    private final KeyStore f3932042B042B;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππππλππ$πλππλππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl$Companion;", "", "()V", "AES_GCM_IV_LENGTH_BYTES", "", "AES_GCM_NO_PADDING", "", "AES_KEY_BIT_LENGTH", "BLOCK_MODE_GCM", "BLOCK_MODE_NONE", "GCM_AUTH_TAG_LEN_BITS", "KEY_ALGORITHM_AES", "KEY_ALGORITHM_SHA2", "MGF_1", "PROVIDER_ANDROID_KEYSTORE", "RSA_ALIAS", "RSA_NONE_OAEPPADDING", "SHA256_WITH_RSA", "SHA_1", "SIGNATURE_ALGORITHM_PSS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0553 {
        private C0553() {
        }

        public /* synthetic */ C0553(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f3928041B041B041B;
        if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != m10469041B041B041B041B041B()) {
            int i2 = f3928041B041B041B;
            if (((f3927041B041B041B041B + i2) * i2) % f3929041B041B041B != f3930041B041B041B) {
                f3928041B041B041B = 90;
                f3930041B041B041B = m10471041B041B041B041B();
            }
            f3928041B041B041B = m10471041B041B041B041B();
            f3930041B041B041B = 3;
        }
        C0553 c0553 = new C0553(null);
        int iM10471041B041B041B041B = m10471041B041B041B041B();
        if ((iM10471041B041B041B041B * (f3927041B041B041B041B + iM10471041B041B041B041B)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 51;
            f3930041B041B041B = 57;
        }
        f3931042B = c0553;
    }

    public C0552() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Intrinsics.checkNotNullExpressionValue(keyStore, "getInstance(PROVIDER_AND…ORE).apply { load(null) }");
        this.f3932042B042B = keyStore;
    }

    /* JADX INFO: renamed from: Л041B041B041BЛ041B041B, reason: contains not printable characters */
    public static int m10468041B041B041B041B041B() {
        return 2;
    }

    /* JADX INFO: renamed from: Л041B041BЛ041B041B041B, reason: contains not printable characters */
    public static int m10469041B041B041B041B041B() {
        return 0;
    }

    /* JADX INFO: renamed from: Л041B041BЛЛ041B041B, reason: contains not printable characters */
    public static int m10470041B041B041B041B() {
        return 1;
    }

    /* JADX INFO: renamed from: Л041BЛ041BЛ041B041B, reason: contains not printable characters */
    public static int m10471041B041B041B041B() {
        return 80;
    }

    /* JADX INFO: renamed from: Ѥ04640464ѤѤѤѤ, reason: contains not printable characters */
    private final PrivateKey m1047204640464() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        int i = f3928041B041B041B;
        if (((f3927041B041B041B041B + i) * i) % m10468041B041B041B041B041B() != f3930041B041B041B) {
            f3928041B041B041B = m10471041B041B041B041B();
            f3930041B041B041B = 88;
        }
        int i2 = f3928041B041B041B;
        if ((i2 * (f3927041B041B041B041B + i2)) % m10468041B041B041B041B041B() != 0) {
            f3928041B041B041B = m10471041B041B041B041B();
            f3930041B041B041B = m10471041B041B041B041B();
        }
        C0511 c0511M1047304640464 = m1047304640464();
        int i3 = f3928041B041B041B;
        if ((i3 * (f3927041B041B041B041B + i3)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 78;
            f3930041B041B041B = 53;
        }
        return c0511M1047304640464.m10266046B046B046B046B046B();
    }

    /* JADX INFO: renamed from: Ѥ0464Ѥ0464ѤѤѤ, reason: contains not printable characters */
    private final C0511 m1047304640464() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        C0511 c0511M104750464 = m104750464();
        if (c0511M104750464 != null) {
            return c0511M104750464;
        }
        int i = f3928041B041B041B;
        if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != f3930041B041B041B) {
            f3928041B041B041B = m10471041B041B041B041B();
            f3930041B041B041B = m10471041B041B041B041B();
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("RSA key not found");
        int i2 = f3928041B041B041B;
        int iM10470041B041B041B041B = (i2 * (m10470041B041B041B041B() + i2)) % f3929041B041B041B;
        if (((m10471041B041B041B041B() + f3927041B041B041B041B) * m10471041B041B041B041B()) % f3929041B041B041B != m10469041B041B041B041B041B()) {
            f3928041B041B041B = 75;
            f3930041B041B041B = 53;
        }
        if (iM10470041B041B041B041B == 0) {
            throw illegalArgumentException;
        }
        f3928041B041B041B = 95;
        f3930041B041B041B = 36;
        throw illegalArgumentException;
    }

    /* JADX INFO: renamed from: ѤѤ0464ѤѤѤѤ, reason: contains not printable characters */
    private final byte[] m104740464() {
        byte[] bArr = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        int i = f3928041B041B041B;
        if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != f3930041B041B041B) {
            f3928041B041B041B = m10471041B041B041B041B();
            f3930041B041B041B = m10471041B041B041B041B();
        }
        int i2 = f3928041B041B041B;
        int i3 = f3927041B041B041B041B;
        if ((i2 * (i2 + i3)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 62;
            f3930041B041B041B = 41;
            if ((62 * (i3 + 62)) % m10468041B041B041B041B041B() != 0) {
                f3928041B041B041B = 1;
                f3930041B041B041B = m10471041B041B041B041B();
            }
        }
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: ѤѤѤ0464ѤѤѤ, reason: contains not printable characters */
    private final C0511 m104750464() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entry = this.f3932042B042B.getEntry("SDK_RSA_KEYS", null);
        if (entry == null) {
            return null;
        }
        if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
            throw new IllegalArgumentException("Alias SDK_RSA_KEYS represents an unexpected type");
        }
        PublicKey publicKey = ((KeyStore.PrivateKeyEntry) entry).getCertificate().getPublicKey();
        Intrinsics.checkNotNullExpressionValue(publicKey, "existingEntry.certificate.publicKey");
        PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
        Intrinsics.checkNotNullExpressionValue(privateKey, "existingEntry.privateKey");
        C0511 c0511 = new C0511(publicKey, privateKey);
        int i = f3928041B041B041B;
        if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != f3930041B041B041B) {
            f3928041B041B041B = 24;
            f3930041B041B041B = 36;
        }
        if (((f3928041B041B041B + m10470041B041B041B041B()) * f3928041B041B041B) % f3929041B041B041B != m10469041B041B041B041B041B()) {
            f3928041B041B041B = 0;
            f3930041B041B041B = 55;
            if (0 % f3929041B041B041B != 0) {
                f3928041B041B041B = m10471041B041B041B041B();
                f3930041B041B041B = m10471041B041B041B041B();
            }
        }
        return c0511;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046B046B046B046Bѫ046B */
    public synchronized void mo10420046B046B046B046B046B(String keyAlias) {
        try {
            try {
                Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
                int i = f3928041B041B041B;
                if ((i * (m10470041B041B041B041B() + i)) % f3929041B041B041B != 0) {
                    int i2 = f3928041B041B041B;
                    if ((i2 * (m10470041B041B041B041B() + i2)) % f3929041B041B041B != 0) {
                        f3928041B041B041B = 12;
                        f3929041B041B041B = m10471041B041B041B041B();
                    }
                    f3928041B041B041B = m10471041B041B041B041B();
                    f3929041B041B041B = m10471041B041B041B041B();
                    int iM10471041B041B041B041B = m10471041B041B041B041B();
                    if ((iM10471041B041B041B041B * (f3927041B041B041B041B + iM10471041B041B041B041B)) % f3929041B041B041B != 0) {
                        f3928041B041B041B = 28;
                        f3927041B041B041B041B = 94;
                    }
                }
                try {
                    this.f3932042B042B.deleteEntry(keyAlias);
                } catch (PackageManager.NameNotFoundException unused) {
                } catch (Exception e) {
                    C0691.m11147047F047F047F(e);
                }
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046B046B046Bѫ046B046B */
    public synchronized byte[] mo10421046B046B046B046B046B(byte[] data) {
        int i;
        byte[] bArrSign;
        try {
            try {
                Intrinsics.checkNotNullParameter(data, "data");
                Signature signature = Signature.getInstance("SHA256WithRSA/PSS");
                int i2 = f3928041B041B041B;
                int i3 = f3927041B041B041B041B;
                int i4 = f3929041B041B041B;
                if (((i2 + i3) * i2) % i4 == f3930041B041B041B) {
                    try {
                        signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        signature.initSign(m1047204640464());
                        signature.update(data);
                        i = f3928041B041B041B;
                        if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != f3930041B041B041B) {
                            f3928041B041B041B = 40;
                            f3930041B041B041B = 87;
                        }
                        bArrSign = signature.sign();
                        Intrinsics.checkNotNullExpressionValue(bArrSign, "signer.sign()");
                    } catch (Exception e) {
                        throw e;
                    }
                } else {
                    if ((i2 * (i3 + i2)) % i4 != 0) {
                        f3928041B041B041B = 59;
                        f3930041B041B041B = m10471041B041B041B041B();
                    }
                    try {
                        f3928041B041B041B = m10471041B041B041B041B();
                        f3930041B041B041B = 26;
                        signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        signature.initSign(m1047204640464());
                        signature.update(data);
                        i = f3928041B041B041B;
                        if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != f3930041B041B041B) {
                            f3928041B041B041B = 40;
                            f3930041B041B041B = 87;
                        }
                        bArrSign = signature.sign();
                        Intrinsics.checkNotNullExpressionValue(bArrSign, "signer.sign()");
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Exception e4) {
            throw e4;
        }
        throw th;
        return bArrSign;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046B046Bѫ046Bѫ046B */
    public synchronized byte[] mo10422046B046B046B046B(String keyAlias, byte[] data) {
        SecretKey secretKey;
        try {
            Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                int i = f3928041B041B041B;
                try {
                    if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
                        f3928041B041B041B = m10471041B041B041B041B();
                        f3927041B041B041B041B = 18;
                    }
                    KeyStore.Entry entry = this.f3932042B042B.getEntry(keyAlias, null);
                    Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
                    try {
                        secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
                        Intrinsics.checkNotNullExpressionValue(secretKey, "entry.secretKey");
                        int i2 = f3928041B041B041B;
                        if ((i2 * (f3927041B041B041B041B + i2)) % f3929041B041B041B != 0) {
                            f3928041B041B041B = 84;
                            f3927041B041B041B041B = 2;
                        }
                        int i3 = f3928041B041B041B;
                        if ((i3 * (f3927041B041B041B041B + i3)) % m10468041B041B041B041B041B() != 0) {
                            f3928041B041B041B = 51;
                            f3927041B041B041B041B = 44;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Exception e4) {
            throw e4;
        }
        return m10477046B046B046B(secretKey, data);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046B046Bѫѫ046B046B */
    public synchronized C0533 mo10423046B046B046B046B(byte[] data) {
        byte[] bArrM104740464;
        SecretKey aesKey;
        byte[] bArr;
        try {
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                bArrM104740464 = m104740464();
                SecureRandom secureRandom = new SecureRandom();
                KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyResolver23.ALGORITHM);
                keyGenerator.init(256, secureRandom);
                aesKey = keyGenerator.generateKey();
                int i = f3928041B041B041B;
                int i2 = (f3927041B041B041B041B + i) * i;
                int iM10468041B041B041B041B041B = m10468041B041B041B041B041B();
                int i3 = f3928041B041B041B;
                if (((f3927041B041B041B041B + i3) * i3) % f3929041B041B041B != f3930041B041B041B) {
                    f3928041B041B041B = m10471041B041B041B041B();
                    f3930041B041B041B = 48;
                }
                if (i2 % iM10468041B041B041B041B041B != f3930041B041B041B) {
                    f3928041B041B041B = m10471041B041B041B041B();
                    f3930041B041B041B = m10471041B041B041B041B();
                    int i4 = f3928041B041B041B;
                    if ((i4 * (f3927041B041B041B041B + i4)) % f3929041B041B041B != 0) {
                        f3928041B041B041B = m10471041B041B041B041B();
                        f3930041B041B041B = m10471041B041B041B041B();
                    }
                }
                cipher.init(1, aesKey, new GCMParameterSpec(128, bArrM104740464, 0, bArrM104740464.length));
                bArr = new byte[cipher.getOutputSize(data.length)];
                cipher.doFinal(data, 0, data.length, bArr);
                Intrinsics.checkNotNullExpressionValue(aesKey, "aesKey");
            } catch (Exception e) {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
        return new C0533(bArrM104740464, aesKey, bArr);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046Bѫ046B046Bѫ046B */
    public synchronized byte[] mo10424046B046B046B046B(SecretKey secretKey, byte[] iv, byte[] data) {
        byte[] bArrDoFinal;
        try {
            try {
                Intrinsics.checkNotNullParameter(secretKey, "secretKey");
                Intrinsics.checkNotNullParameter(iv, "iv");
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, iv, 0, iv.length);
                    int i = f3928041B041B041B;
                    if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
                        f3928041B041B041B = 0;
                        f3930041B041B041B = 73;
                        if ((m10470041B041B041B041B() * f3928041B041B041B) % f3929041B041B041B != f3930041B041B041B) {
                            f3928041B041B041B = m10471041B041B041B041B();
                            f3930041B041B041B = m10471041B041B041B041B();
                        }
                    }
                    int i2 = f3928041B041B041B;
                    if ((i2 * (f3927041B041B041B041B + i2)) % f3929041B041B041B != 0) {
                        f3928041B041B041B = m10471041B041B041B041B();
                        f3930041B041B041B = 64;
                    }
                    cipher.init(2, secretKey, gCMParameterSpec);
                    bArrDoFinal = cipher.doFinal(data);
                    Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "{\n            val cipher…r.doFinal(data)\n        }");
                } catch (Exception e) {
                    try {
                        C0691.m11147047F047F047F(e);
                        bArrDoFinal = new byte[0];
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bArrDoFinal;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046Bѫ046Bѫ046B046B */
    public synchronized void mo10425046B046B046B046B(String keyAlias) {
        try {
            Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
            if (this.f3932042B042B.containsAlias(keyAlias)) {
                return;
            }
            int i = f3928041B041B041B;
            int i2 = i * (f3927041B041B041B041B + i);
            int iM10471041B041B041B041B = m10471041B041B041B041B();
            if ((iM10471041B041B041B041B * (f3927041B041B041B041B + iM10471041B041B041B041B)) % f3929041B041B041B != 0) {
                f3928041B041B041B = m10471041B041B041B041B();
                f3930041B041B041B = 93;
            }
            if (i2 % f3929041B041B041B != 0) {
                f3928041B041B041B = 93;
                f3930041B041B041B = 6;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyResolver23.ALGORITHM, "AndroidKeyStore");
            KeyGenParameterSpec.Builder certificateSubject = new KeyGenParameterSpec.Builder(keyAlias, 3).setCertificateSubject(new X500Principal("CN = Secured Preference Store, O = InAuth"));
            int i3 = f3928041B041B041B;
            if ((i3 * (f3927041B041B041B041B + i3)) % f3929041B041B041B != 0) {
                f3928041B041B041B = m10471041B041B041B041B();
                f3930041B041B041B = 41;
            }
            KeyGenParameterSpec keyGenParameterSpecBuild = certificateSubject.setCertificateSerialNumber(BigInteger.ONE).setKeySize(256).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "Builder(\n            key…lse)\n            .build()");
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046Bѫѫ046B046B046B */
    public synchronized boolean mo10426046B046B046B046B(byte[] publicKeyBytes, byte[] data, byte[] signatureBytes) {
        Signature signature;
        try {
            Intrinsics.checkNotNullParameter(publicKeyBytes, "publicKeyBytes");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(signatureBytes, "signatureBytes");
            X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            int i = f3928041B041B041B;
            int i2 = f3927041B041B041B041B;
            int i3 = f3929041B041B041B;
            if (((i + i2) * i) % i3 != f3930041B041B041B) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f3928041B041B041B = m10471041B041B041B041B();
                    f3930041B041B041B = 95;
                }
                int i4 = f3928041B041B041B;
                if ((i4 * (f3927041B041B041B041B + i4)) % f3929041B041B041B != 0) {
                    f3928041B041B041B = 6;
                    f3930041B041B041B = m10471041B041B041B041B();
                }
                f3928041B041B041B = m10471041B041B041B041B();
                f3930041B041B041B = 91;
            }
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(x509EncodedKeySpec);
            signature = Signature.getInstance("SHA256WithRSA/PSS");
            signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(data);
        } catch (Throwable th) {
            throw th;
        }
        return signature.verify(signatureBytes);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫ046Bѫѫѫ046B046B */
    public synchronized byte[] mo10427046B046B046B(String keyAlias, byte[] data) {
        SecretKey secretKey;
        try {
            Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
            Intrinsics.checkNotNullParameter(data, "data");
            KeyStore keyStore = this.f3932042B042B;
            int i = f3928041B041B041B;
            if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
                f3928041B041B041B = 30;
                f3927041B041B041B041B = m10471041B041B041B041B();
            }
            KeyStore.Entry entry = keyStore.getEntry(keyAlias, null);
            Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
            KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) entry;
            int i2 = f3928041B041B041B;
            if ((i2 * (f3927041B041B041B041B + i2)) % f3929041B041B041B != 0) {
                f3928041B041B041B = m10471041B041B041B041B();
                f3927041B041B041B041B = m10471041B041B041B041B();
            }
            secretKey = secretKeyEntry.getSecretKey();
            Intrinsics.checkNotNullExpressionValue(secretKey, "entry.secretKey");
        } catch (Throwable th) {
            throw th;
        }
        return m10476046B046B046B(secretKey, data);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫѫ046B046B046Bѫ046B */
    public byte[] mo10428046B046B046B046B(byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(data, "data");
        int iM10471041B041B041B041B = m10471041B041B041B041B();
        if ((iM10471041B041B041B041B * (f3927041B041B041B041B + iM10471041B041B041B041B)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 83;
            f3930041B041B041B = 69;
        }
        PrivateKey privateKeyM1047204640464 = m1047204640464();
        Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
        int i = f3928041B041B041B;
        if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 98;
            f3930041B041B041B = m10471041B041B041B041B();
        }
        cipher.init(2, privateKeyM1047204640464, new OAEPParameterSpec("SHA-1", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
        byte[] bArrDoFinal = cipher.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(data)");
        return bArrDoFinal;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫѫ046B046Bѫ046B046B */
    public PublicKey mo10429046B046B046B046B() {
        int i = f3928041B041B041B;
        int i2 = f3927041B041B041B041B;
        int i3 = f3929041B041B041B;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f3928041B041B041B = m10471041B041B041B041B();
                f3930041B041B041B = m10471041B041B041B041B();
            }
            f3928041B041B041B = 55;
            f3930041B041B041B = 2;
        }
        return m1047304640464().m102650464();
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫѫ046Bѫ046Bѫ046B */
    public synchronized void mo10430046B046B046B() {
        C0511 c0511M104750464 = m104750464();
        int i = f3928041B041B041B;
        if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
            f3928041B041B041B = m10471041B041B041B041B();
            f3930041B041B041B = 19;
        }
        if (c0511M104750464 == null) {
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("SDK_RSA_KEYS", 7);
            builder.setKeySize(2048);
            builder.setEncryptionPaddings("OAEPPadding");
            builder.setSignaturePaddings("PKCS1", "PSS");
            int i2 = f3928041B041B041B;
            if (((f3927041B041B041B041B + i2) * i2) % f3929041B041B041B != f3930041B041B041B) {
                f3928041B041B041B = m10471041B041B041B041B();
                f3930041B041B041B = 53;
            }
            builder.setDigests("SHA-1", "SHA-256");
            builder.setRandomizedEncryptionRequired(false);
            KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "Builder(\n            /* …(false)\n        }.build()");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    f3928041B041B041B = 24;
                    keyPairGenerator.generateKeyPair();
                    m1047304640464();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѫѫ046Bѫѫ046B046B, reason: contains not printable characters */
    public synchronized byte[] m10476046B046B046B(SecretKey secretKey, byte[] data) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrM104740464 = m104740464();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKey, new GCMParameterSpec(128, bArrM104740464, 0, bArrM104740464.length));
        bArr = new byte[cipher.getOutputSize(data.length) + 12];
        System.arraycopy(bArrM104740464, 0, bArr, 0, 12);
        cipher.doFinal(data, 0, data.length, bArr, 12);
        return bArr;
    }

    /* JADX INFO: renamed from: ѫѫѫ046B046Bѫ046B, reason: contains not printable characters */
    public synchronized byte[] m10477046B046B046B(SecretKey secretKey, byte[] data) {
        byte[] bArrDoFinal;
        try {
            Intrinsics.checkNotNullParameter(secretKey, "secretKey");
            Intrinsics.checkNotNullParameter(data, "data");
            byte[] bArr = new byte[12];
            System.arraycopy(data, 0, bArr, 0, 12);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArr, 0, 12));
            int length = data.length - 12;
            int i = f3928041B041B041B;
            int i2 = f3927041B041B041B041B;
            int i3 = f3929041B041B041B;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f3930041B041B041B;
            if (((i + i2) * i) % i3 != i5) {
                f3928041B041B041B = 29;
                f3930041B041B041B = 25;
            }
            if (i4 != i5) {
                int i6 = f3928041B041B041B;
                if (((i2 + i6) * i6) % i3 != f3930041B041B041B) {
                    f3928041B041B041B = m10471041B041B041B041B();
                    f3930041B041B041B = m10471041B041B041B041B();
                }
                f3928041B041B041B = 36;
                f3930041B041B041B = m10471041B041B041B041B();
            }
            bArrDoFinal = cipher.doFinal(data, 12, length);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(data, AES… AES_GCM_IV_LENGTH_BYTES)");
        } catch (Throwable th) {
            throw th;
        }
        return bArrDoFinal;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫѫѫ046Bѫ046B046B */
    public synchronized byte[] mo10431046B046B046B(byte[] publicKeyBytes, byte[] data) {
        int i = f3928041B041B041B;
        if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 93;
            f3930041B041B041B = 95;
        }
        try {
            Intrinsics.checkNotNullParameter(publicKeyBytes, "publicKeyBytes");
            Intrinsics.checkNotNullParameter(data, "data");
            X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            try {
                try {
                    throw null;
                } catch (Exception unused) {
                    f3928041B041B041B = m10471041B041B041B041B();
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(x509EncodedKeySpec);
                    Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
                    try {
                        cipher.init(1, publicKeyGeneratePublic, new OAEPParameterSpec("SHA-1", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
                        byte[] bArrDoFinal = cipher.doFinal(data);
                        int i2 = f3928041B041B041B;
                        if (((f3927041B041B041B041B + i2) * i2) % f3929041B041B041B != f3930041B041B041B) {
                            f3928041B041B041B = m10471041B041B041B041B();
                            f3930041B041B041B = m10471041B041B041B041B();
                        }
                        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(data)");
                        return bArrDoFinal;
                    } catch (Exception e) {
                        throw e;
                    }
                }
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Exception e3) {
            throw e3;
        }
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫѫѫѫ046B046B046B */
    public synchronized boolean mo10432046B046B046B(byte[] publicKeyBytes, byte[] data, byte[] signatureBytes) {
        Signature signature;
        try {
            Intrinsics.checkNotNullParameter(publicKeyBytes, "publicKeyBytes");
            int i = f3928041B041B041B;
            if (((f3927041B041B041B041B + i) * i) % f3929041B041B041B != f3930041B041B041B) {
                f3928041B041B041B = 65;
                f3930041B041B041B = 12;
            }
            try {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(signatureBytes, "signatureBytes");
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(publicKeyBytes));
                signature = Signature.getInstance("SHA256WithRSAEncryption");
                int i2 = f3928041B041B041B;
                if (((f3927041B041B041B041B + i2) * i2) % f3929041B041B041B != f3930041B041B041B) {
                    f3928041B041B041B = 83;
                    f3930041B041B041B = 56;
                }
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(data);
                int i3 = f3928041B041B041B;
                if (((f3927041B041B041B041B + i3) * i3) % f3929041B041B041B != f3930041B041B041B) {
                    f3928041B041B041B = m10471041B041B041B041B();
                    f3930041B041B041B = m10471041B041B041B041B();
                }
            } catch (Exception e) {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
        return signature.verify(signatureBytes);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0540
    /* JADX INFO: renamed from: ѫѫѫѫѫ046B046B */
    public void mo10433046B046B() throws KeyStoreException {
        int i = f3928041B041B041B;
        if ((i * (f3927041B041B041B041B + i)) % f3929041B041B041B != 0) {
            f3928041B041B041B = 17;
            f3930041B041B041B = m10471041B041B041B041B();
        }
        KeyStore keyStore = this.f3932042B042B;
        int i2 = f3928041B041B041B;
        if (((f3927041B041B041B041B + i2) * i2) % f3929041B041B041B != f3930041B041B041B) {
            f3928041B041B041B = 80;
            f3930041B041B041B = m10471041B041B041B041B();
        }
        if (keyStore.containsAlias("SDK_RSA_KEYS")) {
            this.f3932042B042B.deleteEntry("SDK_RSA_KEYS");
        }
    }
}
