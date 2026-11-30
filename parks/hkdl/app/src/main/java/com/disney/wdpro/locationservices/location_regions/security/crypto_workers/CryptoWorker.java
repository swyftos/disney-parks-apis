package com.disney.wdpro.locationservices.location_regions.security.crypto_workers;

import com.couchbase.lite.internal.core.C4Constants;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\fJ0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\fJ\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoWorker;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "encrypt", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoResult;", C4Constants.LogDomain.DEFAULT, "key", "Ljava/security/Key;", "algorithmParameterSpec", "Ljava/security/spec/AlgorithmParameterSpec;", "secret", "(Ljava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decrypt", "getCipherTransformation", C4Constants.LogDomain.DEFAULT, "getProvider", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class CryptoWorker {
    public static /* synthetic */ Object decrypt$default(CryptoWorker cryptoWorker, Key key, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrypt");
        }
        if ((i & 2) != 0) {
            algorithmParameterSpec = null;
        }
        return cryptoWorker.decrypt(key, algorithmParameterSpec, bArr, continuation);
    }

    public static /* synthetic */ Object encrypt$default(CryptoWorker cryptoWorker, Key key, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encrypt");
        }
        if ((i & 2) != 0) {
            algorithmParameterSpec = null;
        }
        return cryptoWorker.encrypt(key, algorithmParameterSpec, bArr, continuation);
    }

    public abstract Object decrypt(Key key, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, Continuation<? super CryptoResult<byte[]>> continuation);

    public abstract Object encrypt(Key key, AlgorithmParameterSpec algorithmParameterSpec, byte[] bArr, Continuation<? super CryptoResult<byte[]>> continuation);

    public abstract String getCipherTransformation();

    public abstract String getProvider();
}
