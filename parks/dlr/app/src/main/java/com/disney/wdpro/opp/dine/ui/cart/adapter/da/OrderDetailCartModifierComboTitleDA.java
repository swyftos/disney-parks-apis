package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/OrderDetailCartModifierComboTitleDA;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartModifierComboTitleDA;", "comboTitleLayoutId", OppStringUtils.EMPTY_STRING, "<init>", "(I)V", "getLayoutId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailCartModifierComboTitleDA extends BaseCartModifierComboTitleDA {
    public static final int $stable = 0;
    private final int comboTitleLayoutId;

    public OrderDetailCartModifierComboTitleDA(int i) {
        this.comboTitleLayoutId = i;
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BaseCartModifierComboTitleDA
    /* JADX INFO: renamed from: getLayoutId, reason: from getter */
    public int getComboTitleLayoutId() {
        return this.comboTitleLayoutId;
    }

    @Override // com.disney.wdpro.opp.dine.ui.cart.adapter.da.BaseCartModifierComboTitleDA
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }
}
