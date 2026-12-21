package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4NativePeer;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FLDictIterator extends C4NativePeer {
    private final FLDict dict;
    private final FLDict.NativeImpl impl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FLDictIterator(final FLDict.NativeImpl nativeImpl, FLDict fLDict) {
        super((Long) fLDict.withContent(new Fn.Function() { // from class: com.couchbase.lite.internal.fleece.FLDictIterator$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.Function
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nInit(((Long) obj).longValue()));
            }
        }));
        Objects.requireNonNull(nativeImpl);
        this.impl = nativeImpl;
        this.dict = fLDict;
    }

    public long getCount() {
        final FLDict.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLDictIterator$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetCount(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public void next() throws Exception {
        final FLDict.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLDictIterator$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nNext(((Long) obj).longValue()));
            }
        });
    }

    public String getKey() {
        final FLDict.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLDictIterator$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetKey(((Long) obj).longValue());
            }
        });
    }

    public FLValue getValue() {
        return (FLValue) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLDictIterator$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return FLValue.getFLValue(this.f$0.impl.nGetValue(((Long) obj).longValue()));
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
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.fleece.FLDictIterator$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                FLDictIterator.$r8$lambda$e1BJ_UUwxbGVI3OKJqOzwomZQQw(this.f$0, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$e1BJ_UUwxbGVI3OKJqOzwomZQQw(FLDictIterator fLDictIterator, Long l) {
        FLDict.NativeImpl nativeImpl = fLDictIterator.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }
}
