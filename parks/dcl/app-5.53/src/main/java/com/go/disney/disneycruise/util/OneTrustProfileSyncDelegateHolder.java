package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneTrustProfileSyncDelegateHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegateHolder;", "", "<init>", "()V", "delegate", "Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate;", "getDelegate", "()Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate;", "setDelegate", "(Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegate;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OneTrustProfileSyncDelegateHolder {
    private volatile OneTrustProfileSyncDelegate delegate = OneTrustProfileSyncDelegate.NoOp.INSTANCE;

    @Inject
    public OneTrustProfileSyncDelegateHolder() {
    }

    public final OneTrustProfileSyncDelegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(OneTrustProfileSyncDelegate oneTrustProfileSyncDelegate) {
        Intrinsics.checkNotNullParameter(oneTrustProfileSyncDelegate, "<set-?>");
        this.delegate = oneTrustProfileSyncDelegate;
    }
}
