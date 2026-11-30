package com.disney.wdpro.apcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.viewholders.CardItemViewHolder;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ChoosePassItemDecorator extends RecyclerView.p {
    private static final int START_POSITION = 4;
    private int marginBottom;
    private int marginLastItemBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;

    public ChoosePassItemDecorator(Context context, int i, int i2, int i3) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i2);
        this.marginLastItemBottom = context.getResources().getDimensionPixelOffset(i3);
        this.marginTop = context.getResources().getDimensionPixelOffset(i);
        this.marginBottom = 0;
        this.marginLeft = dimensionPixelOffset;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        if (recyclerView.getChildViewHolder(view) instanceof CardItemViewHolder) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int iB = c0Var.b();
            int i = this.marginBottom;
            int i2 = this.marginTop;
            int i3 = this.marginLeft;
            int i4 = this.marginRight;
            if (childAdapterPosition == 4) {
                i2 = 0;
            }
            if (iB > 4 && childAdapterPosition == iB - 1) {
                i = this.marginLastItemBottom;
            }
            rect.bottom = i;
            rect.top = i2;
            rect.left = i3;
            rect.right = i4;
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.onDrawOver(canvas, recyclerView, c0Var);
    }
}
