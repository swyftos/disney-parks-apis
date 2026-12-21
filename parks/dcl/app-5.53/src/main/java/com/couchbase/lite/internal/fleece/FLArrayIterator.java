package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4NativePeer;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class FLArrayIterator extends C4NativePeer {
    protected final FLArray.NativeImpl impl;

    @Override // java.lang.AutoCloseable
    public abstract void close();

    static final class UnmanagedFLArrayIterator extends FLArrayIterator {
        UnmanagedFLArrayIterator(FLArray.NativeImpl nativeImpl, long j) {
            super(nativeImpl, j);
        }

        @Override // com.couchbase.lite.internal.fleece.FLArrayIterator, java.lang.AutoCloseable
        public void close() throws Exception {
            releasePeer(null, null);
        }
    }

    static final class ManagedFLArrayIterator extends FLArrayIterator {
        private final FLArray array;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ManagedFLArrayIterator(final FLArray.NativeImpl nativeImpl, FLArray fLArray) {
            super(nativeImpl, (Long) fLArray.withContent(new Fn.Function() { // from class: com.couchbase.lite.internal.fleece.FLArrayIterator$ManagedFLArrayIterator$$ExternalSyntheticLambda1
                @Override // com.couchbase.lite.internal.utils.Fn.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(nativeImpl.nInit(((Long) obj).longValue()));
                }
            }));
            Objects.requireNonNull(nativeImpl);
            this.array = fLArray;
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

        private void closePeer(LogDomain logDomain) throws Exception {
            releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.fleece.FLArrayIterator$ManagedFLArrayIterator$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) {
                    FLArrayIterator.ManagedFLArrayIterator.$r8$lambda$xgtcteVnOIeYcNnTAScYoVo2ab0(this.f$0, (Long) obj);
                }
            });
        }

        public static /* synthetic */ void $r8$lambda$xgtcteVnOIeYcNnTAScYoVo2ab0(ManagedFLArrayIterator managedFLArrayIterator, Long l) {
            FLArray.NativeImpl nativeImpl = managedFLArrayIterator.impl;
            if (nativeImpl != null) {
                nativeImpl.nFree(l.longValue());
            }
        }
    }

    FLArrayIterator(FLArray.NativeImpl nativeImpl, Long l) {
        super(l);
        this.impl = nativeImpl;
    }

    FLArrayIterator(FLArray.NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public FLValue getValueAt(final int i) {
        return (FLValue) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLArrayIterator$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return FLArrayIterator.$r8$lambda$bBYRrAk0gBkVBXzxKaZyV8ehtSw(this.f$0, i, (Long) obj);
            }
        });
    }

    public static /* synthetic */ FLValue $r8$lambda$bBYRrAk0gBkVBXzxKaZyV8ehtSw(FLArrayIterator fLArrayIterator, int i, Long l) {
        long jNGetValueAt = fLArrayIterator.impl.nGetValueAt(l.longValue(), i);
        if (jNGetValueAt == 0) {
            return null;
        }
        return FLValue.getFLValue(jNGetValueAt);
    }

    public void next() throws Exception {
        final FLArray.NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLArrayIterator$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nNext(((Long) obj).longValue()));
            }
        });
    }

    public FLValue getValue() {
        return (FLValue) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.fleece.FLArrayIterator$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return FLArrayIterator.m476$r8$lambda$kgh8Rdjmrj7Ectthl5n3zYvavw(this.f$0, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$kgh8Rdjmrj7Ectthl5-n3zYvavw, reason: not valid java name */
    public static /* synthetic */ FLValue m476$r8$lambda$kgh8Rdjmrj7Ectthl5n3zYvavw(FLArrayIterator fLArrayIterator, Long l) {
        long jNGetValue = fLArrayIterator.impl.nGetValue(l.longValue());
        if (jNGetValue == 0) {
            return null;
        }
        return FLValue.getFLValue(jNGetValue);
    }
}
