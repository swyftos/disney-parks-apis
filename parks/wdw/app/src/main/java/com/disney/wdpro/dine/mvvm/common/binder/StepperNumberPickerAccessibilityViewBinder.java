package com.disney.wdpro.dine.mvvm.common.binder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.DineSearchStepperNumberPicker;
import h80.g;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerAccessibilityViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredAccessibilityViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$Model;", "<init>", "()V", "onBindViewHolderAccessibility", "", "holder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "item", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepperNumberPickerAccessibilityViewBinder extends WiredAccessibilityViewBinder<StepperNumberPickerViewBinder.Model> {
    @Inject
    public StepperNumberPickerAccessibilityViewBinder() {
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredAccessibilityViewBinder
    public void onBindViewHolderAccessibility(@NotNull CacheViewHolder holder, @NotNull StepperNumberPickerViewBinder.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        DineSearchStepperNumberPicker dineSearchStepperNumberPicker = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNull(dineSearchStepperNumberPicker, "null cannot be cast to non-null type com.disney.wdpro.dine.view.DineSearchStepperNumberPicker");
        DineSearchStepperNumberPicker dineSearchStepperNumberPicker2 = dineSearchStepperNumberPicker;
        View viewFindCachedViewById = holder.findCachedViewById(g.plus_button);
        if (viewFindCachedViewById != null) {
            viewFindCachedViewById.setContentDescription(viewFindCachedViewById.getContext().getString(R.string.dine_accessibility_party_size_plus, Integer.valueOf(dineSearchStepperNumberPicker2.getValue())));
        }
        View viewFindCachedViewById2 = holder.findCachedViewById(g.minus_button);
        if (viewFindCachedViewById2 != null) {
            viewFindCachedViewById2.setContentDescription(viewFindCachedViewById2.getContext().getString(R.string.dine_accessibility_party_size_minus, Integer.valueOf(dineSearchStepperNumberPicker2.getValue())));
        }
    }
}
