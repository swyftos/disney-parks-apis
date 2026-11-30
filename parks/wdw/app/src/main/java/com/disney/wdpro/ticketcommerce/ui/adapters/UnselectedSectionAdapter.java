package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class UnselectedSectionAdapter implements com.disney.wdpro.support.sticky_header.f<UnselectedSectionViewHolder, com.disney.wdpro.support.section.e> {
    private final String sectionText;

    public class UnselectedSectionViewHolder extends com.disney.wdpro.support.section.b {
        private final View bottomLine;
        private final TextView headerTitle;

        public UnselectedSectionViewHolder(ViewGroup viewGroup) {
            super(viewGroup, R.layout.item_generic_section_with_top_bar);
            this.headerTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.header_title);
            this.bottomLine = ((RecyclerView.g0) this).itemView.findViewById(R.id.header_bottom_line);
        }
    }

    public UnselectedSectionAdapter(String str) {
        this.sectionText = str;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindStickyHeaderViewHolder(UnselectedSectionViewHolder unselectedSectionViewHolder, com.disney.wdpro.support.section.e eVar) {
        onBindViewHolder(unselectedSectionViewHolder, eVar);
    }

    public UnselectedSectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new UnselectedSectionViewHolder(viewGroup);
    }

    public void onBindViewHolder(UnselectedSectionViewHolder unselectedSectionViewHolder, com.disney.wdpro.support.section.e eVar) {
        unselectedSectionViewHolder.headerTitle.setText(this.sectionText);
        ((RecyclerView.g0) unselectedSectionViewHolder).itemView.setContentDescription(this.sectionText);
        unselectedSectionViewHolder.bottomLine.setVisibility(eVar.shouldShowBottomLine() ? 0 : 8);
        unselectedSectionViewHolder.changeFade(eVar.shouldFade());
    }
}
