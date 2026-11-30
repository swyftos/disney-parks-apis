package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifierAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "<init>", "()V", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OptionalModifierAccessibilityDA implements com.disney.wdpro.commons.adapter.a<OptionalModifiersDA.ViewHolder, OptionalModifierRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull OptionalModifiersDA.ViewHolder holder, @NotNull OptionalModifierRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(context).f(model.getTitle());
        boolean zIsExpanded = model.isExpanded();
        if (!zIsExpanded) {
            ProductModifierItemRecyclerModel selectedModifier = model.getSelectedModifier();
            if (selectedModifier == null || selectedModifier.getPrice() <= 0) {
                dVarF.m(model.getPriceOrDetail(context));
            } else {
                dVarF = AccessibilityUtil.appendPriceDescriptionWithSeparator(context, dVarF, selectedModifier.getPrice());
            }
        }
        dVarF.k(R.string.opp_dine_accessibility_button_suffix).k(zIsExpanded ? R.string.opp_dine_accessibility_open : R.string.opp_dine_accessibility_closed);
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVarF.p());
        AccessibilityUtil.setDescriptionToModifiers(holder.getContainerModifiers());
        ((RecyclerView.g0) holder).itemView.setTag(Boolean.valueOf(zIsExpanded));
    }
}
