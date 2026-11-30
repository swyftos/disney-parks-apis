package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0014¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/ReviewAndPurchasePromoLineItemDA;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA;", "actionsListener", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;)V", "getLayoutId", OppStringUtils.EMPTY_STRING, "()Ljava/lang/Integer;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewAndPurchasePromoLineItemDA extends BasePromoLineItemDA {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewAndPurchasePromoLineItemDA(@NotNull BasePromoLineItemDA.ActionListener actionListener) {
        super(actionListener);
        Intrinsics.checkNotNullParameter(actionListener, "actionsListener");
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA
    @NotNull
    protected Integer getLayoutId() {
        return Integer.valueOf(R.layout.opp_review_cart_product_item_promo_title_view);
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
