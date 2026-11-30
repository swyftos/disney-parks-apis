package com.disney.wdpro.apcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.TextAdapter;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class LinkWithIconAndDescriptionItemDecorator extends RecyclerView.p {
    private static final int START_POSITION = 0;
    private int marginBottom;
    private int marginFirstItemTop;
    private int marginLastItemBottom;
    private int marginLeft;
    private int marginRight;
    private int marginTop;

    public LinkWithIconAndDescriptionItemDecorator(Context context, int i, int i2, int i3, int i4) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(i2);
        this.marginLastItemBottom = context.getResources().getDimensionPixelOffset(i4);
        this.marginFirstItemTop = context.getResources().getDimensionPixelOffset(i3);
        this.marginTop = context.getResources().getDimensionPixelOffset(i);
        this.marginBottom = 0;
        this.marginLeft = dimensionPixelOffset;
        this.marginRight = dimensionPixelOffset;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.g0 childViewHolder = recyclerView.getChildViewHolder(view);
        if ((childViewHolder instanceof LinkWithIconAndDescriptionDelegateAdapter.LinkWithIconAndDescriptionViewHolder) || (childViewHolder instanceof TextAdapter.TextAlertViewHolder)) {
            int iB = c0Var.b();
            int i = this.marginBottom;
            if (iB > 0 && childAdapterPosition == iB - 1) {
                i = this.marginLastItemBottom;
            }
            rect.bottom = i;
            rect.left = this.marginLeft;
            rect.right = this.marginRight;
        }
    }
}
