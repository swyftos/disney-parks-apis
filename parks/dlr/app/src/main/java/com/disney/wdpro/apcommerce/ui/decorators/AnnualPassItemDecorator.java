package com.disney.wdpro.apcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.viewholders.CardItemViewHolder;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class AnnualPassItemDecorator extends RecyclerView.p {
    private Drawable divider;

    public AnnualPassItemDecorator(Context context) {
        this.divider = context.getDrawable(R.drawable.line_divider);
    }

    public void drawSeparator(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        int itemCount = recyclerView.getAdapter().getItemCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if ((recyclerView.getChildViewHolder(childAt) instanceof CardItemViewHolder) && childAdapterPosition != itemCount - 1) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
                int intrinsicHeight = this.divider.getIntrinsicHeight() + bottom;
                int dimensionPixelSize = recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.margin_normal);
                this.divider.setBounds(dimensionPixelSize, bottom, recyclerView.getWidth() - dimensionPixelSize, intrinsicHeight);
                this.divider.draw(canvas);
            }
        }
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        drawSeparator(canvas, recyclerView);
    }
}
