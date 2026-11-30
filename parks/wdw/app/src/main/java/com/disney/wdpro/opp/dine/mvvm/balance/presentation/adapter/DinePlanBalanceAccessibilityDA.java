package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA$DinePlanBalanceViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceDA$DinePlanBalanceViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanBalanceAccessibilityDA implements a<DinePlanBalanceDA.DinePlanBalanceViewHolder, DinePlanBalanceRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull DinePlanBalanceDA.DinePlanBalanceViewHolder holder, @NotNull DinePlanBalanceRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        d dVarK = new d(((RecyclerView.g0) holder).itemView.getContext()).m(item.getTitle()).k(R.string.opp_dine_accessibility_available_coupons_prefix).m(String.valueOf(item.getBalance())).k(R.string.opp_dine_accessibility_available_coupons_suffix).m(String.valueOf(item.getIssued())).k(R.string.opp_dine_accessibility_issued_coupons_suffix).m(String.valueOf(item.getRedeemed())).k(R.string.opp_dine_accessibility_redeemed_coupons_suffix);
        Intrinsics.checkNotNullExpressionValue(dVarK, "appendWithSeparator(...)");
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVarK.p());
    }
}
