package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class LegendView extends LinearLayout implements MonthModeRecyclerView.LegendViewSelectionListener {
    private static final String USE_CUSTOM_CONSTRUCTOR = "Use the custom constructor";
    private LinearLayout categoryContainer;

    public LegendView(Context context) {
        super(context);
        throw new UnsupportedOperationException(USE_CUSTOM_CONSTRUCTOR);
    }

    public LegendView(Context context, AttributeSet attrs) {
        super(context, attrs);
        throw new UnsupportedOperationException(USE_CUSTOM_CONSTRUCTOR);
    }

    public LegendView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        throw new UnsupportedOperationException(USE_CUSTOM_CONSTRUCTOR);
    }

    public LegendView(Context context, List<CalendarCategory> categoryList, int legendStyleId, String legendNote, int maxLegendsPerLine) {
        super(context);
        initView(categoryList, legendStyleId, legendNote, maxLegendsPerLine);
    }

    private void initView(List<CalendarCategory> categoryList, int legendStyleId, String legendNote, int maxLegendsPerLine) {
        setOrientation(1);
        this.categoryContainer = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_normal);
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0);
        this.categoryContainer.setLayoutParams(layoutParams);
        this.categoryContainer.setOrientation(0);
        this.categoryContainer.setGravity(1);
        Iterator<CalendarCategory> it = categoryList.iterator();
        while (it.hasNext()) {
            this.categoryContainer.addView(new LegendCategoryView(getContext(), it.next(), legendStyleId));
            if (legendStyleId == 7 && this.categoryContainer.getChildCount() == maxLegendsPerLine) {
                addView(this.categoryContainer);
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.categoryContainer = linearLayout;
                linearLayout.setLayoutParams(layoutParams);
                this.categoryContainer.setOrientation(0);
            }
        }
        addView(this.categoryContainer);
        if (TextUtils.isEmpty(legendNote)) {
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        TextView textView = new TextView(getContext());
        textView.setText(legendNote);
        ViewUtil.setTextAppearance(textView, R.style.Avenir_Roman_C2_D);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.calendar_legend_note_padding);
        textView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        linearLayout2.addView(textView);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.margin_large);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(dimensionPixelSize3, dimensionPixelSize3, 0, 0);
        linearLayout2.setLayoutParams(layoutParams2);
        addView(linearLayout2);
    }

    @Override // com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.LegendViewSelectionListener
    public void onLegendViewSelected(final CalendarCategoryInformation calendarCategoryInformation) {
        int childCount = this.categoryContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            LegendCategoryView legendCategoryView = (LegendCategoryView) this.categoryContainer.getChildAt(i);
            legendCategoryView.selectBox(calendarCategoryInformation != null && legendCategoryView.getCalendarCategoryInformation().equals(calendarCategoryInformation));
        }
    }
}
