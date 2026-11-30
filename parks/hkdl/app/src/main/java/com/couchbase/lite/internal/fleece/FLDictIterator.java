package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4NativePeer;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class FLDictIterator extends C4NativePeer {
    private final FLDict dict;
    private final FLDict.NativeImpl impl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FLDictIterator(final FLDict.NativeImpl nativeImpl, FLDict fLDict) {
        super((Long) fLDict.withContent(new Fn.Function() { // from class: com.couchbase.lite.internal.fleece.h
            @Override // com.couchbase.lite.internal.utils.Fn.Function
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nInit(((Long) obj).longValue()));
            }
        }));
        Objects.requireNonNull(nativeImpl);
        this.impl = nativeImpl;
        this.dict = fLDict;
    }

    public static /* synthetic */ void b(FLDictIterator fLDictIterator, Long l) {
        FLDict.NativeImpl nativeImpl = fLDictIterator.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.fleece.g
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                FLDictIterator.b(this.a, (Long) obj);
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

    public long getCount() {
        final FLDict.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.j
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetCount(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public String getKey() {
        final FLDict.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.f
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetKey(((Long) obj).longValue());
            }
        });
    }

    public FLValue getValue() {
        return (FLValue) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.k
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return FLValue.getFLValue(this.a.impl.nGetValue(((Long) obj).longValue()));
            }
        });
    }

    public void next() throws Exception {
        final FLDict.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.i
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nNext(((Long) obj).longValue()));
            }
        });
    }
}
