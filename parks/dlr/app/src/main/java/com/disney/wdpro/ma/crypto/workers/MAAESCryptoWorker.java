package com.disney.wdpro.ma.crypto.workers;

import com.disney.wdpro.ma.crypto.MACryptoResult;
import com.disney.wdpro.ma.crypto.MACryptoWorker;
import com.google.ar.core.ImageMetadata;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker;", "Lcom/disney/wdpro/ma/crypto/MACryptoWorker;", "<init>", "()V", "initVector", "", "getInitVector", "()[B", "setInitVector", "([B)V", "encrypt", "Lcom/disney/wdpro/ma/crypto/MACryptoResult;", "key", "Ljava/security/Key;", "algorithmParameterSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "secret", "decrypt", "getCipherTransformation", "", "getProvider", "getCipher", "Ljavax/crypto/Cipher;", "opMode", "", "setIV", "", "Companion", "ma-crypto_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAESCryptoWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAESCryptoWorker.kt\ncom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker\n+ 2 MACryptoResult.kt\ncom/disney/wdpro/ma/crypto/MACryptoResultKt\n*L\n1#1,61:1\n23#2,4:62\n23#2,4:66\n*S KotlinDebug\n*F\n+ 1 MAAESCryptoWorker.kt\ncom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker\n*L\n24#1:62,4\n28#1:66,4\n*E\n"})
public final class MAAESCryptoWorker extends MACryptoWorker {

    @NotNull
    private static final String AES_MODE = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_TYPE = "AES";

    @NotNull
    private static final String PROVIDER = "BC";
    public byte[] initVector;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker$Companion;", "", "<init>", "()V", "AES_MODE", "", "PROVIDER", "KEY_TYPE", "generateKey", "Ljavax/crypto/SecretKey;", "keySize", "", "ma-crypto_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SecretKey generateKey$default(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 128;
            }
            return companion.generateKey(i);
        }

        @NotNull
        public final SecretKey generateKey(int keySize) throws NoSuchAlgorithmException {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(MAAESCryptoWorker.KEY_TYPE);
            keyGenerator.init(keySize);
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
            return secretKeyGenerateKey;
        }

        private Companion() {
        }
    }

    @Inject
    public MAAESCryptoWorker() {
        setIV();
    }

    private final Cipher getCipher(int opMode, Key key, AlgorithmParameterSpec algorithmParameterSpec) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(getCipherTransformation());
        if ((algorithmParameterSpec instanceof IvParameterSpec) || (algorithmParameterSpec instanceof GCMParameterSpec)) {
            cipher.init(opMode, key, algorithmParameterSpec);
        } else {
            cipher.init(opMode, key);
        }
        Intrinsics.checkNotNullExpressionValue(cipher, "apply(...)");
        return cipher;
    }

    private final void setIV() {
        setInitVector(new byte[12]);
        SecureRandom.getInstanceStrong().nextBytes(getInitVector());
    }

    @Override // com.disney.wdpro.ma.crypto.MACryptoWorker
    @NotNull
    public MACryptoResult<byte[]> decrypt(@NotNull Key key, @Nullable AlgorithmParameterSpec algorithmParameterSpec, @NotNull byte[] secret) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(secret, "secret");
        try {
            return new MACryptoResult.Success(getCipher(2, key, algorithmParameterSpec).doFinal(secret));
        } catch (Exception e) {
            return new MACryptoResult.Error(e);
        }
    }

    @Override // com.disney.wdpro.ma.crypto.MACryptoWorker
    @NotNull
    public MACryptoResult<byte[]> encrypt(@NotNull Key key, @Nullable AlgorithmParameterSpec algorithmParameterSpec, @NotNull byte[] secret) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(secret, "secret");
        try {
            return new MACryptoResult.Success(getCipher(1, key, algorithmParameterSpec).doFinal(secret));
        } catch (Exception e) {
            return new MACryptoResult.Error(e);
        }
    }

    @Override // com.disney.wdpro.ma.crypto.MACryptoWorker
    @NotNull
    public String getCipherTransformation() {
        return AES_MODE;
    }

    @NotNull
    public final byte[] getInitVector() {
        byte[] bArr = this.initVector;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initVector");
        return null;
    }

    @Override // com.disney.wdpro.ma.crypto.MACryptoWorker
    @NotNull
    public String getProvider() {
        return PROVIDER;
    }

    public final void setInitVector(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.initVector = bArr;
    }
}
