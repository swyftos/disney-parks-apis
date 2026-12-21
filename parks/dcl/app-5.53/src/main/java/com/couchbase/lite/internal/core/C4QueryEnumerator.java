package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4QueryEnumerator;
import com.couchbase.lite.internal.fleece.FLArray;
import com.couchbase.lite.internal.fleece.FLArrayIterator;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4QueryEnumerator extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4QueryEnumerator();
    private final NativeImpl impl;

    public interface NativeImpl {
        void nFree(long j);

        long nGetColumns(long j);

        long nGetMissingColumns(long j);

        boolean nNext(long j) throws LiteCoreException;
    }

    static C4QueryEnumerator create(long j) {
        return new C4QueryEnumerator(NATIVE_IMPL, Preconditions.assertNotZero(j, "query enumerator peer"));
    }

    C4QueryEnumerator(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public boolean next() throws LiteCoreException {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4QueryEnumerator$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nNext(((Long) obj).longValue()));
            }
        })).booleanValue();
    }

    public FLArrayIterator getColumns() {
        return (FLArrayIterator) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4QueryEnumerator$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return FLArray.unmanagedIterator(this.f$0.impl.nGetColumns(((Long) obj).longValue()));
            }
        });
    }

    public long getMissingColumns() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4QueryEnumerator$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetMissingColumns(((Long) obj).longValue()));
            }
        })).longValue();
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

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4QueryEnumerator$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4QueryEnumerator.$r8$lambda$N3YIOOGc5jbP44puwcs0omQ_DjM(this.f$0, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$N3YIOOGc5jbP44puwcs0omQ_DjM(C4QueryEnumerator c4QueryEnumerator, Long l) {
        NativeImpl nativeImpl = c4QueryEnumerator.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }
}
