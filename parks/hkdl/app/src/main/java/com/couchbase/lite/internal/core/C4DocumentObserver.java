package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4DocumentObserver;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class C4DocumentObserver extends C4NativePeer {
    private final NativeImpl impl;
    private final Runnable listener;
    final long token;
    protected static final NativeImpl NATIVE_IMPL = new NativeC4DocumentObserver();
    protected static final TaggedWeakPeerBinding<C4DocumentObserver> BOUND_OBSERVERS = new TaggedWeakPeerBinding<>();

    public interface NativeImpl {
        long nCreate(long j, long j2, String str) throws LiteCoreException;

        void nFree(long j);
    }

    protected C4DocumentObserver(NativeImpl nativeImpl, long j, long j2, Runnable runnable) {
        super(j2);
        this.impl = nativeImpl;
        this.token = j;
        this.listener = runnable;
    }

    public static /* synthetic */ void a(C4DocumentObserver c4DocumentObserver, Long l) {
        BOUND_OBSERVERS.unbind(c4DocumentObserver.token);
        NativeImpl nativeImpl = c4DocumentObserver.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }

    static void callback(long j, long j2, String str) {
        Log.d(LogDomain.DATABASE, "C4CollectionDocObserver.callback @0x%x: %s (5d)", Long.valueOf(j), str, Long.valueOf(j2));
        C4DocumentObserver binding = BOUND_OBSERVERS.getBinding(j);
        if (binding == null) {
            return;
        }
        binding.listener.run();
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.b2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4DocumentObserver.a(this.a, (Long) obj);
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
