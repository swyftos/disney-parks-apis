package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.CouchbaseLiteError;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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

    protected void assertOpen() {
        MContext mContext = this.context;
        if (mContext != null && mContext.isClosed()) {
            throw new CouchbaseLiteError("Cannot use a Fleece object after its parent has been closed");
        }
    }

    public final MContext getContext() {
        return this.context;
    }

    public final long getLocalMutationCount() {
        return this.localMutations.get();
    }

    public final String getStateString() {
        StringBuilder sb = new StringBuilder();
        boolean z = this.mutable;
        String str = APCommerceConstants.POINT;
        sb.append(z ? TicketSalesConstants.PLUS_STRING : APCommerceConstants.POINT);
        if (isMutated()) {
            str = "!";
        }
        sb.append(str);
        return sb.toString();
    }

    public final boolean hasMutableChildren() {
        return this.mutableChildren;
    }

    public final boolean isMutable() {
        return this.mutable;
    }

    public boolean isMutated() {
        return this.mutated.get();
    }

    protected final void mutate() {
        mutate(true);
    }

    protected MCollection(MCollection mCollection, boolean z) {
        this(null, null, mCollection.getContext(), z);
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
}
