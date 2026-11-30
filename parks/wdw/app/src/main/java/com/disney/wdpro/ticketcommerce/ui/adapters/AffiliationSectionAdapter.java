package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.AffiliationSection;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class AffiliationSectionAdapter<T extends AffiliationSection> implements com.disney.wdpro.support.sticky_header.f<AffiliationSectionViewHolder, T> {
    private final int layout;

    public class AffiliationSectionViewHolder extends com.disney.wdpro.support.section.b {
        protected final View bottomLine;
        protected final TextView headerSubtitle;
        protected final TextView headerTitle;

        public AffiliationSectionViewHolder(ViewGroup viewGroup, int i) {
            super(viewGroup, i);
            this.headerTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.header_title);
            this.headerSubtitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.header_subtitle);
            this.bottomLine = ((RecyclerView.g0) this).itemView.findViewById(R.id.header_bottom_line);
        }
    }

    public AffiliationSectionAdapter() {
        this(R.layout.item_section_header_text);
    }

    protected String getText(T t, Resources resources) {
        int size = t.getSection().size();
        return t.getSection().isCountVisible() ? resources.getQuantityString(t.getSection().getTextResId(), size, Integer.valueOf(size)) : resources.getString(t.getSection().getTextResId());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public AffiliationSectionAdapter(int i) {
        this.layout = i;
    }

    public void onBindStickyHeaderViewHolder(AffiliationSectionViewHolder affiliationSectionViewHolder, T t) {
        onBindViewHolder(affiliationSectionViewHolder, t);
    }

    public AffiliationSectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new AffiliationSectionViewHolder(viewGroup, this.layout);
    }

    public void onBindViewHolder(AffiliationSectionViewHolder affiliationSectionViewHolder, T t) {
        affiliationSectionViewHolder.headerTitle.setText(t.getSection().getTextResId() != -1 ? getText(t, affiliationSectionViewHolder.headerTitle.getContext().getResources()) : t.getSection().getText());
        boolean zIsEmpty = TextUtils.isEmpty(t.getSubtitleText());
        affiliationSectionViewHolder.headerSubtitle.setVisibility(zIsEmpty ? 8 : 0);
        if (!zIsEmpty) {
            affiliationSectionViewHolder.headerSubtitle.setText(t.getSubtitleText());
        }
        affiliationSectionViewHolder.bottomLine.setVisibility(t.getSection().shouldShowBottomLine() ? 0 : 8);
        affiliationSectionViewHolder.changeFade(t.getSection().shouldFade());
    }
}
