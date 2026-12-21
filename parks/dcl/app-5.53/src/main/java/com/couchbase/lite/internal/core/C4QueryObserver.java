package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4QueryObserver;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4QueryObserver extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4QueryObserver();
    static final TaggedWeakPeerBinding<C4QueryObserver> QUERY_OBSERVER_CONTEXT = new TaggedWeakPeerBinding<>();
    private final Fn.Function<Long, C4QueryEnumerator> c4QueryEnumeratorFactory;
    private final QueryChangeCallback callback;
    private final NativeImpl impl;
    private final long token;

    public interface NativeImpl {
        long nCreate(long j, long j2);

        void nEnable(long j);

        void nFree(long j);
    }

    @FunctionalInterface
    public interface QueryChangeCallback {
        void onQueryChanged(C4QueryEnumerator c4QueryEnumerator, LiteCoreException liteCoreException);
    }

    public static C4QueryObserver create(C4Query c4Query, QueryChangeCallback queryChangeCallback) {
        return create(NATIVE_IMPL, new Fn.Function() { // from class: com.couchbase.lite.internal.core.C4QueryObserver$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.Function
            public final Object apply(Object obj) {
                return C4QueryEnumerator.create(((Long) obj).longValue());
            }
        }, c4Query, queryChangeCallback);
    }

    static C4QueryObserver create(final NativeImpl nativeImpl, Fn.Function<Long, C4QueryEnumerator> function, C4Query c4Query, QueryChangeCallback queryChangeCallback) {
        TaggedWeakPeerBinding<C4QueryObserver> taggedWeakPeerBinding = QUERY_OBSERVER_CONTEXT;
        final long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4QueryObserver c4QueryObserver = new C4QueryObserver(nativeImpl, ((Long) c4Query.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4QueryObserver$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nCreate(jReserveKey, ((Long) obj).longValue()));
            }
        })).longValue(), function, jReserveKey, queryChangeCallback);
        taggedWeakPeerBinding.bind(jReserveKey, c4QueryObserver);
        return c4QueryObserver;
    }

    static void onQueryChanged(long j, long j2, int i, int i2, String str) {
        C4QueryObserver binding = QUERY_OBSERVER_CONTEXT.getBinding(j);
        if (binding == null) {
            Log.w(LogDomain.QUERY, "No observer for token: " + j);
            return;
        }
        binding.queryChanged(j2, i, i2, str);
    }

    C4QueryObserver(NativeImpl nativeImpl, long j, Fn.Function<Long, C4QueryEnumerator> function, long j2, QueryChangeCallback queryChangeCallback) {
        super(j);
        this.impl = nativeImpl;
        this.c4QueryEnumeratorFactory = function;
        this.token = j2;
        this.callback = queryChangeCallback;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        QUERY_OBSERVER_CONTEXT.unbind(this.token);
        closePeer(null);
    }

    @Override // com.couchbase.lite.internal.core.C4NativePeer
    public String toString() {
        return "C4QueryObserver{" + ClassUtils.objId(this) + "/" + super.toString() + ": " + this.token + "}";
    }

    public void enable() {
        this.impl.nEnable(getPeer());
    }

    protected void finalize() throws Throwable {
        try {
            closePeer(LogDomain.LISTENER);
        } finally {
            super.finalize();
        }
    }

    void queryChanged(long j, int i, int i2, String str) {
        this.callback.onQueryChanged(j == 0 ? null : this.c4QueryEnumeratorFactory.apply(Long.valueOf(j)), i2 != 0 ? new LiteCoreException(i, i2, str) : null);
    }

    private void closePeer(LogDomain logDomain) throws Exception {
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4QueryObserver$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4QueryObserver.m468$r8$lambda$KlkP0p8NAFetUpyNGB_XHKia0Y(this.f$0, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$KlkP0p-8NAFetUpyNGB_XHKia0Y, reason: not valid java name */
    public static /* synthetic */ void m468$r8$lambda$KlkP0p8NAFetUpyNGB_XHKia0Y(C4QueryObserver c4QueryObserver, Long l) {
        NativeImpl nativeImpl = c4QueryObserver.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }
}
