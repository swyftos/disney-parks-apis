package com.sticky.emokeyboard.continuous;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.sticky.emokeyboard.EmoKeyboardEditText;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SmoothScrollManager extends GridLayoutManager {
    private int mMillisecondsPerInch;
    private boolean mSnapToStart;

    public SmoothScrollManager(Context context, int i) {
        super(context, i, 0, false);
        this.mMillisecondsPerInch = 100;
        this.mSnapToStart = true;
    }

    public void setSnapToStart(boolean z) {
        this.mSnapToStart = z;
    }

    public void setMillisecondsPerInch(int i) {
        this.mMillisecondsPerInch = i;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        try {
            View childAt = recyclerView.getChildAt(0);
            if (childAt == null) {
                return;
            }
            int iAbs = Math.abs((recyclerView.getChildAdapterPosition(childAt) - i) * childAt.getWidth());
            if (iAbs == 0) {
                iAbs = (int) Math.abs(childAt.getX());
            }
            CustomSmoothScroller customSmoothScroller = new CustomSmoothScroller(recyclerView.getContext(), iAbs, this.mMillisecondsPerInch);
            customSmoothScroller.setTargetPosition(i);
            startSmoothScroll(customSmoothScroller);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception smoothScrollToPosition " + e.getMessage(), e);
        }
    }

    private class CustomSmoothScroller extends LinearSmoothScroller {
        private final float mDistanceInPixels;
        private final float mDuration;
        private final float mMillisecondsPerInch;

        public CustomSmoothScroller(Context context, int i, int i2) {
            super(context);
            this.mDistanceInPixels = i;
            this.mMillisecondsPerInch = i2;
            this.mDuration = (int) (Math.abs(i) * calculateSpeedPerPixel(context.getResources().getDisplayMetrics()));
        }

        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return this.mMillisecondsPerInch / displayMetrics.densityDpi;
        }

        public PointF computeScrollVectorForPosition(int i) {
            return SmoothScrollManager.this.computeScrollVectorForPosition(i);
        }

        protected int calculateTimeForScrolling(int i) {
            return (int) (this.mDuration * (i / this.mDistanceInPixels));
        }

        public int calculateDxToMakeVisible(View view, int i) {
            if (SmoothScrollManager.this.mSnapToStart) {
                i = -1;
            }
            return super.calculateDxToMakeVisible(view, i);
        }
    }
}
