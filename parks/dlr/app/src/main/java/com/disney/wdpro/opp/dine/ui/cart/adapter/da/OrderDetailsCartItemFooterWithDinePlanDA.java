package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\u0003H\u0014¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/OrderDetailsCartItemFooterWithDinePlanDA;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemFooterWithDinePlanDA;", "layoutResId", OppStringUtils.EMPTY_STRING, "<init>", "(I)V", "getLayoutResId", "()I", "getLayoutId", "()Ljava/lang/Integer;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailsCartItemFooterWithDinePlanDA extends BaseCartItemFooterWithDinePlanDA {
    public static final int $stable = 8;
    private final int layoutResId;

    public OrderDetailsCartItemFooterWithDinePlanDA(int i) {
        this.layoutResId = i;
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemFooterBaseDA
    @NotNull
    protected Integer getLayoutId() {
        return Integer.valueOf(this.layoutResId);
    }

    public final int getLayoutResId() {
        return this.layoutResId;
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BaseCartItemFooterWithDinePlanDA
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
