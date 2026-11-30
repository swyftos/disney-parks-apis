package com.disney.wdpro.ticketcommerce.ui.adapters.accessibility;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;

/* JADX INFO: loaded from: classes28.dex */
public class CurrentSelectionsAccessibilityAdapter implements com.disney.wdpro.commons.adapter.a<HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder, HeaderTitleAndDescriptionItem> {
    public void onBindViewHolderAccessibility(HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder headerTitleAndDescriptionViewHolder, HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        ((RecyclerView.g0) headerTitleAndDescriptionViewHolder).itemView.setContentDescription(headerTitleAndDescriptionItem.getAnnounceAccessibilityContent());
    }
}
