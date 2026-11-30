package com.disney.wdpro.opp.dine.order.details.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BaseCartModifierDA;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/OrderDetailCartModifierWasabiSummaryDA;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierDA;", "<init>", "()V", "getLayoutId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailCartModifierWasabiSummaryDA extends BaseCartModifierDA {
    public static final int $stable = 0;

    public int getLayoutId() {
        return R.layout.opp_dine_order_detail_cart_item_optional_modifier_wasabi_summary;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }
}
