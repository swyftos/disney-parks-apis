package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4CollectionObserver;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.listener.ChangeNotifier;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4CollectionObserver extends C4NativePeer implements ChangeNotifier.C4ChangeProducer<C4DocumentChange> {
    private final NativeImpl impl;
    private final Runnable listener;
    final long token;
    private static final NativeImpl NATIVE_IMPL = new NativeC4CollectionObserver();
    private static final TaggedWeakPeerBinding<C4CollectionObserver> BOUND_OBSERVERS = new TaggedWeakPeerBinding<>();

    public interface NativeImpl {
        long nCreate(long j, long j2) throws LiteCoreException;

        void nFree(long j);

        C4DocumentChange[] nGetChanges(long j, int i);
    }

    static void callback(long j) {
        Log.d(LogDomain.DATABASE, "C4CollectionObserver.callback @%x", Long.valueOf(j));
        C4CollectionObserver binding = BOUND_OBSERVERS.getBinding(j);
        if (binding == null) {
            return;
        }
        binding.listener.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C4CollectionObserver newObserver(long j, Runnable runnable) throws LiteCoreException {
        return newObserver(NATIVE_IMPL, j, runnable);
    }

    static C4CollectionObserver newObserver(NativeImpl nativeImpl, long j, Runnable runnable) throws LiteCoreException {
        TaggedWeakPeerBinding<C4CollectionObserver> taggedWeakPeerBinding = BOUND_OBSERVERS;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4CollectionObserver c4CollectionObserver = new C4CollectionObserver(nativeImpl, jReserveKey, nativeImpl.nCreate(jReserveKey, j), runnable);
        taggedWeakPeerBinding.bind(jReserveKey, c4CollectionObserver);
        return c4CollectionObserver;
    }

    private C4CollectionObserver(NativeImpl nativeImpl, long j, long j2, Runnable runnable) {
        super(j2);
        this.impl = nativeImpl;
        this.token = j;
        this.listener = runnable;
    }

    @Override // com.couchbase.lite.internal.listener.ChangeNotifier.C4ChangeProducer
    public List<C4DocumentChange> getChanges(final int i) {
        return (List) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4CollectionObserver$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return C4CollectionObserver.$r8$lambda$RvSxmKXY6bsSRVw1_CijIuY27_Q(this.f$0, i, (Long) obj);
            }
        });
    }

    public static /* synthetic */ List $r8$lambda$RvSxmKXY6bsSRVw1_CijIuY27_Q(C4CollectionObserver c4CollectionObserver, int i, Long l) {
        C4DocumentChange[] c4DocumentChangeArrNGetChanges = c4CollectionObserver.impl.nGetChanges(l.longValue(), i);
        if (c4DocumentChangeArrNGetChanges.length <= 0) {
            return null;
        }
        return Arrays.asList(c4DocumentChangeArrNGetChanges);
    }

    @Override // java.lang.AutoCloseable, com.couchbase.lite.internal.listener.ChangeNotifier.C4ChangeProducer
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
        releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4CollectionObserver$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4CollectionObserver.$r8$lambda$DazaYxOEqdvpDnQApHGI7RRzr5A(this.f$0, (Long) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$DazaYxOEqdvpDnQApHGI7RRzr5A(C4CollectionObserver c4CollectionObserver, Long l) {
        BOUND_OBSERVERS.unbind(c4CollectionObserver.token);
        NativeImpl nativeImpl = c4CollectionObserver.impl;
        if (nativeImpl != null) {
            nativeImpl.nFree(l.longValue());
        }
    }
}
