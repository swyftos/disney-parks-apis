package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.ImportantInformationDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ImportantInformationDelegateAccessibilityAdapter implements a<ImportantInformationDelegateAdapter.ImportantInformationViewHolder, ImportantInformationSectionItem> {
    public void onBindViewHolderAccessibility(ImportantInformationDelegateAdapter.ImportantInformationViewHolder importantInformationViewHolder, ImportantInformationSectionItem importantInformationSectionItem) {
        d dVar = new d(((RecyclerView.g0) importantInformationViewHolder).itemView.getContext());
        dVar.f(((RecyclerView.g0) importantInformationViewHolder).itemView.getContext().getString(R.string.important_announcement_alert));
        dVar.f(importantInformationSectionItem.getTitle());
        dVar.m(importantInformationSectionItem.getDescription());
        importantInformationViewHolder.getParentLayout().setContentDescription(dVar.toString());
        importantInformationViewHolder.getParentLayout().setFocusable(true);
    }
}
