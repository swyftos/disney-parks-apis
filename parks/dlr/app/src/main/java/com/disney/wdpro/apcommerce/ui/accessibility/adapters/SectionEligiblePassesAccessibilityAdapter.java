package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.support.accessibility.d;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SectionEligiblePassesAccessibilityAdapter implements a<SectionAdapter.SectionViewHolder, Section> {
    public void onBindViewHolderAccessibility(SectionAdapter.SectionViewHolder sectionViewHolder, Section section) {
        ((RecyclerView.g0) sectionViewHolder).itemView.setContentDescription(new d(((RecyclerView.g0) sectionViewHolder).itemView.getContext()).f(section.getText()).m(String.valueOf(section.size())).f(section.getAccessibilityText()).toString());
    }
}
