package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.adapters.PassAndGuestsInfoDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.model.PassAndGuestsInfoTextItem;
import com.disney.wdpro.commons.adapter.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PassAndGuestsInfoAccessibilityAdapter implements a<PassAndGuestsInfoDelegateAdapter.APPassSelectionHeaderViewHolder, PassAndGuestsInfoTextItem> {
    public void onBindViewHolderAccessibility(PassAndGuestsInfoDelegateAdapter.APPassSelectionHeaderViewHolder aPPassSelectionHeaderViewHolder, PassAndGuestsInfoTextItem passAndGuestsInfoTextItem) {
        ((RecyclerView.g0) aPPassSelectionHeaderViewHolder).itemView.setImportantForAccessibility(2);
    }
}
