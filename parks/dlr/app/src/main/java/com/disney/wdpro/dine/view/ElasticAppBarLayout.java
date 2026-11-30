package com.disney.wdpro.dine.view;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ElasticAppBarLayout extends AppBarLayout {
    public ElasticAppBarLayout(Context context) {
        super(context);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
    }

    public ElasticAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
