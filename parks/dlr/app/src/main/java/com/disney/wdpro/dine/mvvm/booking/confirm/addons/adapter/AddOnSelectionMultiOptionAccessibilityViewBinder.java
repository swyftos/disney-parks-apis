package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.model.ContentDescriptionBuilderExtKt;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.view.DineAddOnStepper;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionMultiOptionAccessibilityViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredAccessibilityViewBinder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionMultiOptionViewBinder$Model;", "<init>", "()V", "onBindViewHolderAccessibility", "", "holder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "model", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSelectionMultiOptionAccessibilityViewBinder extends WiredAccessibilityViewBinder<AddOnSelectionMultiOptionViewBinder.Model> {
    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredAccessibilityViewBinder, com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull CacheViewHolder holder, @NotNull AddOnSelectionMultiOptionViewBinder.Model model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.disney.wdpro.dine.view.DineAddOnStepper");
        DineAddOnStepper dineAddOnStepper = (DineAddOnStepper) view;
        d dVarF = new d(dineAddOnStepper.getContext()).f(model.getDescription());
        Intrinsics.checkNotNullExpressionValue(dVarF, "append(...)");
        Context context = dineAddOnStepper.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dineAddOnStepper.setContentDescription(ContentDescriptionBuilderExtKt.appendPriceDescription(dVarF, context, model.getPrice(), true).p());
    }
}
