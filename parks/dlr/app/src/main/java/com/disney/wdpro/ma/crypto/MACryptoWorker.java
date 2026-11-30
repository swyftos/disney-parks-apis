package com.disney.wdpro.ma.crypto;

import com.google.ar.core.ImageMetadata;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H&J*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/crypto/MACryptoWorker;", "", "<init>", "()V", "encrypt", "Lcom/disney/wdpro/ma/crypto/MACryptoResult;", "", "key", "Ljava/security/Key;", "algorithmParameterSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "secret", "decrypt", "getCipherTransformation", "", "getProvider", "ma-crypto_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public abstract class MACryptoWorker {
    public static /* synthetic */ MACryptoResult decrypt$default(MACryptoWorker mACryptoWorker, Key key, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrypt");
        }
        if ((i & 2) != 0) {
            algorithmParameterSpec = null;
        }
        return mACryptoWorker.decrypt(key, algorithmParameterSpec, bArr);
    }

    public static /* synthetic */ MACryptoResult encrypt$default(MACryptoWorker mACryptoWorker, Key key, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encrypt");
        }
        if ((i & 2) != 0) {
            algorithmParameterSpec = null;
        }
        return mACryptoWorker.encrypt(key, algorithmParameterSpec, bArr);
    }

    @NotNull
    public abstract MACryptoResult<byte[]> decrypt(@NotNull Key key, @Nullable AlgorithmParameterSpec algorithmParameterSpec, @NotNull byte[] secret);

    @NotNull
    public abstract MACryptoResult<byte[]> encrypt(@NotNull Key key, @Nullable AlgorithmParameterSpec algorithmParameterSpec, @NotNull byte[] secret);

    @NotNull
    public abstract String getCipherTransformation();

    @NotNull
    public abstract String getProvider();
}
