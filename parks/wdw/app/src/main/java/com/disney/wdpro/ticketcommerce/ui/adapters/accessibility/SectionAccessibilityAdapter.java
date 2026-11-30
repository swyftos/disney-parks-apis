package com.disney.wdpro.ticketcommerce.ui.adapters.accessibility;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.adapters.AffiliationSectionAdapter;
import com.disney.wdpro.ticketcommerce.ui.model.AffiliationSection;

/* JADX INFO: loaded from: classes28.dex */
public class SectionAccessibilityAdapter<T extends AffiliationSection> implements com.disney.wdpro.commons.adapter.a<AffiliationSectionAdapter.AffiliationSectionViewHolder, T> {
    protected String getText(Context context, AffiliationSection affiliationSection, Resources resources) {
        int size = affiliationSection.getSection().size();
        d dVar = new d(context);
        String quantityString = resources.getQuantityString(R.plurals.accessibility_tickets_for_copy, size, Integer.valueOf(size), affiliationSection.getSection().getText());
        if (TextUtils.isEmpty(affiliationSection.getSubtitleText())) {
            dVar.f(quantityString);
        } else {
            dVar.m(quantityString).m(affiliationSection.getSubtitleText());
        }
        return context.getString(R.string.accessibility_heading_format, dVar.toString());
    }

    public void onBindViewHolderAccessibility(AffiliationSectionAdapter.AffiliationSectionViewHolder affiliationSectionViewHolder, T t) {
        Context context = ((RecyclerView.g0) affiliationSectionViewHolder).itemView.getContext();
        ((RecyclerView.g0) affiliationSectionViewHolder).itemView.setContentDescription(new d(context).m(getText(context, t, context.getResources())).toString());
        ((RecyclerView.g0) affiliationSectionViewHolder).itemView.setClickable(false);
    }
}
