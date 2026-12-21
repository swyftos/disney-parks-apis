package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.CouchbaseLiteError;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class MCollection implements Encodable {
    private final MContext context;
    private final AtomicInteger localMutations;
    private final boolean mutable;
    private final boolean mutableChildren;
    private final AtomicBoolean mutated;
    private final MCollection parent;
    private final MValue slot;

    protected MCollection(MContext mContext, boolean z) {
        this(null, null, mContext, z);
    }

    protected MCollection(MCollection mCollection, boolean z) {
        this(null, null, mCollection.getContext(), z);
    }

    protected MCollection(MValue mValue, MCollection mCollection, boolean z) {
        this(mValue, mCollection, (mValue.getValue() == null || mCollection == null) ? null : mCollection.getContext(), z);
        if (mValue.isMutated()) {
            this.mutated.set(true);
        }
    }

    private MCollection(MValue mValue, MCollection mCollection, MContext mContext, boolean z) {
        this.mutated = new AtomicBoolean();
        this.localMutations = new AtomicInteger();
        this.slot = mValue;
        this.context = mContext;
        this.parent = mCollection;
        this.mutable = z;
        this.mutableChildren = z;
    }

    public final boolean isMutable() {
        return this.mutable;
    }

    public final boolean hasMutableChildren() {
        return this.mutableChildren;
    }

    public boolean isMutated() {
        return this.mutated.get();
    }

    public final long getLocalMutationCount() {
        return this.localMutations.get();
    }

    public final MContext getContext() {
        return this.context;
    }

    public final String getStateString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mutable ? "+" : ".");
        sb.append(isMutated() ? "!" : ".");
        return sb.toString();
    }

    protected void assertOpen() {
        MContext mContext = this.context;
        if (mContext != null && mContext.isClosed()) {
            throw new CouchbaseLiteError("Cannot use a Fleece object after its parent has been closed");
        }
    }

    protected final void mutate() {
        mutate(true);
    }

    protected final void mutate(boolean z) {
        if (z) {
            this.localMutations.incrementAndGet();
        }
        if (this.mutated.getAndSet(true)) {
            return;
        }
        MValue mValue = this.slot;
        if (mValue != null) {
            mValue.mutate();
        }
        MCollection mCollection = this.parent;
        if (mCollection != null) {
            mCollection.mutate(false);
        }
    }
}
