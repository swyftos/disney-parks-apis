package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.model.TitleAndDescriptionTextItem;
import com.disney.wdpro.commons.adapter.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TitleAndTextAccessibilityAdapter implements a<HeaderDelegateAdapter.APLandingHeaderViewHolder, TitleAndDescriptionTextItem> {
    public void onBindViewHolderAccessibility(HeaderDelegateAdapter.APLandingHeaderViewHolder aPLandingHeaderViewHolder, TitleAndDescriptionTextItem titleAndDescriptionTextItem) {
        ((RecyclerView.g0) aPLandingHeaderViewHolder).itemView.setImportantForAccessibility(2);
    }
}
