package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.adapters.SelectableGuestDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class PartySelectMarginDecorator extends MarginDecorator {
    public PartySelectMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5) {
        super(context, i, i2, i3, i4, i5);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        rect.left = 0;
        rect.right = 0;
        if (recyclerView.getChildViewHolder(view) instanceof SelectableGuestDelegateAdapter.SelectableGuestViewHolder) {
            rect.top = 0;
        }
    }
}
