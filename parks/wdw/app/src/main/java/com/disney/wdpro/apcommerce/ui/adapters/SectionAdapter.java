package com.disney.wdpro.apcommerce.ui.adapters;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.support.sticky_header.f;
import h80.g;
import h80.i;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class SectionAdapter<T extends Section> implements f<SectionViewHolder, T> {
    private final int layout;
    private PassesResourceManager passesResourceManager;

    public class SectionViewHolder extends com.disney.wdpro.support.section.b {
        protected final View bottomLine;
        protected final TextView headerTitle;

        public SectionViewHolder(ViewGroup viewGroup, int i) {
            super(viewGroup, i);
            this.headerTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.header_title);
            this.bottomLine = ((RecyclerView.g0) this).itemView.findViewById(g.header_bottom_line);
        }
    }

    public SectionAdapter() {
        this(i.item_section);
    }

    private String getSectionTitle(String str, int i, boolean z) {
        if (!z) {
            return str;
        }
        PassesResourceManager passesResourceManager = this.passesResourceManager;
        if (passesResourceManager != null) {
            return str + APCommerceConstants.BLANK_SPACE + passesResourceManager.getSalesAssignGuests("totalGuestCount").replace("[total]", String.valueOf(i));
        }
        return str + APCommerceConstants.BLANK_SPACE + "(" + i + ")";
    }

    protected String getText(T t, Resources resources) {
        int size = t.size();
        if (t.isCountVisible()) {
            return t.getTextResId() != -1 ? resources.getQuantityString(t.getTextResId(), size, Integer.valueOf(size)) : getSectionTitle(t.getText(), size, true);
        }
        return t.getTextResId() != -1 ? resources.getString(t.getTextResId()) : getSectionTitle(t.getText(), size, false);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public SectionAdapter(int i) {
        this.layout = i;
    }

    public void onBindStickyHeaderViewHolder(SectionViewHolder sectionViewHolder, T t) {
        onBindViewHolder(sectionViewHolder, t);
    }

    @Override // 
    public SectionAdapter<T>.SectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SectionViewHolder(viewGroup, this.layout);
    }

    public void onBindViewHolder(SectionViewHolder sectionViewHolder, T t) {
        sectionViewHolder.headerTitle.setText(getText(t, sectionViewHolder.headerTitle.getContext().getResources()));
        sectionViewHolder.bottomLine.setVisibility(t.shouldShowBottomLine() ? 0 : 8);
        sectionViewHolder.changeFade(t.shouldFade());
    }

    public SectionAdapter(int i, PassesResourceManager passesResourceManager) {
        this.layout = i;
        this.passesResourceManager = passesResourceManager;
    }
}
