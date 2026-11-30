package com.disney.wdpro.support.section;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.section.Section;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class SectionAdapter<T extends Section> implements StickyHeaderDelegateAdapter<SectionViewHolder, T> {
    private final int layout;

    public SectionAdapter() {
        this(R.layout.item_section);
    }

    public SectionAdapter(int layout) {
        this.layout = layout;
    }

    public SectionAdapter<T>.SectionViewHolder onCreateViewHolder(ViewGroup parent) {
        return new SectionViewHolder(parent, this.layout);
    }

    public void onBindViewHolder(SectionViewHolder holder, T item) {
        String text;
        Resources resources = holder.headerTitle.getContext().getResources();
        if (item.getTextResId() != -1) {
            text = getText(item, resources);
        } else {
            text = item.getText();
        }
        holder.headerTitle.setText(text);
        holder.bottomLine.setVisibility(item.shouldShowBottomLine() ? 0 : 8);
        holder.changeFade(item.shouldFade());
    }

    protected String getText(T item, Resources resources) {
        int size = item.size();
        return item.isCountVisible() ? resources.getQuantityString(item.getTextResId(), size, Integer.valueOf(size)) : resources.getString(item.getTextResId());
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(SectionViewHolder holder, T item) {
        onBindViewHolder(holder, item);
    }

    public class SectionViewHolder extends FadeViewHolder {
        protected final View bottomLine;
        protected final TextView headerTitle;

        public SectionViewHolder(ViewGroup parent, int layoutId) {
            super(parent, layoutId);
            this.headerTitle = (TextView) this.itemView.findViewById(R.id.header_title);
            this.bottomLine = this.itemView.findViewById(R.id.header_bottom_line);
        }
    }
}
