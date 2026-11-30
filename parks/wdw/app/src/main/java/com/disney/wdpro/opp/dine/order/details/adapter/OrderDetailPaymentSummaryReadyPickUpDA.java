package com.disney.wdpro.opp.dine.order.details.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailPaymentSummaryReadyPickUpDA;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA;", "<init>", "()V", "getLayoutId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getSvcDetailLayoutId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailPaymentSummaryReadyPickUpDA extends BaseOrderDetailPaymentSummaryDA {
    public static final int $stable = 0;

    @Override // com.disney.wdpro.opp.dine.order.details.adapter.BaseOrderDetailPaymentSummaryDA
    public int getLayoutId() {
        return R.layout.opp_dine_order_detail_payment_details_ready_for_pick_up;
    }

    @Override // com.disney.wdpro.opp.dine.order.details.adapter.BaseOrderDetailPaymentSummaryDA
    public int getSvcDetailLayoutId() {
        return R.layout.opp_dine_svc_item_ready_for_pick_up_layout;
    }

    @Override // com.disney.wdpro.opp.dine.order.details.adapter.BaseOrderDetailPaymentSummaryDA
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
