package com.disney.wdpro.opp.dine.review.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0014¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/OrderDetailDinePlanSummaryReadyForPickUpDA;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseDinePlanSummaryDA;", "<init>", "()V", "getLayoutId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "()Ljava/lang/Integer;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailDinePlanSummaryReadyForPickUpDA extends BaseDinePlanSummaryDA {
    public static final int $stable = 8;

    @Override // com.disney.wdpro.opp.dine.review.adapter.BaseDinePlanSummaryDA
    @NotNull
    protected Integer getLayoutId() {
        return Integer.valueOf(R.layout.opp_dine_plan_order_detail_summary_view_ready_for_pick_up);
    }

    @Override // com.disney.wdpro.opp.dine.review.adapter.BaseDinePlanSummaryDA
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
