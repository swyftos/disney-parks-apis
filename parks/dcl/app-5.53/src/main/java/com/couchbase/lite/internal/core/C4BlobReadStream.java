package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4BlobReadStream extends C4NativePeer {
    private final C4BlobStore.NativeImpl impl;

    C4BlobReadStream(C4BlobStore.NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public int read(final byte[] bArr, final int i, final long j) throws LiteCoreException {
        return ((Integer) withPeerOrDefault(0, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobReadStream$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Integer.valueOf(this.f$0.impl.nRead(((Long) obj).longValue(), bArr, i, j));
            }
        })).intValue();
    }

    public long getLength() throws LiteCoreException {
        final C4BlobStore.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobReadStream$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetLength(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public void seek(final long j) throws LiteCoreException {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobReadStream$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSeek(((Long) obj).longValue(), j);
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

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobReadStream$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4BlobReadStream.m443$r8$lambda$NF_amg14opYhMwIaRHx75MqOO4(this.f$0, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$NF_amg14opYhMwIaRHx75M-qOO4, reason: not valid java name */
    public static /* synthetic */ void m443$r8$lambda$NF_amg14opYhMwIaRHx75MqOO4(C4BlobReadStream c4BlobReadStream, Long l) {
        C4BlobStore.NativeImpl nativeImpl = c4BlobReadStream.impl;
        if (nativeImpl != null) {
            nativeImpl.nCloseReadStream(l.longValue());
        }
    }
}
