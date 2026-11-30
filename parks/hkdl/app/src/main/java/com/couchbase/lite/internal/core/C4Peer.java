package com.couchbase.lite.internal.core;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.exec.CBLExecutor;
import com.couchbase.lite.internal.exec.Cleaner;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class C4Peer implements AutoCloseable {
    static final Cleaner CLEANER = new Cleaner("peer");
    static final CBLExecutor PEER_DISPOSER = new CBLExecutor("peer-free", 3, 3, 300, new LinkedBlockingQueue());
    final Cleaner.Cleanable cleaner;
    private final String name;
    private final PeerHolder peerHolder;

    public interface PeerCleaner {
        void dispose(long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class PeerHolder implements Cleaner.Cleanable {
        private final PeerCleaner cleaner;
        private final long createdAt = System.currentTimeMillis();
        protected final long id;
        private final AtomicReference<Exception> lifecycle;
        private final String name;
        private long peer;

        PeerHolder(String str, long j, PeerCleaner peerCleaner, boolean z) {
            this.id = j;
            this.cleaner = peerCleaner;
            this.peer = j;
            this.name = str;
            this.lifecycle = new AtomicReference<>((z || !CouchbaseLiteInternal.debugging()) ? null : new Exception("Created at:"));
        }

        public static /* synthetic */ void b(PeerHolder peerHolder, Exception exc) {
            peerHolder.getClass();
            Log.d(LogDomain.DATABASE, "Peer %s not explicitly closed", exc, peerHolder.name);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void disposeRef(PeerCleaner peerCleaner) {
            long j;
            synchronized (getPeerLock()) {
                j = this.peer;
                this.peer = 0L;
            }
            if (j == 0) {
                return;
            }
            peerCleaner.dispose(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void logBadCall() {
            Log.w(LogDomain.DATABASE, "Peer %s used after close", new Exception("Used at:", this.lifecycle.get()), this.name);
        }

        @Override // com.couchbase.lite.internal.exec.Cleaner.Cleanable
        @SuppressFBWarnings({"JLM_JSR166_UTILCONCURRENT_MONITORENTER"})
        public final void clean(boolean z) {
            final PeerCleaner peerCleaner = this.cleaner;
            if (peerCleaner != null) {
                if (z) {
                    C4Peer.PEER_DISPOSER.execute(new Runnable() { // from class: com.couchbase.lite.internal.core.t2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.disposeRef(peerCleaner);
                        }
                    });
                } else {
                    disposeRef(peerCleaner);
                }
            }
            final Exception exc = this.lifecycle.get();
            if (exc == null) {
                return;
            }
            if (z) {
                C4Peer.PEER_DISPOSER.execute(new Runnable() { // from class: com.couchbase.lite.internal.core.u2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4Peer.PeerHolder.b(this.a, exc);
                    }
                });
            } else {
                this.lifecycle.set(new Exception("Closed at:", exc));
            }
        }

        Object getPeerLock() {
            return this.name;
        }

        public String toString() {
            return "PeerHolder{" + Long.toHexString(this.peer) + " @" + this.createdAt + "}";
        }
    }

    private static class UncountedPeerHolder extends PeerHolder {
        UncountedPeerHolder(String str, long j, PeerCleaner peerCleaner, boolean z) {
            super(str, j, peerCleaner, z);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof PeerHolder) && ((PeerHolder) obj).id == this.id;
            }
            return true;
        }

        public int hashCode() {
            return (int) this.id;
        }
    }

    protected C4Peer(long j, PeerCleaner peerCleaner) {
        this(j, peerCleaner, true, false);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.cleaner.clean(false);
    }

    public final void dumpStats() {
        Log.w(LogDomain.DATABASE, CLEANER.getStats().toString());
        PEER_DISPOSER.dumpState();
    }

    protected final Object getPeerLock() {
        return this.peerHolder.getPeerLock();
    }

    public String toString() {
        return this.name;
    }

    protected final <E extends Exception> void voidWithPeerOrThrow(Fn.ConsumerThrows<Long, E> consumerThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                long j = this.peerHolder.peer;
                if (j != 0) {
                    consumerThrows.accept(Long.valueOf(j));
                } else {
                    this.peerHolder.logBadCall();
                    throw new CouchbaseLiteError("Closed peer");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <E extends Exception> void voidWithPeerOrWarn(Fn.ConsumerThrows<Long, E> consumerThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                long j = this.peerHolder.peer;
                if (j != 0) {
                    consumerThrows.accept(Long.valueOf(j));
                } else {
                    this.peerHolder.logBadCall();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R withPeerOrDefault(R r, Fn.NullableFunctionThrows<Long, R, E> nullableFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                long j = this.peerHolder.peer;
                if (j == 0) {
                    this.peerHolder.logBadCall();
                    return r;
                }
                R rApply = nullableFunctionThrows.apply(Long.valueOf(j));
                if (rApply != null) {
                    r = rApply;
                }
                return r;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R withPeerOrNull(Fn.NullableFunctionThrows<Long, R, E> nullableFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                long j = this.peerHolder.peer;
                if (j != 0) {
                    return nullableFunctionThrows.apply(Long.valueOf(j));
                }
                this.peerHolder.logBadCall();
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R withPeerOrThrow(Fn.NonNullFunctionThrows<Long, R, E> nonNullFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                long j = this.peerHolder.peer;
                if (j != 0) {
                    return nonNullFunctionThrows.apply(Long.valueOf(j));
                }
                this.peerHolder.logBadCall();
                throw new IllegalStateException("Closed peer");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected C4Peer(long j, PeerCleaner peerCleaner, boolean z) {
        this(j, peerCleaner, true, z);
    }

    protected C4Peer(long j, PeerCleaner peerCleaner, boolean z, boolean z2) {
        PeerHolder uncountedPeerHolder;
        String str = getClass().getSimpleName() + ClassUtils.objId(this);
        this.name = str;
        Preconditions.assertNotZero(j, "peer");
        if (z) {
            uncountedPeerHolder = new PeerHolder(str, j, peerCleaner, z2);
        } else {
            uncountedPeerHolder = new UncountedPeerHolder(str, j, peerCleaner, z2);
        }
        this.peerHolder = uncountedPeerHolder;
        this.cleaner = CLEANER.register(this, uncountedPeerHolder);
    }
}
