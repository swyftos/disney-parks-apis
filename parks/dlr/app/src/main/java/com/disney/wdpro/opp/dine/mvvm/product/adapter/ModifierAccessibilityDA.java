package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0001*\n\b\u0001\u0010\u0004*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ModifierAccessibilityDA;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "PMVH", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "PMRM", "Lcom/disney/wdpro/commons/adapter/a;", "<init>", "()V", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getVisibleModifiersCount", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;)I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ModifierAccessibilityDA<PMVH extends ProductModifierViewHolder, PMRM extends ProductModifierRecyclerModel> implements com.disney.wdpro.commons.adapter.a<PMVH, PMRM> {
    public static final int $stable = 0;

    protected int getVisibleModifiersCount(PMRM model) {
        return -1;
    }

    @Override // 
    public void onBindViewHolderAccessibility(PMVH holder, PMRM model) {
        View view;
        Context context = (holder == null || (view = ((RecyclerView.g0) holder).itemView) == null) ? null : view.getContext();
        TextView textTitle = holder != null ? holder.getTextTitle() : null;
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(context).f(String.valueOf(textTitle != null ? textTitle.getText() : null));
        if (model != null && model.isComboMealModifier()) {
            dVarF.k(R.string.opp_dine_accessibility_header_suffix);
        }
        if (textTitle != null) {
            textTitle.setContentDescription(dVarF.p());
        }
        int visibleModifiersCount = getVisibleModifiersCount(model);
        if (visibleModifiersCount == -1) {
            AccessibilityUtil.setDescriptionToModifiers(holder != null ? holder.getContainerModifiers() : null);
            return;
        }
        AccessibilityUtil.setDescriptionToModifiers(holder != null ? holder.getContainerModifiers() : null, visibleModifiersCount);
        ViewGroup containerModifiersExpandable = holder != null ? holder.getContainerModifiersExpandable() : null;
        if (containerModifiersExpandable != null) {
            AccessibilityUtil.setDescriptionToModifiers(containerModifiersExpandable);
        }
    }
}
