package com.disney.wdpro.locationservices.location_regions.security.crypto_workers;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\fJ.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\fJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoWorker;", "<init>", "()V", "encrypt", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoResult;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "key", "Ljava/security/Key;", "algorithmParameterSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "secret", "(Ljava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decrypt", "getCipherTransformation", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getProvider", "getCipher", "Ljavax/crypto/Cipher;", "opMode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAESCryptoWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AESCryptoWorker.kt\ncom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker\n+ 2 CryptoResult.kt\ncom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoResultKt\n*L\n1#1,36:1\n20#2,4:37\n20#2,4:41\n*S KotlinDebug\n*F\n+ 1 AESCryptoWorker.kt\ncom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker\n*L\n10#1:37,4\n14#1:41,4\n*E\n"})
public final class AESCryptoWorker extends CryptoWorker {

    @NotNull
    private static final String AES_MODE = "AES/CBC/PKCS5PADDING";

    @NotNull
    private static final String PROVIDER = "BC";

    @Inject
    public AESCryptoWorker() {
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

    @Override // com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoWorker
    @Nullable
    public Object decrypt(@NotNull Key key, @Nullable AlgorithmParameterSpec algorithmParameterSpec, @NotNull byte[] bArr, @NotNull Continuation<? super CryptoResult<byte[]>> continuation) {
        try {
            return new CryptoResult.Success(getCipher(2, key, algorithmParameterSpec).doFinal(bArr));
        } catch (Exception e) {
            return new CryptoResult.Error(e);
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoWorker
    @Nullable
    public Object encrypt(@NotNull Key key, @Nullable AlgorithmParameterSpec algorithmParameterSpec, @NotNull byte[] bArr, @NotNull Continuation<? super CryptoResult<byte[]>> continuation) {
        try {
            return new CryptoResult.Success(getCipher(1, key, algorithmParameterSpec).doFinal(bArr));
        } catch (Exception e) {
            return new CryptoResult.Error(e);
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoWorker
    @NotNull
    public String getCipherTransformation() {
        return AES_MODE;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoWorker
    @NotNull
    public String getProvider() {
        return PROVIDER;
    }
}
