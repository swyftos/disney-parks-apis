package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FullyExpandedListView extends ListView {
    public FullyExpandedListView(Context context) {
        super(context);
    }

    public FullyExpandedListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FullyExpandedListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public FullyExpandedListView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }
}
