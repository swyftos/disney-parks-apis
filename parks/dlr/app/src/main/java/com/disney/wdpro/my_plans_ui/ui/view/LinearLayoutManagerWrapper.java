package com.disney.wdpro.my_plans_ui.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansNewRelicManager;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class LinearLayoutManagerWrapper extends LinearLayoutManager {
    private final MyPlansNewRelicManager myPlansNewRelicManager;

    public LinearLayoutManagerWrapper(Context context, MyPlansNewRelicManager myPlansNewRelicManager) {
        super(context);
        this.myPlansNewRelicManager = myPlansNewRelicManager;
    }

    public void onLayoutChildren(RecyclerView.x xVar, RecyclerView.c0 c0Var) {
        try {
            super.onLayoutChildren(xVar, c0Var);
        } catch (IndexOutOfBoundsException unused) {
            this.myPlansNewRelicManager.recordIndexOutOfBoundsException();
        }
    }

    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public LinearLayoutManagerWrapper(Context context, int i, boolean z, MyPlansNewRelicManager myPlansNewRelicManager) {
        super(context, i, z);
        this.myPlansNewRelicManager = myPlansNewRelicManager;
    }

    public LinearLayoutManagerWrapper(Context context, AttributeSet attributeSet, int i, int i2, MyPlansNewRelicManager myPlansNewRelicManager) {
        super(context, attributeSet, i, i2);
        this.myPlansNewRelicManager = myPlansNewRelicManager;
    }
}
