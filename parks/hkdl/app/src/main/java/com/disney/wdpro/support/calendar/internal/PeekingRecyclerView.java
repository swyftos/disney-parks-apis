package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
abstract class PeekingRecyclerView extends RecyclerView implements l {
    private final int peek;

    class a extends q {
        a() {
        }

        public int[] calculateDistanceToFinalSnap(RecyclerView.q qVar, View view) {
            int[] iArrCalculateDistanceToFinalSnap = super.calculateDistanceToFinalSnap(qVar, view);
            if (iArrCalculateDistanceToFinalSnap != null && Math.abs(iArrCalculateDistanceToFinalSnap[0]) <= PeekingRecyclerView.this.peek / 3) {
                iArrCalculateDistanceToFinalSnap[0] = 0;
            }
            return iArrCalculateDistanceToFinalSnap;
        }
    }

    private class b extends LinearLayoutManager {
        b(Context context, int i, boolean z) {
            super(context, i, z);
        }

        public void measureChildWithMargins(View view, int i, int i2) {
            super/*androidx.recyclerview.widget.RecyclerView.q*/.measureChildWithMargins(view, i + ((PeekingRecyclerView.this.x0(view) == 0 || PeekingRecyclerView.this.f2(view)) ? PeekingRecyclerView.this.peek / 2 : PeekingRecyclerView.this.peek), i2);
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, RecyclerView.b0 b0Var, View view, View view2) {
            return true;
        }

        public void scrollToPosition(int i) {
            scrollToPositionWithOffset(i, PeekingRecyclerView.this.peek / 2);
        }
    }

    public PeekingRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void e2() {
        new a().attachToRecyclerView(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g2() {
        setLayoutManager(new b(getContext(), 0, false));
    }

    public ViewGroup.MarginLayoutParams d(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i - this.peek, i2);
        marginLayoutParams.setMargins(0, 0, this.peek / 2, 0);
        return marginLayoutParams;
    }

    protected boolean f2(View view) {
        return x0(view) == getAdapter().getItemCount() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View findFocus() {
        return this;
    }

    public abstract int getPeekDimension();

    /* JADX WARN: Multi-variable type inference failed */
    public PeekingRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.peek = getResources().getDimensionPixelSize(getPeekDimension());
        g2();
        e2();
    }
}
