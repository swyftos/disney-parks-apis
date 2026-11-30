package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes28.dex */
public class DaySelectorItemDecoration extends RecyclerView.p {
    private static final int START_POSITION = 0;
    private int marginBottom;
    private int marginFirstItem;
    private int marginLeft;
    private int marginRight;
    private int marginTop;

    public DaySelectorItemDecoration(Context context, int i, int i2, int i3, int i4) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i2);
        this.marginTop = context.getResources().getDimensionPixelOffset(i);
        this.marginBottom = context.getResources().getDimensionPixelOffset(i3);
        this.marginLeft = dimensionPixelOffset;
        this.marginRight = dimensionPixelOffset;
        this.marginFirstItem = context.getResources().getDimensionPixelOffset(i4);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        rect.bottom = this.marginBottom;
        rect.top = this.marginTop;
        rect.left = this.marginLeft;
        rect.right = this.marginRight;
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            rect.left = this.marginFirstItem;
        }
    }
}
