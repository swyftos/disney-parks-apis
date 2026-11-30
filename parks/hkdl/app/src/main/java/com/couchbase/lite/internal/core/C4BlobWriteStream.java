package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4BlobWriteStream extends C4NativePeer {
    private final C4BlobStore.NativeImpl impl;

    C4BlobWriteStream(C4BlobStore.NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.q
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4BlobWriteStream.f(this.a, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void f(C4BlobWriteStream c4BlobWriteStream, Long l) {
        C4BlobStore.NativeImpl nativeImpl = c4BlobWriteStream.impl;
        if (nativeImpl != null) {
            nativeImpl.nCloseWriteStream(l.longValue());
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        closePeer(null);
    }

    public C4BlobKey computeBlobKey() throws LiteCoreException {
        return (C4BlobKey) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.n
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4BlobKey.create(this.a.impl.nComputeBlobKey(((Long) obj).longValue()));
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

    public void install() throws Exception {
        final C4BlobStore.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.o
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                nativeImpl.nInstall(((Long) obj).longValue());
            }
        });
    }

    public void write(byte[] bArr) throws Exception {
        Preconditions.assertNotNull(bArr, "bytes");
        write(bArr, bArr.length);
    }

    public void write(final byte[] bArr, final int i) throws Exception {
        Preconditions.assertNotNull(bArr, "bytes");
        if (i <= 0) {
            return;
        }
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.p
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nWrite(((Long) obj).longValue(), bArr, i);
            }
        });
    }
}
