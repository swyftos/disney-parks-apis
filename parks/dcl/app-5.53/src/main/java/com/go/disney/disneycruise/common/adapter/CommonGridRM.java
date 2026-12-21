package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonGridDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonGridRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.ITEMS, "", "columns", "", "backgroundColor", "", "spacing", "horizontalPadding", "verticalPadding", "<init>", "(Ljava/util/List;ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)V", "getItems", "()Ljava/util/List;", "getColumns", "()I", "getBackgroundColor", "()Ljava/lang/String;", "getSpacing", "getHorizontalPadding", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVerticalPadding", "getViewType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonGridRM implements RecyclerViewType {
    private final String backgroundColor;
    private final int columns;
    private final Integer horizontalPadding;
    private final List<RecyclerViewType> items;
    private final int spacing;
    private final Integer verticalPadding;

    public int getViewType() {
        return 155;
    }

    public CommonGridRM(List<? extends RecyclerViewType> list, int i, String str, int i2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.ITEMS);
        this.items = list;
        this.columns = i;
        this.backgroundColor = str;
        this.spacing = i2;
        this.horizontalPadding = num;
        this.verticalPadding = num2;
    }

    public final List<RecyclerViewType> getItems() {
        return this.items;
    }

    public final int getColumns() {
        return this.columns;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getSpacing() {
        return this.spacing;
    }

    public final Integer getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public final Integer getVerticalPadding() {
        return this.verticalPadding;
    }
}
