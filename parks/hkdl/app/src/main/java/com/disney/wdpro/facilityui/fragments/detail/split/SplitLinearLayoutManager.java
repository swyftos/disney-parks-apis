package com.disney.wdpro.facilityui.fragments.detail.split;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SplitLinearLayoutManager extends LinearLayoutManager {
    private final float millisecondsPerInch;

    class a extends p {
        a(Context context) {
            super(context);
        }

        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        public PointF computeScrollVectorForPosition(int i) {
            return SplitLinearLayoutManager.this.computeScrollVectorForPosition(i);
        }

        protected int getVerticalSnapPreference() {
            return -1;
        }
    }

    public SplitLinearLayoutManager(Context context) {
        super(context);
        this.millisecondsPerInch = 100.0f;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i);
        startSmoothScroll(aVar);
    }

    public SplitLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.millisecondsPerInch = 100.0f;
    }
}
