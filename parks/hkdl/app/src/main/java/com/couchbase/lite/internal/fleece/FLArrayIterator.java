package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4NativePeer;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class FLArrayIterator extends C4NativePeer {
    protected final FLArray.NativeImpl impl;

    static final class ManagedFLArrayIterator extends FLArrayIterator {
        private final FLArray array;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ManagedFLArrayIterator(final FLArray.NativeImpl nativeImpl, FLArray fLArray) {
            super(nativeImpl, (Long) fLArray.withContent(new Fn.Function() { // from class: com.couchbase.lite.internal.fleece.e
                @Override // com.couchbase.lite.internal.utils.Fn.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(nativeImpl.nInit(((Long) obj).longValue()));
                }
            }));
            Objects.requireNonNull(nativeImpl);
            this.array = fLArray;
        }

        private void closePeer(LogDomain logDomain) throws Exception {
            releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.fleece.d
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) {
                    FLArrayIterator.ManagedFLArrayIterator.f(this.a, (Long) obj);
                }
            });
        }

        public static /* synthetic */ void f(ManagedFLArrayIterator managedFLArrayIterator, Long l) {
            FLArray.NativeImpl nativeImpl = managedFLArrayIterator.impl;
            if (nativeImpl != null) {
                nativeImpl.nFree(l.longValue());
            }
        }

        @Override // com.couchbase.lite.internal.fleece.FLArrayIterator, java.lang.AutoCloseable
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
    }

    static final class UnmanagedFLArrayIterator extends FLArrayIterator {
        UnmanagedFLArrayIterator(FLArray.NativeImpl nativeImpl, long j) {
            super(nativeImpl, j);
        }

        @Override // com.couchbase.lite.internal.fleece.FLArrayIterator, java.lang.AutoCloseable
        public void close() throws Exception {
            releasePeer(null, null);
        }
    }

    FLArrayIterator(FLArray.NativeImpl nativeImpl, Long l) {
        super(l);
        this.impl = nativeImpl;
    }

    public static /* synthetic */ FLValue a(FLArrayIterator fLArrayIterator, int i, Long l) {
        long jNGetValueAt = fLArrayIterator.impl.nGetValueAt(l.longValue(), i);
        if (jNGetValueAt == 0) {
            return null;
        }
        return FLValue.getFLValue(jNGetValueAt);
    }

    public static /* synthetic */ FLValue b(FLArrayIterator fLArrayIterator, Long l) {
        long jNGetValue = fLArrayIterator.impl.nGetValue(l.longValue());
        if (jNGetValue == 0) {
            return null;
        }
        return FLValue.getFLValue(jNGetValue);
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public FLValue getValue() {
        return (FLValue) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.b
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return FLArrayIterator.b(this.a, (Long) obj);
            }
        });
    }

    public FLValue getValueAt(final int i) {
        return (FLValue) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.c
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return FLArrayIterator.a(this.a, i, (Long) obj);
            }
        });
    }

    public void next() throws Exception {
        final FLArray.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.a
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nNext(((Long) obj).longValue()));
            }
        });
    }

    FLArrayIterator(FLArray.NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }
}
