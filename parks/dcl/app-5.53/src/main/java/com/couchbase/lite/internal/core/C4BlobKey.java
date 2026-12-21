package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4Blob;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4BlobKey extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Blob();
    private final NativeImpl impl;

    public interface NativeImpl {
        void nFree(long j);

        long nFromString(String str) throws LiteCoreException;

        String nToString(long j);
    }

    public static C4BlobKey create(String str) throws LiteCoreException {
        return new C4BlobKey(NATIVE_IMPL, str);
    }

    public static C4BlobKey create(long j) {
        return new C4BlobKey(NATIVE_IMPL, j);
    }

    public C4BlobKey(NativeImpl nativeImpl, String str) throws LiteCoreException {
        this(nativeImpl, nativeImpl.nFromString(str));
    }

    private C4BlobKey(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        closePeer(null);
    }

    @Override // com.couchbase.lite.internal.core.C4NativePeer
    public String toString() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrDefault("unknown", new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobKey$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nToString(((Long) obj).longValue());
            }
        });
    }

    protected void finalize() throws Throwable {
        try {
            closePeer(LogDomain.DATABASE);
        } finally {
            super.finalize();
        }
    }

    long getHandle() {
        return getPeer();
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobKey$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4BlobKey.$r8$lambda$_ij6IKEPP4f8gNzWzNvsuNEtm_E(this.f$0, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$_ij6IKEPP4f8gNzWzNvsuNEtm_E(C4BlobKey c4BlobKey, Long l) {
        NativeImpl nativeImpl = c4BlobKey.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }
}
