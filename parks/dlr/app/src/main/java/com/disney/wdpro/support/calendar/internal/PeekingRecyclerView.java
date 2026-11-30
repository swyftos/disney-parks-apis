package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
abstract class PeekingRecyclerView extends RecyclerView implements u {
    private final int peek;

    class a extends androidx.recyclerview.widget.q {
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
            super/*androidx.recyclerview.widget.RecyclerView.q*/.measureChildWithMargins(view, i + ((PeekingRecyclerView.this.getChildAdapterPosition(view) == 0 || PeekingRecyclerView.this.k(view)) ? PeekingRecyclerView.this.peek / 2 : PeekingRecyclerView.this.peek), i2);
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, RecyclerView.c0 c0Var, View view, View view2) {
            return true;
        }

        public void scrollToPosition(int i) {
            scrollToPositionWithOffset(i, PeekingRecyclerView.this.peek / 2);
        }
    }

    public PeekingRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void j() {
        new a().attachToRecyclerView(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l() {
        setLayoutManager(new b(getContext(), 0, false));
    }

    public ViewGroup.MarginLayoutParams b(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i - this.peek, i2);
        marginLayoutParams.setMargins(0, 0, this.peek / 2, 0);
        return marginLayoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View findFocus() {
        return this;
    }

    public abstract int getPeekDimension();

    protected boolean k(View view) {
        return getChildAdapterPosition(view) == getAdapter().getItemCount() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PeekingRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.peek = getResources().getDimensionPixelSize(getPeekDimension());
        l();
        j();
    }
}
