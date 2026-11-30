package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4BlobReadStream extends C4NativePeer {
    private final C4BlobStore.NativeImpl impl;

    C4BlobReadStream(C4BlobStore.NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public static /* synthetic */ void b(C4BlobReadStream c4BlobReadStream, Long l) {
        C4BlobStore.NativeImpl nativeImpl = c4BlobReadStream.impl;
        if (nativeImpl != null) {
            nativeImpl.nCloseReadStream(l.longValue());
        }
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.e
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4BlobReadStream.b(this.a, (Long) obj);
            }
        });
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

    public long getLength() throws LiteCoreException {
        final C4BlobStore.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.f
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetLength(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public int read(final byte[] bArr, final int i, final long j) throws LiteCoreException {
        return ((Integer) withPeerOrDefault(0, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.c
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Integer.valueOf(this.a.impl.nRead(((Long) obj).longValue(), bArr, i, j));
            }
        })).intValue();
    }

    public void seek(final long j) throws LiteCoreException {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.d
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nSeek(((Long) obj).longValue(), j);
            }
        });
    }
}
