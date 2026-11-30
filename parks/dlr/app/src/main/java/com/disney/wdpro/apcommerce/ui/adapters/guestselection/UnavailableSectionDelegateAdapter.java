package com.disney.wdpro.apcommerce.ui.adapters.guestselection;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class UnavailableSectionDelegateAdapter extends SectionAdapter {
    private String assistancePhoneNumber;
    private View bottomShadow;
    private String unavailableSectionDescription;

    public UnavailableSectionDelegateAdapter(int i, String str, String str2, PassesResourceManager passesResourceManager) {
        super(i, passesResourceManager);
        this.assistancePhoneNumber = str;
        this.unavailableSectionDescription = str2;
    }

    @SuppressLint({"StringFormatInvalid"})
    private String getAssistanceCopyWithAccessiblePhone(String str) {
        return String.format(str, this.assistancePhoneNumber);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter
    public void onBindStickyHeaderViewHolder(SectionAdapter.SectionViewHolder sectionViewHolder, Section section) {
        super.onBindStickyHeaderViewHolder(sectionViewHolder, section);
        this.bottomShadow.setVisibility(0);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter
    public void onBindViewHolder(SectionAdapter.SectionViewHolder sectionViewHolder, Section section) {
        super.onBindViewHolder(sectionViewHolder, section);
        TextView textView = (TextView) ((RecyclerView.g0) sectionViewHolder).itemView.findViewById(R.id.unavailable_description);
        this.bottomShadow = ((RecyclerView.g0) sectionViewHolder).itemView.findViewById(R.id.header_shadow);
        if (this.unavailableSectionDescription.equals("")) {
            textView.setVisibility(8);
        } else if (this.assistancePhoneNumber == null) {
            textView.setText(this.unavailableSectionDescription);
        } else {
            textView.setText(getAssistanceCopyWithAccessiblePhone(this.unavailableSectionDescription));
        }
    }
}
