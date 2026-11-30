package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0003H\u0014¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/OrderDetailPromoLineItemDA;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA;", "layoutResId", OppStringUtils.EMPTY_STRING, "actionsListener", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;", "<init>", "(ILcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;)V", "getLayoutId", "()Ljava/lang/Integer;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailPromoLineItemDA extends BasePromoLineItemDA {
    public static final int $stable = 8;
    private final int layoutResId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailPromoLineItemDA(int i, @NotNull BasePromoLineItemDA.ActionListener actionListener) {
        super(actionListener);
        Intrinsics.checkNotNullParameter(actionListener, "actionsListener");
        this.layoutResId = i;
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA
    @NotNull
    protected Integer getLayoutId() {
        return Integer.valueOf(this.layoutResId);
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
