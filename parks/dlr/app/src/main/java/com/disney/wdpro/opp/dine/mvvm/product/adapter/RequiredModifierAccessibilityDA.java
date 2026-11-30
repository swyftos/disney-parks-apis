package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0014¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifierAccessibilityDA;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ModifierAccessibilityDA;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA;", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "<init>", "()V", "onBindViewHolderAccessibility", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "holder", "model", "getVisibleModifiersCount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredModifierAccessibilityDA extends ModifierAccessibilityDA<RequiredModifiersDA.RequiredModifierViewHolder, RequiredModifierRecyclerModel> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ModifierAccessibilityDA
    public int getVisibleModifiersCount(@Nullable RequiredModifierRecyclerModel model) {
        if (model != null) {
            return model.getNoOfProductsToShow();
        }
        return 0;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ModifierAccessibilityDA
    public void onBindViewHolderAccessibility(@Nullable RequiredModifiersDA.RequiredModifierViewHolder holder, @Nullable RequiredModifierRecyclerModel model) {
        View view;
        super.onBindViewHolderAccessibility(holder, model);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d((holder == null || (view = ((RecyclerView.g0) holder).itemView) == null) ? null : view.getContext());
        if (model != null && model.isShowAllItems()) {
            if (model.isComboMealModifier()) {
                dVar.f(model.getTitle()).k(R.string.opp_dine_accessibility_header_suffix);
                if (holder != null) {
                    holder.setTitleContentDescription(dVar.p());
                    return;
                }
                return;
            }
            return;
        }
        dVar.f(holder != null ? holder.getMoreOptionsText() : null);
        if (model == null || !model.isExpanded()) {
            dVar.k(R.string.opp_dine_accessibility_button_suffix);
        }
        if (holder != null) {
            holder.setShowMoreOptionsContainerContentDescription(dVar.p(), model != null && model.isExpanded());
        }
    }
}
