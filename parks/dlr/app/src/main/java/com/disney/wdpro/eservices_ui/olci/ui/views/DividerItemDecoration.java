package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class DividerItemDecoration extends RecyclerView.p {
    private final Drawable divider;
    private int padding;

    public DividerItemDecoration(Context context, int i, int i2) {
        this(context, i);
        this.padding = i2;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        int paddingLeft = recyclerView.getPaddingLeft() + this.padding;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.padding;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount - 1; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.g0 childViewHolder = recyclerView.getChildViewHolder(childAt);
            if (childViewHolder.getItemViewType() != 44 && childViewHolder.getItemViewType() != 33) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
                this.divider.setBounds(paddingLeft, bottom, width, this.divider.getIntrinsicHeight() + bottom);
                this.divider.draw(canvas);
            }
        }
    }

    public DividerItemDecoration(Context context, int i) {
        this.divider = androidx.core.content.a.getDrawable(context, i);
    }
}
