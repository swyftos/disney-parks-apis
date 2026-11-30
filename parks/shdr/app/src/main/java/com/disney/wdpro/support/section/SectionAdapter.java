package com.disney.wdpro.support.section;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.section.Section;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SectionAdapter<T extends Section> implements StickyHeaderDelegateAdapter<SectionViewHolder, T> {
    private final int layout;

    public class SectionViewHolder extends FadeViewHolder {
        protected final View bottomLine;
        protected final TextView headerTitle;

        public SectionViewHolder(ViewGroup viewGroup, int i) {
            super(viewGroup, i);
            this.headerTitle = (TextView) this.itemView.findViewById(R.id.header_title);
            this.bottomLine = this.itemView.findViewById(R.id.header_bottom_line);
        }
    }

    public SectionAdapter() {
        this(R.layout.item_section);
    }

    public SectionAdapter(int i) {
        this.layout = i;
    }

    protected String getText(T t, Resources resources) {
        int size = t.size();
        return t.isCountVisible() ? resources.getQuantityString(t.getTextResId(), size, Integer.valueOf(size)) : resources.getString(t.getTextResId());
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(SectionViewHolder sectionViewHolder, T t) {
        onBindViewHolder(sectionViewHolder, (Section) t);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(SectionViewHolder sectionViewHolder, T t) {
        sectionViewHolder.headerTitle.setText(getText(t, sectionViewHolder.headerTitle.getContext().getResources()));
        sectionViewHolder.bottomLine.setVisibility(t.shouldShowBottomLine() ? 0 : 8);
        sectionViewHolder.changeFade(t.shouldFade());
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public SectionAdapter<T>.SectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SectionViewHolder(viewGroup, this.layout);
    }
}
