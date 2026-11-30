package wr0;

import android.annotation.TargetApi;
import android.content.pm.PackageManager;
import android.security.keystore.KeyGenParameterSpec;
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
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\rJ\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0018J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0012J'\u0010,\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010-R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl;", "Lcom/inmobile/sse/core/crypto/ICrypto;", "<init>", "()V", "", "createRsaKeyIfNotExisting", "Ljavax/crypto/SecretKey;", "secretKey", "", "data", "decryptAes", "(Ljavax/crypto/SecretKey;[B)[B", "iv", "(Ljavax/crypto/SecretKey;[B[B)[B", "", "keyAlias", "(Ljava/lang/String;[B)[B", "decryptRsa", "([B)[B", "destroyAesKey", "(Ljava/lang/String;)V", "destroyRsaKey", "encryptAes", "Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "([B)Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "publicKeyBytes", "encryptRsa", "([B[B)[B", "generateAesKey", "getRandomIv", "()[B", "Ljava/security/PrivateKey;", "getRsaPrivateKey", "()Ljava/security/PrivateKey;", "Ljava/security/PublicKey;", "getRsaPublicKey", "()Ljava/security/PublicKey;", "Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "lookupRsaKeyPair", "()Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "requireRsaKeyPair", "signRsa", "signatureBytes", "", "verifySignatureLegacy", "([B[B[B)Z", "verifySignatureWithPSS", "Ljava/security/KeyStore;", "keystore", "Ljava/security/KeyStore;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@TargetApi(23)
@SourceDebugExtension({"SMAP\nSseKeystoreCryptoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SseKeystoreCryptoImpl.kt\ncom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n*L\n1#1,331:1\n1#2:332\n6#3,10:333\n*S KotlinDebug\n*F\n+ 1 SseKeystoreCryptoImpl.kt\ncom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl\n*L\n74#1:333,10\n*E\n"})
public final class n0 implements i0 {

    @NotNull
    public static final a b;
    public static int c = 72;
    public static int d = 2;
    public static int e = 1;
    public static int f;

    @NotNull
    private final KeyStore a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/core/crypto/SseKeystoreCryptoImpl$Companion;", "", "<init>", "()V", "", "AES_GCM_IV_LENGTH_BYTES", "I", "", "AES_GCM_NO_PADDING", "Ljava/lang/String;", "AES_KEY_BIT_LENGTH", "BLOCK_MODE_GCM", "BLOCK_MODE_NONE", "GCM_AUTH_TAG_LEN_BITS", "KEY_ALGORITHM_AES", "KEY_ALGORITHM_SHA2", "MGF_1", "PROVIDER_ANDROID_KEYSTORE", "RSA_ALIAS", "RSA_NONE_OAEPPADDING", "SHA256_WITH_RSA", "SHA_1", "SIGNATURE_ALGORITHM_PSS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = c;
        if (((e + i) * i) % d != p()) {
            int i2 = c;
            if (((e + i2) * i2) % d != f) {
                c = 90;
                f = r();
            }
            c = r();
            f = 3;
        }
        a aVar = new a(null);
        int iR = r();
        if ((iR * (e + iR)) % d != 0) {
            c = 51;
            f = 57;
        }
        b = aVar;
    }

    public n0() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Intrinsics.checkNotNullExpressionValue(keyStore, "getInstance(PROVIDER_AND…ORE).apply { load(null) }");
        this.a = keyStore;
    }

    public static int o() {
        return 2;
    }

    public static int p() {
        return 0;
    }

    public static int q() {
        return 1;
    }

    public static int r() {
        return 80;
    }

    private final PrivateKey s() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        int i = c;
        if (((e + i) * i) % o() != f) {
            c = r();
            f = 88;
        }
        int i2 = c;
        if ((i2 * (e + i2)) % o() != 0) {
            c = r();
            f = r();
        }
        c0 c0VarT = t();
        int i3 = c;
        if ((i3 * (e + i3)) % d != 0) {
            c = 78;
            f = 53;
        }
        return c0VarT.f();
    }

    private final c0 t() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        c0 c0VarV = v();
        if (c0VarV != null) {
            return c0VarV;
        }
        int i = c;
        if (((e + i) * i) % d != f) {
            c = r();
            f = r();
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("RSA key not found");
        int i2 = c;
        int iQ = (i2 * (q() + i2)) % d;
        if (((r() + e) * r()) % d != p()) {
            c = 75;
            f = 53;
        }
        if (iQ == 0) {
            throw illegalArgumentException;
        }
        c = 95;
        f = 36;
        throw illegalArgumentException;
    }

    private final byte[] u() {
        byte[] bArr = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        int i = c;
        if (((e + i) * i) % d != f) {
            c = r();
            f = r();
        }
        int i2 = c;
        int i3 = e;
        if ((i2 * (i2 + i3)) % d != 0) {
            c = 62;
            f = 41;
            if ((62 * (i3 + 62)) % o() != 0) {
                c = 1;
                f = r();
            }
        }
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    private final c0 v() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entry = this.a.getEntry("SDK_RSA_KEYS", null);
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
        c0 c0Var = new c0(publicKey, privateKey);
        int i = c;
        if (((e + i) * i) % d != f) {
            c = 24;
            f = 36;
        }
        if (((c + q()) * c) % d != p()) {
            c = 0;
            f = 55;
            if (0 % d != 0) {
                c = r();
                f = r();
            }
        }
        return c0Var;
    }

    @Override // wr0.i0
    @NotNull
    public synchronized byte[] a(@NotNull String str, @NotNull byte[] bArr) {
        SecretKey secretKey;
        try {
            Intrinsics.checkNotNullParameter(str, "keyAlias");
            Intrinsics.checkNotNullParameter(bArr, "data");
            try {
                int i = c;
                try {
                    if ((i * (e + i)) % d != 0) {
                        c = r();
                        e = 18;
                    }
                    KeyStore.Entry entry = this.a.getEntry(str, null);
                    Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
                    try {
                        secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
                        Intrinsics.checkNotNullExpressionValue(secretKey, "entry.secretKey");
                        int i2 = c;
                        if ((i2 * (e + i2)) % d != 0) {
                            c = 84;
                            e = 2;
                        }
                        int i3 = c;
                        if ((i3 * (e + i3)) % o() != 0) {
                            c = 51;
                            e = 44;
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
        } catch (Exception e5) {
            throw e5;
        }
        return x(secretKey, bArr);
    }

    @Override // wr0.i0
    @NotNull
    public synchronized g0 b(@NotNull byte[] bArr) {
        byte[] bArrU;
        SecretKey secretKeyGenerateKey;
        byte[] bArr2;
        try {
            Intrinsics.checkNotNullParameter(bArr, "data");
            try {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                bArrU = u();
                SecureRandom secureRandom = new SecureRandom();
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                keyGenerator.init(256, secureRandom);
                secretKeyGenerateKey = keyGenerator.generateKey();
                int i = c;
                int i2 = (e + i) * i;
                int iO = o();
                int i3 = c;
                if (((e + i3) * i3) % d != f) {
                    c = r();
                    f = 48;
                }
                if (i2 % iO != f) {
                    c = r();
                    f = r();
                    int i4 = c;
                    if ((i4 * (e + i4)) % d != 0) {
                        c = r();
                        f = r();
                    }
                }
                cipher.init(1, secretKeyGenerateKey, new GCMParameterSpec(128, bArrU, 0, bArrU.length));
                bArr2 = new byte[cipher.getOutputSize(bArr.length)];
                cipher.doFinal(bArr, 0, bArr.length, bArr2);
                Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "aesKey");
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Exception e3) {
            throw e3;
        }
        return new g0(bArrU, secretKeyGenerateKey, bArr2);
    }

    @Override // wr0.i0
    public void c() throws KeyStoreException {
        int i = c;
        if ((i * (e + i)) % d != 0) {
            c = 17;
            f = r();
        }
        KeyStore keyStore = this.a;
        int i2 = c;
        if (((e + i2) * i2) % d != f) {
            c = 80;
            f = r();
        }
        if (keyStore.containsAlias("SDK_RSA_KEYS")) {
            this.a.deleteEntry("SDK_RSA_KEYS");
        }
    }

    @Override // wr0.i0
    @NotNull
    public synchronized byte[] d(@NotNull SecretKey secretKey, @NotNull byte[] bArr, @NotNull byte[] bArr2) {
        byte[] bArrDoFinal;
        try {
            try {
                Intrinsics.checkNotNullParameter(secretKey, "secretKey");
                Intrinsics.checkNotNullParameter(bArr, "iv");
                Intrinsics.checkNotNullParameter(bArr2, "data");
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, bArr.length);
                    int i = c;
                    if ((i * (e + i)) % d != 0) {
                        c = 0;
                        f = 73;
                        if ((q() * c) % d != f) {
                            c = r();
                            f = r();
                        }
                    }
                    int i2 = c;
                    if ((i2 * (e + i2)) % d != 0) {
                        c = r();
                        f = 64;
                    }
                    cipher.init(2, secretKey, gCMParameterSpec);
                    bArrDoFinal = cipher.doFinal(bArr2);
                    Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "{\n            val cipher…r.doFinal(data)\n        }");
                } catch (Exception e2) {
                    try {
                        rrdmyaixwdidvtq.t0.c(e2);
                        bArrDoFinal = new byte[0];
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bArrDoFinal;
    }

    @Override // wr0.i0
    public synchronized boolean e(@NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull byte[] bArr3) {
        Signature signature;
        try {
            Intrinsics.checkNotNullParameter(bArr, "publicKeyBytes");
            Intrinsics.checkNotNullParameter(bArr2, "data");
            Intrinsics.checkNotNullParameter(bArr3, "signatureBytes");
            X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(bArr);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            int i = c;
            int i2 = e;
            int i3 = d;
            if (((i + i2) * i) % i3 != f) {
                if ((i * (i2 + i)) % i3 != 0) {
                    c = r();
                    f = 95;
                }
                int i4 = c;
                if ((i4 * (e + i4)) % d != 0) {
                    c = 6;
                    f = r();
                }
                c = r();
                f = 91;
            }
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(x509EncodedKeySpec);
            signature = Signature.getInstance("SHA256WithRSA/PSS");
            signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bArr2);
        } catch (Throwable th) {
            throw th;
        }
        return signature.verify(bArr3);
    }

    @Override // wr0.i0
    @NotNull
    public synchronized byte[] f(@NotNull String str, @NotNull byte[] bArr) {
        SecretKey secretKey;
        try {
            Intrinsics.checkNotNullParameter(str, "keyAlias");
            Intrinsics.checkNotNullParameter(bArr, "data");
            KeyStore keyStore = this.a;
            int i = c;
            if ((i * (e + i)) % d != 0) {
                c = 30;
                e = r();
            }
            KeyStore.Entry entry = keyStore.getEntry(str, null);
            Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
            KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) entry;
            int i2 = c;
            if ((i2 * (e + i2)) % d != 0) {
                c = r();
                e = r();
            }
            secretKey = secretKeyEntry.getSecretKey();
            Intrinsics.checkNotNullExpressionValue(secretKey, "entry.secretKey");
        } catch (Throwable th) {
            throw th;
        }
        return w(secretKey, bArr);
    }

    @Override // wr0.i0
    public synchronized void g(@NotNull String str) {
        try {
            Intrinsics.checkNotNullParameter(str, "keyAlias");
            if (this.a.containsAlias(str)) {
                return;
            }
            int i = c;
            int i2 = i * (e + i);
            int iR = r();
            if ((iR * (e + iR)) % d != 0) {
                c = r();
                f = 93;
            }
            if (i2 % d != 0) {
                c = 93;
                f = 6;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            KeyGenParameterSpec.Builder certificateSubject = new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal("CN = Secured Preference Store, O = InAuth"));
            int i3 = c;
            if ((i3 * (e + i3)) % d != 0) {
                c = r();
                f = 41;
            }
            KeyGenParameterSpec keyGenParameterSpecBuild = certificateSubject.setCertificateSerialNumber(BigInteger.ONE).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "Builder(\n            key…lse)\n            .build()");
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    @Override // wr0.i0
    @NotNull
    public synchronized byte[] h(@NotNull byte[] bArr) {
        int i;
        byte[] bArrSign;
        try {
            try {
                Intrinsics.checkNotNullParameter(bArr, "data");
                Signature signature = Signature.getInstance("SHA256WithRSA/PSS");
                int i2 = c;
                int i3 = e;
                int i4 = d;
                if (((i2 + i3) * i2) % i4 == f) {
                    try {
                        signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        signature.initSign(s());
                        signature.update(bArr);
                        i = c;
                        if (((e + i) * i) % d != f) {
                            c = 40;
                            f = 87;
                        }
                        bArrSign = signature.sign();
                        Intrinsics.checkNotNullExpressionValue(bArrSign, "signer.sign()");
                    } catch (Exception e2) {
                        throw e2;
                    }
                } else {
                    if ((i2 * (i3 + i2)) % i4 != 0) {
                        c = 59;
                        f = r();
                    }
                    try {
                        c = r();
                        f = 26;
                        signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        signature.initSign(s());
                        signature.update(bArr);
                        i = c;
                        if (((e + i) * i) % d != f) {
                            c = 40;
                            f = 87;
                        }
                        bArrSign = signature.sign();
                        Intrinsics.checkNotNullExpressionValue(bArrSign, "signer.sign()");
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Exception e5) {
            throw e5;
        }
        throw th;
        return bArrSign;
    }

    @Override // wr0.i0
    public synchronized void i(@NotNull String str) {
        try {
            try {
                Intrinsics.checkNotNullParameter(str, "keyAlias");
                int i = c;
                if ((i * (q() + i)) % d != 0) {
                    int i2 = c;
                    if ((i2 * (q() + i2)) % d != 0) {
                        c = 12;
                        d = r();
                    }
                    c = r();
                    d = r();
                    int iR = r();
                    if ((iR * (e + iR)) % d != 0) {
                        c = 28;
                        e = 94;
                    }
                }
                try {
                    this.a.deleteEntry(str);
                } catch (PackageManager.NameNotFoundException unused) {
                } catch (Exception e2) {
                    rrdmyaixwdidvtq.t0.c(e2);
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // wr0.i0
    public synchronized void j() {
        c0 c0VarV = v();
        int i = c;
        if ((i * (e + i)) % d != 0) {
            c = r();
            f = 19;
        }
        if (c0VarV == null) {
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("SDK_RSA_KEYS", 7);
            builder.setKeySize(NewHope.SENDB_BYTES);
            builder.setEncryptionPaddings("OAEPPadding");
            builder.setSignaturePaddings("PKCS1", "PSS");
            int i2 = c;
            if (((e + i2) * i2) % d != f) {
                c = r();
                f = 53;
            }
            builder.setDigests(McElieceCCA2KeyGenParameterSpec.SHA1, "SHA-256");
            builder.setRandomizedEncryptionRequired(false);
            KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "Builder(\n            /* …(false)\n        }.build()");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    c = 24;
                    keyPairGenerator.generateKeyPair();
                    t();
                    return;
                }
            }
        }
    }

    @Override // wr0.i0
    @NotNull
    public PublicKey k() {
        int i = c;
        int i2 = e;
        int i3 = d;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                c = r();
                f = r();
            }
            c = 55;
            f = 2;
        }
        return t().e();
    }

    @Override // wr0.i0
    @NotNull
    public byte[] l(@NotNull byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(bArr, "data");
        int iR = r();
        if ((iR * (e + iR)) % d != 0) {
            c = 83;
            f = 69;
        }
        PrivateKey privateKeyS = s();
        Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
        int i = c;
        if ((i * (e + i)) % d != 0) {
            c = 98;
            f = r();
        }
        cipher.init(2, privateKeyS, new OAEPParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA1, "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(data)");
        return bArrDoFinal;
    }

    @Override // wr0.i0
    public synchronized boolean m(@NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull byte[] bArr3) {
        Signature signature;
        try {
            Intrinsics.checkNotNullParameter(bArr, "publicKeyBytes");
            int i = c;
            if (((e + i) * i) % d != f) {
                c = 65;
                f = 12;
            }
            try {
                Intrinsics.checkNotNullParameter(bArr2, "data");
                Intrinsics.checkNotNullParameter(bArr3, "signatureBytes");
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
                signature = Signature.getInstance("SHA256WithRSAEncryption");
                int i2 = c;
                if (((e + i2) * i2) % d != f) {
                    c = 83;
                    f = 56;
                }
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(bArr2);
                int i3 = c;
                if (((e + i3) * i3) % d != f) {
                    c = r();
                    f = r();
                }
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Exception e3) {
            throw e3;
        }
        return signature.verify(bArr3);
    }

    @Override // wr0.i0
    @NotNull
    public synchronized byte[] n(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        int i = c;
        if ((i * (e + i)) % d != 0) {
            c = 93;
            f = 95;
        }
        try {
            Intrinsics.checkNotNullParameter(bArr, "publicKeyBytes");
            Intrinsics.checkNotNullParameter(bArr2, "data");
            X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(bArr);
            try {
                try {
                    throw null;
                } catch (Exception unused) {
                    c = r();
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(x509EncodedKeySpec);
                    Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
                    try {
                        cipher.init(1, publicKeyGeneratePublic, new OAEPParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA1, "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
                        byte[] bArrDoFinal = cipher.doFinal(bArr2);
                        int i2 = c;
                        if (((e + i2) * i2) % d != f) {
                            c = r();
                            f = r();
                        }
                        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(data)");
                        return bArrDoFinal;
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
    }

    @NotNull
    public synchronized byte[] w(@NotNull SecretKey secretKey, @NotNull byte[] bArr) {
        byte[] bArr2;
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(bArr, "data");
        byte[] bArrU = u();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKey, new GCMParameterSpec(128, bArrU, 0, bArrU.length));
        bArr2 = new byte[cipher.getOutputSize(bArr.length) + 12];
        System.arraycopy(bArrU, 0, bArr2, 0, 12);
        cipher.doFinal(bArr, 0, bArr.length, bArr2, 12);
        return bArr2;
    }

    @NotNull
    public synchronized byte[] x(@NotNull SecretKey secretKey, @NotNull byte[] bArr) {
        byte[] bArrDoFinal;
        try {
            Intrinsics.checkNotNullParameter(secretKey, "secretKey");
            Intrinsics.checkNotNullParameter(bArr, "data");
            byte[] bArr2 = new byte[12];
            System.arraycopy(bArr, 0, bArr2, 0, 12);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArr2, 0, 12));
            int length = bArr.length - 12;
            int i = c;
            int i2 = e;
            int i3 = d;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f;
            if (((i + i2) * i) % i3 != i5) {
                c = 29;
                f = 25;
            }
            if (i4 != i5) {
                int i6 = c;
                if (((i2 + i6) * i6) % i3 != f) {
                    c = r();
                    f = r();
                }
                c = 36;
                f = r();
            }
            bArrDoFinal = cipher.doFinal(bArr, 12, length);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(data, AES… AES_GCM_IV_LENGTH_BYTES)");
        } catch (Throwable th) {
            throw th;
        }
        return bArrDoFinal;
    }
}
