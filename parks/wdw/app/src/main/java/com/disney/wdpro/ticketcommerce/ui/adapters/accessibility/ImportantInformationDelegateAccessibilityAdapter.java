package com.disney.wdpro.ticketcommerce.ui.adapters.accessibility;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantInformationDelegateAccessibilityAdapter implements com.disney.wdpro.commons.adapter.a<ImportantInformationDelegateAdapter.ImportantInformationViewHolder, ImportantInformationSectionItem> {
    public void onBindViewHolderAccessibility(ImportantInformationDelegateAdapter.ImportantInformationViewHolder importantInformationViewHolder, ImportantInformationSectionItem importantInformationSectionItem) {
        d dVar = new d(((RecyclerView.g0) importantInformationViewHolder).itemView.getContext());
        dVar.f(((RecyclerView.g0) importantInformationViewHolder).itemView.getContext().getString(R.string.calendar_content_description));
        dVar.f(importantInformationSectionItem.getTitle());
        dVar.m(importantInformationSectionItem.getDescription());
        importantInformationViewHolder.getParentLayout().setContentDescription(dVar.toString());
        importantInformationViewHolder.getParentLayout().setFocusable(true);
    }
}
