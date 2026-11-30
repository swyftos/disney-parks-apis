package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4Blob;
import com.couchbase.lite.internal.utils.Fn;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class C4BlobKey extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Blob();
    private final NativeImpl impl;

    public interface NativeImpl {
        void nFree(long j);

        long nFromString(String str) throws LiteCoreException;

        String nToString(long j);
    }

    public C4BlobKey(NativeImpl nativeImpl, String str) throws LiteCoreException {
        this(nativeImpl, nativeImpl.nFromString(str));
    }

    public static /* synthetic */ void a(C4BlobKey c4BlobKey, Long l) {
        NativeImpl nativeImpl = c4BlobKey.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.b
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4BlobKey.a(this.a, (Long) obj);
            }
        });
    }

    public static C4BlobKey create(String str) throws LiteCoreException {
        return new C4BlobKey(NATIVE_IMPL, str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        closePeer(null);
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

    @Override // com.couchbase.lite.internal.core.C4NativePeer
    public String toString() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrDefault(UXProxyConstants.Telemetry.UNKNOWN_VALUE, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.a
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nToString(((Long) obj).longValue());
            }
        });
    }

    private C4BlobKey(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public static C4BlobKey create(long j) {
        return new C4BlobKey(NATIVE_IMPL, j);
    }
}
