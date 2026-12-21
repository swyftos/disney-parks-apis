package com.couchbase.lite.internal.core;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class C4NativePeer implements AutoCloseable {
    private volatile Exception history;
    private volatile boolean open;
    private final long peer;

    protected final Object getPeerLock() {
        return this;
    }

    protected C4NativePeer(Long l) {
        this(((Long) Preconditions.assertNotNull(l, "peer handle")).longValue());
    }

    protected C4NativePeer(long j) {
        this.open = true;
        this.peer = Preconditions.assertNotZero(j, "peer handle");
        updateHistory(j, "Created at:");
    }

    public String toString() {
        return "@x" + Long.toHexString(this.peer);
    }

    protected final long getPeer() {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    return this.peer;
                }
                logBadCall();
                throw new CouchbaseLiteError("Operation on closed peer");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <E extends Exception> void withPeer(Fn.ConsumerThrows<Long, E> consumerThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    consumerThrows.accept(Long.valueOf(this.peer));
                } else {
                    logBadCall();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R withPeerOrNull(Fn.NullableFunctionThrows<Long, R, E> nullableFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    return nullableFunctionThrows.apply(Long.valueOf(this.peer));
                }
                logBadCall();
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R withPeerOrDefault(R r, Fn.NullableFunctionThrows<Long, R, E> nullableFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    R rApply = nullableFunctionThrows.apply(Long.valueOf(this.peer));
                    if (rApply != null) {
                        r = rApply;
                    }
                    return r;
                }
                logBadCall();
                return r;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <E extends Exception> void voidWithPeerOrThrow(Fn.ConsumerThrows<Long, E> consumerThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    consumerThrows.accept(Long.valueOf(this.peer));
                } else {
                    logBadCall();
                    throw new CouchbaseLiteError("Closed peer");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R nullableWithPeerOrThrow(Fn.NullableFunctionThrows<Long, R, E> nullableFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    return nullableFunctionThrows.apply(Long.valueOf(this.peer));
                }
                logBadCall();
                throw new CouchbaseLiteError("Closed peer");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R> R nonNullWithPeerOrThrow(Fn.NonNullFunction<Long, R> nonNullFunction) {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    return nonNullFunction.apply(Long.valueOf(this.peer));
                }
                logBadCall();
                throw new CouchbaseLiteError("Closed peer");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <R, E extends Exception> R withPeerOrThrow(Fn.NonNullFunctionThrows<Long, R, E> nonNullFunctionThrows) throws Exception {
        synchronized (getPeerLock()) {
            try {
                if (this.open) {
                    return nonNullFunctionThrows.apply(Long.valueOf(this.peer));
                }
                logBadCall();
                throw new CouchbaseLiteError("Closed peer");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <E extends Exception> void releasePeer(LogDomain logDomain, Fn.ConsumerThrows<Long, E> consumerThrows) throws Exception {
        long jReleasePeer = releasePeer(consumerThrows);
        if (CouchbaseLiteInternal.debugging()) {
            if (logDomain == null) {
                if (jReleasePeer == 0) {
                    logBadCall();
                }
            } else if (jReleasePeer != 0) {
                logCall(logDomain, "Expected this peer to have been closed previously");
            }
            updateHistory(jReleasePeer, "Released at:");
        }
    }

    private <E extends Exception> long releasePeer(Fn.ConsumerThrows<Long, E> consumerThrows) throws Exception {
        long jReleasePeerLocked;
        synchronized (getPeerLock()) {
            try {
                jReleasePeerLocked = releasePeerLocked();
                if (jReleasePeerLocked != 0 && consumerThrows != null) {
                    consumerThrows.accept(Long.valueOf(jReleasePeerLocked));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jReleasePeerLocked;
    }

    private long releasePeerLocked() {
        boolean z = this.open;
        this.open = false;
        if (z) {
            return this.peer;
        }
        return 0L;
    }

    private void updateHistory(long j, String str) {
        if (j == 0 || !CouchbaseLiteInternal.debugging()) {
            return;
        }
        this.history = new Exception(str, this.history);
    }

    private void logBadCall() {
        logCall(LogDomain.DATABASE, "Operation on closed native peer");
    }

    private void logCall(LogDomain logDomain, String str) {
        if (CouchbaseLiteInternal.debugging()) {
            Log.d(logDomain, "%s@0x%x: " + str, new Exception("At: ", this.history), getClass().getSimpleName(), Long.valueOf(this.peer));
        }
    }
}
