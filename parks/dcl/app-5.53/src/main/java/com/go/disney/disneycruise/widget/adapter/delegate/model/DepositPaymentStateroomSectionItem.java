package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentStateroomSectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentStateroomSectionItem;", "", "", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentStateroomItem;", OnBoardMetricsAnalyticsConstants.ITEMS, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentStateroomSectionItem {
    private final List<DepositPaymentStateroomItem> items;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DepositPaymentStateroomSectionItem) && Intrinsics.areEqual(this.items, ((DepositPaymentStateroomSectionItem) other).items);
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "DepositPaymentStateroomSectionItem(items=" + this.items + ')';
    }

    public DepositPaymentStateroomSectionItem(List<DepositPaymentStateroomItem> list) {
        Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.ITEMS);
        this.items = list;
    }

    public final List<DepositPaymentStateroomItem> getItems() {
        return this.items;
    }
}
