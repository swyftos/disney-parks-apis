package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.my_plans_ui.util.MyPlansDateUtils;
import com.disney.wdpro.my_plans_ui.util.Section;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class SectionAdapter<T extends Section> implements com.disney.wdpro.support.sticky_header.f<SectionViewHolder, T> {
    private final int layout;

    public class SectionViewHolder extends RecyclerView.g0 {
        private final View bottomShadow;
        private final TextView headerTitle;

        public SectionViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.headerTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_itinerary_section);
            this.bottomShadow = ((RecyclerView.g0) this).itemView.findViewById(R.id.my_plans_sticky_header_shadow);
        }
    }

    public SectionAdapter() {
        this(R.layout.row_itinerary_section);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public SectionAdapter(int i) {
        this.layout = i;
    }

    public void onBindStickyHeaderViewHolder(SectionViewHolder sectionViewHolder, T t) {
        onBindViewHolder(sectionViewHolder, (Section) t);
        sectionViewHolder.bottomShadow.setVisibility(0);
    }

    public SectionAdapter<T>.SectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SectionViewHolder(viewGroup, this.layout);
    }

    public void onBindViewHolder(SectionViewHolder sectionViewHolder, T t) {
        Context context = ((RecyclerView.g0) sectionViewHolder).itemView.getContext();
        String sectionText = t.getSectionText();
        int length = sectionText.toLowerCase().contains(MyPlansAnalytics.COMMA_SEPARATOR) ? sectionText.split(MyPlansAnalytics.COMMA_SEPARATOR)[0].length() + 1 : sectionText.split(MyPlansDateUtils.getTO())[0].length();
        SpannableString spannableString = new SpannableString(sectionText);
        spannableString.setSpan(new TextAppearanceSpan(context, R.style.TWDCFont_Heavy_H3_D), 0, length, 18);
        sectionViewHolder.headerTitle.setText(spannableString, TextView.BufferType.SPANNABLE);
        sectionViewHolder.headerTitle.setContentDescription(t.getAccessibilitySectionText());
        sectionViewHolder.bottomShadow.setVisibility(8);
    }
}
