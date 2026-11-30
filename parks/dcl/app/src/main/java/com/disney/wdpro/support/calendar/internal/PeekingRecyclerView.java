package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
abstract class PeekingRecyclerView extends RecyclerView implements PeekingLayoutParamsBuilder {
    private final int peek;

    @Override // android.view.ViewGroup, android.view.View
    public View findFocus() {
        return this;
    }

    public abstract int getPeekDimension();

    public PeekingRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, -1);
    }

    public PeekingRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.peek = getResources().getDimensionPixelSize(getPeekDimension());
        peekIntoOtherMonths();
        fixSnapHelper();
    }

    protected boolean isLastChild(View child) {
        return getChildAdapterPosition(child) == getAdapter().getItemCount() - 1;
    }

    private void peekIntoOtherMonths() {
        setLayoutManager(new PeekingLayoutManager(getContext(), 0, false));
    }

    private void fixSnapHelper() {
        new LinearSnapHelper() { // from class: com.disney.wdpro.support.calendar.internal.PeekingRecyclerView.1
            @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
            public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
                int[] iArrCalculateDistanceToFinalSnap = super.calculateDistanceToFinalSnap(layoutManager, targetView);
                if (iArrCalculateDistanceToFinalSnap != null && Math.abs(iArrCalculateDistanceToFinalSnap[0]) <= PeekingRecyclerView.this.peek / 3) {
                    iArrCalculateDistanceToFinalSnap[0] = 0;
                }
                return iArrCalculateDistanceToFinalSnap;
            }
        }.attachToRecyclerView(this);
    }

    public ViewGroup.MarginLayoutParams getMarginLayoutParams(int width, int height) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(width - this.peek, height);
        marginLayoutParams.setMargins(0, 0, this.peek / 2, 0);
        return marginLayoutParams;
    }

    private class PeekingLayoutManager extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean onRequestChildFocus(RecyclerView parent, RecyclerView.State state, View child, View focused) {
            return true;
        }

        PeekingLayoutManager(Context context, int orientation, boolean reverseLayout) {
            super(context, orientation, reverseLayout);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
            int i;
            if (PeekingRecyclerView.this.getChildAdapterPosition(child) == 0 || PeekingRecyclerView.this.isLastChild(child)) {
                i = PeekingRecyclerView.this.peek / 2;
            } else {
                i = PeekingRecyclerView.this.peek;
            }
            super.measureChildWithMargins(child, widthUsed + i, heightUsed);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void scrollToPosition(int position) {
            scrollToPositionWithOffset(position, PeekingRecyclerView.this.peek / 2);
        }
    }
}
