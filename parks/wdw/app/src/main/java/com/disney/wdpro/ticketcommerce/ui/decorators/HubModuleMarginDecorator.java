package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HubModuleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ModificationTotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class HubModuleMarginDecorator extends MarginDecorator {
    private final int modificationTotalViewMarginBottom;
    private final int modificationTotalViewMarginTop;

    public HubModuleMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5) {
        super(context, i, i2, i3, i4, i5);
        this.modificationTotalViewMarginTop = context.getResources().getDimensionPixelOffset(R.dimen.hub_divider_height);
        this.modificationTotalViewMarginBottom = context.getResources().getDimensionPixelOffset(R.dimen.hub_modification_bottom_offset);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        RecyclerView.g0 childViewHolder = recyclerView.getChildViewHolder(view);
        if ((childViewHolder instanceof HubModuleDelegateAdapter.HubModuleTitleViewHolder) || (childViewHolder instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder) || (childViewHolder instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder)) {
            rect.left = 0;
            rect.right = 0;
        }
        if (childViewHolder instanceof ModificationTotalDelegateAdapter.ModificationTotalViewHolder) {
            rect.top = this.modificationTotalViewMarginTop;
            rect.bottom = this.modificationTotalViewMarginBottom;
        }
    }
}
