package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.impl.NativeC4Blob;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class C4BlobStore extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Blob();
    private final NativeImpl impl;

    public interface NativeImpl {
        void nCloseReadStream(long j);

        void nCloseWriteStream(long j);

        long nComputeBlobKey(long j) throws LiteCoreException;

        long nCreate(long j, byte[] bArr) throws LiteCoreException;

        void nDelete(long j, long j2) throws LiteCoreException;

        long nGetBlobStore(long j) throws LiteCoreException;

        FLSliceResult nGetContents(long j, long j2) throws LiteCoreException;

        String nGetFilePath(long j, long j2) throws LiteCoreException;

        long nGetLength(long j) throws LiteCoreException;

        long nGetSize(long j, long j2);

        void nInstall(long j) throws LiteCoreException;

        long nOpenReadStream(long j, long j2) throws LiteCoreException;

        long nOpenWriteStream(long j) throws LiteCoreException;

        int nRead(long j, byte[] bArr, int i, long j2) throws LiteCoreException;

        void nSeek(long j, long j2) throws LiteCoreException;

        void nWrite(long j, byte[] bArr, int i) throws LiteCoreException;
    }

    private static final class UnmanagedC4BlobStore extends C4BlobStore {
        UnmanagedC4BlobStore(NativeImpl nativeImpl, long j) {
            super(nativeImpl, j);
        }
    }

    public static C4BlobStore create(long j) throws LiteCoreException {
        NativeImpl nativeImpl = NATIVE_IMPL;
        return new UnmanagedC4BlobStore(nativeImpl, nativeImpl.nGetBlobStore(j));
    }

    private C4BlobStore(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    C4BlobStore(long j) {
        this(NATIVE_IMPL, j);
    }

    public long getSize(final C4BlobKey c4BlobKey) {
        return ((Long) withPeerOrDefault(-1L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(this.f$0.impl.nGetSize(((Long) obj).longValue(), c4BlobKey.getHandle()));
            }
        })).longValue();
    }

    public FLSliceResult getContents(final C4BlobKey c4BlobKey) throws LiteCoreException {
        return (FLSliceResult) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetContents(((Long) obj).longValue(), c4BlobKey.getHandle());
            }
        });
    }

    public String getFilePath(final C4BlobKey c4BlobKey) throws LiteCoreException {
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetFilePath(((Long) obj).longValue(), c4BlobKey.getHandle());
            }
        });
    }

    public C4BlobKey create(final byte[] bArr) throws LiteCoreException {
        return (C4BlobKey) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4BlobKey.create(this.f$0.impl.nCreate(((Long) obj).longValue(), bArr));
            }
        });
    }

    public void delete(final C4BlobKey c4BlobKey) throws Exception {
        withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nDelete(((Long) obj).longValue(), c4BlobKey.getHandle());
            }
        });
    }

    public static /* synthetic */ C4BlobReadStream $r8$lambda$xYB3nl6mr9dXS0wbKFNG9SQD4Dc(C4BlobStore c4BlobStore, C4BlobKey c4BlobKey, Long l) {
        c4BlobStore.getClass();
        NativeImpl nativeImpl = c4BlobStore.impl;
        return new C4BlobReadStream(nativeImpl, nativeImpl.nOpenReadStream(l.longValue(), c4BlobKey.getHandle()));
    }

    public C4BlobReadStream openReadStream(final C4BlobKey c4BlobKey) throws LiteCoreException {
        return (C4BlobReadStream) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4BlobStore.$r8$lambda$xYB3nl6mr9dXS0wbKFNG9SQD4Dc(this.f$0, c4BlobKey, (Long) obj);
            }
        });
    }

    public C4BlobWriteStream openWriteStream() throws LiteCoreException {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return new C4BlobWriteStream(nativeImpl, ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4BlobStore$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nOpenWriteStream(((Long) obj).longValue()));
            }
        })).longValue());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        releasePeer(null, null);
    }
}
