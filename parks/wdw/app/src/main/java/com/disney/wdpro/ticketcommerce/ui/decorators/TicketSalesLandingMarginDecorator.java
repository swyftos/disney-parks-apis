package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.section.f;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderImageDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesLandingMarginDecorator extends RecyclerView.p {
    private static final int START_POSITION = 0;
    private int marginBottom;
    private int marginLastItemBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;

    public TicketSalesLandingMarginDecorator(Context context, int i, int i2, int i3) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i2);
        this.marginLastItemBottom = context.getResources().getDimensionPixelOffset(i3);
        this.marginTop = context.getResources().getDimensionPixelOffset(i);
        this.marginBottom = 0;
        this.marginLeft = dimensionPixelOffset;
        this.marginRight = dimensionPixelOffset;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int iB = c0Var.b();
        int i = this.marginBottom;
        int i2 = this.marginTop;
        int i3 = this.marginLeft;
        int i4 = this.marginRight;
        if (childAdapterPosition == 0 || (recyclerView.getChildViewHolder(view) instanceof f.a)) {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof HeaderImageDelegateAdapter.ImageViewHolder) {
            i = this.marginTop;
        }
        if (iB > 0 && childAdapterPosition == iB - 1) {
            i = this.marginLastItemBottom;
        }
        rect.bottom = i;
        rect.top = i2;
        rect.left = i3;
        rect.right = i4;
    }
}
