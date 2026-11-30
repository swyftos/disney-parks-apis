package com.disney.wdpro.commercecheckout.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ForceScrollableScrollView extends ScrollView {
    private int verticalScroll;

    public ForceScrollableScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.verticalScroll = 0;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.verticalScroll;
        if (i5 != 0) {
            scrollTo(0, i5);
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        this.verticalScroll = i2;
        super.onScrollChanged(i, i2, i3, i4);
    }

    public void setVerticalScroll(int i) {
        this.verticalScroll = i;
    }

    public ForceScrollableScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.verticalScroll = 0;
    }

    public ForceScrollableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.verticalScroll = 0;
    }

    public ForceScrollableScrollView(Context context) {
        super(context);
        this.verticalScroll = 0;
    }
}
