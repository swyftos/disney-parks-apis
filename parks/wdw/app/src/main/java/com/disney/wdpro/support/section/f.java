package com.disney.wdpro.support.section;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.section.e;
import h80.g;

/* JADX INFO: loaded from: classes12.dex */
public class f<T extends e> implements com.disney.wdpro.support.sticky_header.f<a, T> {
    private final int layout;

    public class a extends b {
        protected final View bottomLine;
        protected final TextView headerTitle;

        public a(ViewGroup viewGroup, int i) {
            super(viewGroup, i);
            this.headerTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(g.header_title);
            this.bottomLine = ((RecyclerView.g0) this).itemView.findViewById(g.header_bottom_line);
        }
    }

    public f(int i) {
        this.layout = i;
    }

    protected String a(T t, Resources resources) {
        int size = t.size();
        return t.isCountVisible() ? resources.getQuantityString(t.getTextResId(), size, Integer.valueOf(size)) : resources.getString(t.getTextResId());
    }

    @Override // com.disney.wdpro.support.sticky_header.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(a aVar, T t) {
        onBindViewHolder(aVar, t);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, T t) {
        aVar.headerTitle.setText(t.getTextResId() != -1 ? a(t, aVar.headerTitle.getContext().getResources()) : t.getText());
        aVar.bottomLine.setVisibility(t.shouldShowBottomLine() ? 0 : 8);
        aVar.changeFade(t.shouldFade());
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public f<T>.a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup, this.layout);
    }
}
