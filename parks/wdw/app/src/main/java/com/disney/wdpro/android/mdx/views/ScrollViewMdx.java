package com.disney.wdpro.android.mdx.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes33.dex */
public class ScrollViewMdx extends ScrollView {
    protected a scrollViewListener;

    public interface a {
    }

    public ScrollViewMdx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }
}
