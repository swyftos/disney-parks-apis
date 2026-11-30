package com.disney.wdpro.apcommerce.ui.accessibility.adapters;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.g;
import com.disney.wdpro.support.util.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SelectPassUpgradesSectionAccessibilityAdapter extends SectionAccessibilityAdapter {
    public SelectPassUpgradesSectionAccessibilityAdapter(int i, int i2) {
        super(i, i2);
    }

    @Override // com.disney.wdpro.apcommerce.ui.accessibility.adapters.SectionAccessibilityAdapter
    public void onBindViewHolderAccessibility(SectionAdapter.SectionViewHolder sectionViewHolder, final Section section) {
        Context context = ((RecyclerView.g0) sectionViewHolder).itemView.getContext();
        ((RecyclerView.g0) sectionViewHolder).itemView.setContentDescription(new d(context).m(getText(section, context.getResources())).toString());
        ((RecyclerView.g0) sectionViewHolder).itemView.setClickable(false);
        ((RecyclerView.g0) sectionViewHolder).itemView.setImportantForAccessibility(2);
        ((TextView) ((RecyclerView.g0) sectionViewHolder).itemView.findViewById(R.id.header_title)).setImportantForAccessibility(1);
        b.r(context).j(((RecyclerView.g0) sectionViewHolder).itemView.findViewById(R.id.header_title), new g() { // from class: com.disney.wdpro.apcommerce.ui.accessibility.adapters.SelectPassUpgradesSectionAccessibilityAdapter.1
            public String getDescription(Context context2) {
                int i = section.isCountVisible() ? SelectPassUpgradesSectionAccessibilityAdapter.this.suffixWhenCountVisible : SelectPassUpgradesSectionAccessibilityAdapter.this.suffixWhenCountGone;
                d dVar = new d(context2);
                if (!section.isCountVisible()) {
                    dVar.m(String.valueOf(section.size()));
                }
                dVar.f(context2.getResources().getQuantityString(i, section.size()));
                return dVar.toString();
            }
        });
    }
}
