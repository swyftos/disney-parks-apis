package com.go.disney.disneycruise.common.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CommonGroupedViewWithBackgroundDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\f2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R+\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundRM;", "", "", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "<init>", "(Ljava/util/Map;)V", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.ITEMS, "", "setItems", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA$ViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA$ViewHolder;Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundRM;)V", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "commonGroupedViewAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCommonGroupedViewWithBackgroundDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonGroupedViewWithBackgroundDA.kt\ncom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n1863#3,2:63\n*S KotlinDebug\n*F\n+ 1 CommonGroupedViewWithBackgroundDA.kt\ncom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA\n*L\n45#1:63,2\n*E\n"})
public final class CommonGroupedViewWithBackgroundDA implements DelegateAdapter<ViewHolder, CommonGroupedViewWithBackgroundRM> {
    private DclBaseAdapter commonGroupedViewAdapter;
    private final Map<Integer, DelegateAdapter<?, ?>> map;

    public CommonGroupedViewWithBackgroundDA(Map<Integer, ? extends DelegateAdapter<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX);
        this.map = map;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Map<Integer, DelegateAdapter<?, ?>> map = this.map;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.commonGroupedViewAdapter = new DclBaseAdapter(map, context);
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, CommonGroupedViewWithBackgroundRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.initRecyclerView();
        ViewGroup.LayoutParams layoutParams = holder.getRecyclerViewWithBackground().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        List<RecyclerViewType> items = item.getItems();
        if (items != null) {
            setItems(items);
        }
        Integer backgroundRes = item.getBackgroundRes();
        if (backgroundRes != null) {
            ((RecyclerView.ViewHolder) holder).itemView.setBackgroundResource(backgroundRes.intValue());
        }
        Integer marginTop = item.getMarginTop();
        if (marginTop != null) {
            marginLayoutParams.topMargin = ((RecyclerView.ViewHolder) holder).itemView.getContext().getResources().getDimensionPixelSize(marginTop.intValue());
        }
        Integer marginBottom = item.getMarginBottom();
        if (marginBottom != null) {
            marginLayoutParams.bottomMargin = ((RecyclerView.ViewHolder) holder).itemView.getContext().getResources().getDimensionPixelSize(marginBottom.intValue());
        }
        holder.getRecyclerViewWithBackground().setLayoutParams(marginLayoutParams);
    }

    private final void setItems(List<? extends RecyclerViewType> items) {
        for (RecyclerViewType recyclerViewType : items) {
            DclBaseAdapter dclBaseAdapter = this.commonGroupedViewAdapter;
            if (dclBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonGroupedViewAdapter");
                dclBaseAdapter = null;
            }
            DclBaseAdapter.addItem$default(dclBaseAdapter, recyclerViewType, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: CommonGroupedViewWithBackgroundDA.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/CommonGroupedViewWithBackgroundDA;Landroid/view/ViewGroup;)V", "recyclerViewWithBackground", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerViewWithBackground", "()Landroidx/recyclerview/widget/RecyclerView;", "initRecyclerView", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final RecyclerView recyclerViewWithBackground;
        final /* synthetic */ CommonGroupedViewWithBackgroundDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommonGroupedViewWithBackgroundDA commonGroupedViewWithBackgroundDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.layout_common_backgrounded_view, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = commonGroupedViewWithBackgroundDA;
            RecyclerView recyclerViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.recyclerViewWithBackground);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.recyclerViewWithBackground = recyclerViewFindViewById;
        }

        public final RecyclerView getRecyclerViewWithBackground() {
            return this.recyclerViewWithBackground;
        }

        public final void initRecyclerView() {
            RecyclerView recyclerView = this.recyclerViewWithBackground;
            RecyclerView.Adapter adapter = this.this$0.commonGroupedViewAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonGroupedViewAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }
}
