package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonGroupedViewWithBackgroundRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BA\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "backgroundRes", "", OnBoardMetricsAnalyticsConstants.ITEMS, "", "recyclerViewType", "marginTop", "marginBottom", "<init>", "(Ljava/lang/Integer;Ljava/util/List;ILjava/lang/Integer;Ljava/lang/Integer;)V", "getBackgroundRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItems", "()Ljava/util/List;", "getMarginTop", "getMarginBottom", "getViewType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonGroupedViewWithBackgroundRM implements RecyclerViewType {
    private final Integer backgroundRes;
    private final List<RecyclerViewType> items;
    private final Integer marginBottom;
    private final Integer marginTop;
    private final int recyclerViewType;

    public CommonGroupedViewWithBackgroundRM(Integer num, List<? extends RecyclerViewType> list, int i, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.ITEMS);
        this.backgroundRes = num;
        this.items = list;
        this.recyclerViewType = i;
        this.marginTop = num2;
        this.marginBottom = num3;
    }

    public /* synthetic */ CommonGroupedViewWithBackgroundRM(Integer num, List list, int i, Integer num2, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, list, i, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : num3);
    }

    public final Integer getBackgroundRes() {
        return this.backgroundRes;
    }

    public final List<RecyclerViewType> getItems() {
        return this.items;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    /* JADX INFO: renamed from: getViewType, reason: from getter */
    public int getRecyclerViewType() {
        return this.recyclerViewType;
    }
}
