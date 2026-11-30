package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4Index;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4Index extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Index();
    private final NativeImpl impl;

    public interface NativeImpl {
        long nBeginUpdate(long j, int i) throws LiteCoreException;

        void nReleaseIndex(long j);
    }

    C4Index(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
    }

    public static /* synthetic */ void a(C4Index c4Index, Long l) {
        NativeImpl nativeImpl = c4Index.impl;
        if (nativeImpl != null) {
            nativeImpl.nReleaseIndex(l.longValue());
        }
    }

    public static /* synthetic */ C4IndexUpdater b(C4Index c4Index, int i, Long l) throws LiteCoreException {
        long jNBeginUpdate = c4Index.impl.nBeginUpdate(l.longValue(), i);
        if (jNBeginUpdate == 0) {
            return null;
        }
        return C4IndexUpdater.create(jNBeginUpdate);
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.c2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Index.a(this.a, (Long) obj);
            }
        });
    }

    public static C4Index create(long j) {
        return new C4Index(NATIVE_IMPL, j);
    }

    public C4IndexUpdater beginUpdate(final int i) throws LiteCoreException {
        return (C4IndexUpdater) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.d2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return C4Index.b(this.a, i, (Long) obj);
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
}
