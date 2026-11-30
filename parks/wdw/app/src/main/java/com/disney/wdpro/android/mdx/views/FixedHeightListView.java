package com.disney.wdpro.android.mdx.views;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ListView;

/* JADX INFO: loaded from: classes33.dex */
@Deprecated
public class FixedHeightListView extends ListView {
    private int old_count;

    public FixedHeightListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.old_count = 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (getCount() != this.old_count) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            this.old_count = getCount();
            measure(0, 0);
            layoutParams.height = (getMeasuredHeight() * getCount()) + (getDividerHeight() * (getCount() - 1));
            setLayoutParams(layoutParams);
        }
        super.onDraw(canvas);
    }
}
