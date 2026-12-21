package com.couchbase.lite.internal.replicator;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class BaseReplicator implements AutoCloseable {
    private C4Replicator c4Replicator;
    private final Object lock = new Object();
    protected final Executor dispatcher = CouchbaseLiteInternal.getExecutionService().getSerialExecutor();
    private String id = getReplId(null) + ClassUtils.objId(this);

    protected BaseReplicator() {
    }

    protected final void setC4Replicator(C4Replicator c4Replicator) throws Exception {
        setC4ReplicatorInternal(c4Replicator);
    }

    protected final String getId() {
        String str;
        synchronized (getReplicatorLock()) {
            str = this.id;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final C4Replicator getC4Replicator() {
        C4Replicator c4Replicator;
        synchronized (getReplicatorLock()) {
            c4Replicator = this.c4Replicator;
        }
        return c4Replicator;
    }

    protected final void closeC4Replicator() {
        setC4ReplicatorInternal(null);
    }

    protected final Object getReplicatorLock() {
        return this.lock;
    }

    private void setC4ReplicatorInternal(C4Replicator c4Replicator) throws Exception {
        String str;
        C4Replicator c4Replicator2;
        String replId;
        synchronized (getReplicatorLock()) {
            str = this.id;
            c4Replicator2 = this.c4Replicator;
            replId = getReplId(c4Replicator);
            this.id = replId + ClassUtils.objId(this);
            this.c4Replicator = c4Replicator;
        }
        Log.d(LogDomain.REPLICATOR, "%s: new c4Repl: %s", str, replId, this);
        if (c4Replicator2 != null) {
            c4Replicator2.close();
        }
    }

    private String getReplId(C4Replicator c4Replicator) {
        return c4Replicator == null ? "unattached" : c4Replicator.getReplId();
    }
}
