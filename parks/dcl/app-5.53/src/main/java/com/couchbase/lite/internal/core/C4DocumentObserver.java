package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4DocumentObserver;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    static void callback(long j, long j2, String str) {
        Log.d(LogDomain.DATABASE, "C4CollectionDocObserver.callback @0x%x: %s (5d)", Long.valueOf(j), str, Long.valueOf(j2));
        C4DocumentObserver binding = BOUND_OBSERVERS.getBinding(j);
        if (binding == null) {
            return;
        }
        binding.listener.run();
    }

    protected C4DocumentObserver(NativeImpl nativeImpl, long j, long j2, Runnable runnable) {
        super(j2);
        this.impl = nativeImpl;
        this.token = j;
        this.listener = runnable;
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
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4DocumentObserver$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4DocumentObserver.m458$r8$lambda$ARzUJtkgKqscBsebSsD3YWUPYM(this.f$0, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$ARzUJtkgK-qscBsebSsD3YWUPYM, reason: not valid java name */
    public static /* synthetic */ void m458$r8$lambda$ARzUJtkgKqscBsebSsD3YWUPYM(C4DocumentObserver c4DocumentObserver, Long l) {
        BOUND_OBSERVERS.unbind(c4DocumentObserver.token);
        NativeImpl nativeImpl = c4DocumentObserver.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }
}
