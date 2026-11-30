package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartFooterRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$CartFooterViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$CartFooterViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartFooterAccessibilityDA implements com.disney.wdpro.commons.adapter.a<DinePlanCartFooterDA.CartFooterViewHolder, DinePlanCartFooterRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull DinePlanCartFooterDA.CartFooterViewHolder holder, @NotNull DinePlanCartFooterRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getTotalPrice() > 0) {
            Context context = ((RecyclerView.g0) holder).itemView.getContext();
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
            dVar.f(holder.getSubtotalText());
            com.disney.wdpro.support.accessibility.d dVarAppendPriceDescriptionWithSeparator = AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVar, item.getTotalPrice());
            Intrinsics.checkNotNullExpressionValue(dVarAppendPriceDescriptionWithSeparator, "appendPriceDescriptionWithSeparator(...)");
            holder.setSubtotalContentDescription(dVarAppendPriceDescriptionWithSeparator.p());
        }
    }
}
