package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.adapters.ButtonDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.PricePerCountDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemEditTicketTypeDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeTicketTypeMarginDecorator extends MarginDecorator {
    private final int checkoutButtonMarginTop;
    private final int makeMoreChangesButtonMarginTop;
    private final int noMarginDividingLineMarginTop;
    private final int pricePerCountMarginBottom;
    private final int subtotalMarginTop;

    public ChangeTicketTypeMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        super(context, i, i2, i3, i4, i5);
        this.noMarginDividingLineMarginTop = context.getResources().getDimensionPixelOffset(i6);
        this.pricePerCountMarginBottom = context.getResources().getDimensionPixelOffset(i7);
        this.subtotalMarginTop = context.getResources().getDimensionPixelOffset(i8);
        this.checkoutButtonMarginTop = context.getResources().getDimensionPixelOffset(i9);
        this.makeMoreChangesButtonMarginTop = context.getResources().getDimensionPixelOffset(i10);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        RecyclerView.g0 childViewHolder = recyclerView.getChildViewHolder(view);
        if ((childViewHolder instanceof ItemEditTicketTypeDelegateAdapter.ItemEditTicketTypeViewHolder) || (childViewHolder instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) || (childViewHolder instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder)) {
            rect.left = 0;
            rect.right = 0;
        }
        if (childViewHolder instanceof PricePerCountDelegateAdapter.PricePerCountViewHolder) {
            rect.top = 0;
            rect.bottom = this.pricePerCountMarginBottom;
        }
        if (childViewHolder instanceof ModificationTotalDelegateAdapter.ModificationTotalViewHolder) {
            rect.top = this.subtotalMarginTop;
            rect.bottom = 0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin = 0;
        }
        if (childViewHolder instanceof ButtonDelegateAdapter.ButtonViewHolder) {
            if (childViewHolder.itemView.findViewById(R.id.btn_checkout) != null) {
                rect.top = this.checkoutButtonMarginTop;
            }
            if (childViewHolder.itemView.findViewById(R.id.btn_make_more_changes) != null) {
                rect.top = this.makeMoreChangesButtonMarginTop;
            }
        }
        if (childViewHolder instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder) {
            rect.top = this.noMarginDividingLineMarginTop;
        }
    }
}
