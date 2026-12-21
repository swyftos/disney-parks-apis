package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4BlobWriteStream extends C4NativePeer {
    private final C4BlobStore.NativeImpl impl;

    C4BlobWriteStream(C4BlobStore.NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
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
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobWriteStream$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nWrite(((Long) obj).longValue(), bArr, i);
            }
        });
    }

    public C4BlobKey computeBlobKey() throws LiteCoreException {
        return (C4BlobKey) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobWriteStream$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4BlobKey.create(this.f$0.impl.nComputeBlobKey(((Long) obj).longValue()));
            }
        });
    }

    public void install() throws Exception {
        final C4BlobStore.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobWriteStream$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                nativeImpl.nInstall(((Long) obj).longValue());
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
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
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobWriteStream$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4BlobWriteStream.m445$r8$lambda$uShCUiNDsfSjb_JDVEcS6_pUl8(this.f$0, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$uShCUiNDsfSjb_JDVEc-S6_pUl8, reason: not valid java name */
    public static /* synthetic */ void m445$r8$lambda$uShCUiNDsfSjb_JDVEcS6_pUl8(C4BlobWriteStream c4BlobWriteStream, Long l) {
        C4BlobStore.NativeImpl nativeImpl = c4BlobWriteStream.impl;
        if (nativeImpl != null) {
            nativeImpl.nCloseWriteStream(l.longValue());
        }
    }
}
