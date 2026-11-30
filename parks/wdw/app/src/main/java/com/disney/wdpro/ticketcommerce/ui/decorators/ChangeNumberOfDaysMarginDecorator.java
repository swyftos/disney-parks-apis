package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.PricePerCountDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeNumberOfDaysMarginDecorator extends MarginDecorator {
    private int buttonMarginTop;
    private int modificationTotalMarginTop;
    private int zeroDimen;

    public ChangeNumberOfDaysMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5) {
        super(context, i, i2, i3, i4, i5);
        this.zeroDimen = context.getResources().getDimensionPixelOffset(R.dimen.zero_dimen);
        this.modificationTotalMarginTop = context.getResources().getDimensionPixelOffset(R.dimen.margin_xsmall);
        this.buttonMarginTop = context.getResources().getDimensionPixelOffset(R.dimen.margin_normal);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        RecyclerView.g0 childViewHolder = recyclerView.getChildViewHolder(view);
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        if ((childViewHolder instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) || (childViewHolder instanceof NumberOfDaysDelegateAdapter.NumberOfDaysSelectionViewHolder) || (childViewHolder instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder)) {
            int i = this.zeroDimen;
            rect.left = i;
            rect.right = i;
        }
        if (childViewHolder instanceof PricePerCountDelegateAdapter.PricePerCountViewHolder) {
            int i2 = this.zeroDimen;
            rect.top = i2;
            rect.bottom = i2;
        }
        if (childViewHolder instanceof ModificationTotalDelegateAdapter.ModificationTotalViewHolder) {
            rect.top = this.modificationTotalMarginTop;
        }
        if (childViewHolder instanceof ButtonDelegateAdapter.ButtonViewHolder) {
            rect.top = this.buttonMarginTop;
        }
    }
}
