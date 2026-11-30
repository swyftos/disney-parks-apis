package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4QueryEnumerator;
import com.couchbase.lite.internal.fleece.FLArray;
import com.couchbase.lite.internal.fleece.FLArrayIterator;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4QueryEnumerator extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4QueryEnumerator();
    private final NativeImpl impl;

    public interface NativeImpl {
        void nFree(long j);

        long nGetColumns(long j);

        long nGetMissingColumns(long j);

        boolean nNext(long j) throws LiteCoreException;
    }

    C4QueryEnumerator(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public static /* synthetic */ void b(C4QueryEnumerator c4QueryEnumerator, Long l) {
        NativeImpl nativeImpl = c4QueryEnumerator.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.d3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4QueryEnumerator.b(this.a, (Long) obj);
            }
        });
    }

    static C4QueryEnumerator create(long j) {
        return new C4QueryEnumerator(NATIVE_IMPL, Preconditions.assertNotZero(j, "query enumerator peer"));
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        closePeer(null);
    }

    protected void finalize() throws Throwable {
        try {
            closePeer(LogDomain.QUERY);
        } finally {
            super.finalize();
        }
    }

    public FLArrayIterator getColumns() {
        return (FLArrayIterator) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.f3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return FLArray.unmanagedIterator(this.a.impl.nGetColumns(((Long) obj).longValue()));
            }
        });
    }

    public long getMissingColumns() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.g3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetMissingColumns(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public boolean next() throws LiteCoreException {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.e3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nNext(((Long) obj).longValue()));
            }
        })).booleanValue();
    }
}
