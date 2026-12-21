package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RecentPurchasesViewState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentPurchaseEntryViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewRM;", "T", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;", "recentPurchasesViewState", "data", "<init>", "(Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;Ljava/lang/Object;)V", "", "getViewType", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;", "getRecentPurchasesViewState", "()Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;", "setRecentPurchasesViewState", "(Lcom/go/disney/disneycruise/common/model/RecentPurchasesViewState;)V", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RecentPurchaseEntryViewRM<T> implements RecyclerViewType, Serializable {
    private final T data;
    private RecentPurchasesViewState recentPurchasesViewState;

    public int getViewType() {
        return 134;
    }

    public String toString() {
        return "RecentPurchaseEntryViewRM(recentPurchasesViewState=" + this.recentPurchasesViewState + ", data=" + this.data + ')';
    }

    public RecentPurchaseEntryViewRM(RecentPurchasesViewState recentPurchasesViewState, T t) {
        Intrinsics.checkNotNullParameter(recentPurchasesViewState, "recentPurchasesViewState");
        this.recentPurchasesViewState = recentPurchasesViewState;
        this.data = t;
    }

    public final T getData() {
        return this.data;
    }

    public final RecentPurchasesViewState getRecentPurchasesViewState() {
        return this.recentPurchasesViewState;
    }

    public boolean equals(Object other) {
        if (other instanceof RecentPurchaseEntryViewRM) {
            return ((RecentPurchaseEntryViewRM) other).getViewType() == getViewType();
        }
        return super.equals(other);
    }

    public int hashCode() {
        return this.recentPurchasesViewState.hashCode();
    }
}
