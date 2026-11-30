package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import j70.m;
import java.util.Iterator;
import java.util.List;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class LegendView extends LinearLayout implements MonthModeRecyclerView.c {
    private LinearLayout categoryContainer;

    public LegendView(Context context, List<x70.a> list, int i, String str, int i2) {
        super(context);
        b(list, i, str, i2);
    }

    private void b(List<x70.a> list, int i, String str, int i2) {
        setOrientation(1);
        this.categoryContainer = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        int dimensionPixelSize = getResources().getDimensionPixelSize(j70.d.margin_normal);
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0);
        this.categoryContainer.setLayoutParams(layoutParams);
        this.categoryContainer.setOrientation(0);
        this.categoryContainer.setGravity(1);
        Iterator<x70.a> it = list.iterator();
        while (it.hasNext()) {
            this.categoryContainer.addView(new LegendCategoryView(getContext(), it.next(), i));
            if (i == 7 && this.categoryContainer.getChildCount() == i2) {
                addView(this.categoryContainer);
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.categoryContainer = linearLayout;
                linearLayout.setLayoutParams(layoutParams);
                this.categoryContainer.setOrientation(0);
            }
        }
        addView(this.categoryContainer);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        TextView textView = new TextView(getContext());
        textView.setText(str);
        b0.w(textView, m.TWDCFont_Light_C2_D);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(j70.d.calendar_legend_note_padding);
        textView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        linearLayout2.addView(textView);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(j70.d.margin_large);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(dimensionPixelSize3, dimensionPixelSize3, 0, 0);
        linearLayout2.setLayoutParams(layoutParams2);
        addView(linearLayout2);
    }

    @Override // com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView.c
    public void a(x70.c cVar) {
        int childCount = this.categoryContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            LegendCategoryView legendCategoryView = (LegendCategoryView) this.categoryContainer.getChildAt(i);
            legendCategoryView.b(cVar != null && legendCategoryView.getCalendarCategoryInformation().equals(cVar));
        }
    }
}
