package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4Index;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4Index extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Index();
    private final NativeImpl impl;

    public interface NativeImpl {
        long nBeginUpdate(long j, int i) throws LiteCoreException;

        void nReleaseIndex(long j);
    }

    public static C4Index create(long j) {
        return new C4Index(NATIVE_IMPL, j);
    }

    C4Index(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public C4IndexUpdater beginUpdate(final int i) throws LiteCoreException {
        return (C4IndexUpdater) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Index$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return C4Index.$r8$lambda$kwMv9wCft1NTTHiSR3Xuja1Eh24(this.f$0, i, (Long) obj);
            }
        });
    }

    public static /* synthetic */ C4IndexUpdater $r8$lambda$kwMv9wCft1NTTHiSR3Xuja1Eh24(C4Index c4Index, int i, Long l) throws LiteCoreException {
        long jNBeginUpdate = c4Index.impl.nBeginUpdate(l.longValue(), i);
        if (jNBeginUpdate == 0) {
            return null;
        }
        return C4IndexUpdater.create(jNBeginUpdate);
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
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Index$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Index.$r8$lambda$Jwe32eTfSuHjZ2L_h0OQSJ0X9Wc(this.f$0, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$Jwe32eTfSuHjZ2L_h0OQSJ0X9Wc(C4Index c4Index, Long l) {
        NativeImpl nativeImpl = c4Index.impl;
        if (nativeImpl != null) {
            nativeImpl.nReleaseIndex(l.longValue());
        }
    }
}
