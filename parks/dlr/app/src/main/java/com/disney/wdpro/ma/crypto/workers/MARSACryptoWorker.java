package com.disney.wdpro.ma.crypto.workers;

import com.disney.wdpro.ma.crypto.MACryptoResult;
import com.disney.wdpro.ma.crypto.MACryptoWorker;
import com.google.ar.core.ImageMetadata;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/crypto/workers/MARSACryptoWorker;", "Lcom/disney/wdpro/ma/crypto/MACryptoWorker;", "<init>", "()V", "encrypt", "Lcom/disney/wdpro/ma/crypto/MACryptoResult;", MARSACryptoWorker.PROVIDER, "key", "Ljava/security/Key;", "algorithmParameterSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "secret", "decrypt", "getCipherTransformation", MARSACryptoWorker.PROVIDER, "getProvider", "getCipher", "Ljavax/crypto/Cipher;", "opMode", MARSACryptoWorker.PROVIDER, "createPublicKeyFromString", "Ljava/security/interfaces/RSAPublicKey;", "keyString", "createPrivateKeyFromString", "Ljava/security/interfaces/RSAPrivateKey;", "Companion", "ma-crypto_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMARSACryptoWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MARSACryptoWorker.kt\ncom/disney/wdpro/ma/crypto/workers/MARSACryptoWorker\n+ 2 MACryptoResult.kt\ncom/disney/wdpro/ma/crypto/MACryptoResultKt\n*L\n1#1,61:1\n23#2,4:62\n23#2,4:66\n*S KotlinDebug\n*F\n+ 1 MARSACryptoWorker.kt\ncom/disney/wdpro/ma/crypto/workers/MARSACryptoWorker\n*L\n19#1:62,4\n23#1:66,4\n*E\n"})
public final class MARSACryptoWorker extends MACryptoWorker {

    @NotNull
    private static final String PROVIDER = "";

    @NotNull
    private static final String RSA = "RSA";

    @NotNull
    private static final String RSA_SCHEME = "RSA/ECB/PKCS1Padding";

    @Inject
    public MARSACryptoWorker() {
    }

    private final Cipher getCipher(int opMode, Key key, AlgorithmParameterSpec algorithmParameterSpec) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(getCipherTransformation());
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            cipher.init(opMode, key, algorithmParameterSpec);
        } else {
            cipher.init(opMode, key);
        }
        Intrinsics.checkNotNullExpressionValue(cipher, "apply(...)");
        return cipher;
    }

    @NotNull
    public final RSAPrivateKey createPrivateKeyFromString(@NotNull String keyString) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(keyString, "keyString");
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance(RSA).generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(keyString)));
        Intrinsics.checkNotNull(privateKeyGeneratePrivate, "null cannot be cast to non-null type java.security.interfaces.RSAPrivateKey");
        return (RSAPrivateKey) privateKeyGeneratePrivate;
    }

    @NotNull
    public final RSAPublicKey createPublicKeyFromString(@NotNull String keyString) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(keyString, "keyString");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(RSA).generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(keyString)));
        Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        return (RSAPublicKey) publicKeyGeneratePublic;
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
        return RSA_SCHEME;
    }

    @Override // com.disney.wdpro.ma.crypto.MACryptoWorker
    @NotNull
    public String getProvider() {
        return PROVIDER;
    }
}
