package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.adapters.CalendarDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.PricePerCountDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.CalendarDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ContinueButtonDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.DisplayAlertTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemPickerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class TicketConfigurationMarginDecorator extends MarginDecorator {
    private int calendarMarginTop;
    private int itemPickerMargin;

    public TicketConfigurationMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(context, i, i2, i3, i4, i5);
        this.calendarMarginTop = context.getResources().getDimensionPixelOffset(i6);
        this.itemPickerMargin = context.getResources().getDimensionPixelOffset(i7);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        if ((recyclerView.getChildViewHolder(view) instanceof NumberOfDaysDelegateAdapter.NumberOfDaysSelectionViewHolder) || (recyclerView.getChildViewHolder(view) instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) || (recyclerView.getChildViewHolder(view) instanceof ContinueButtonDelegateAdapter.ContinueButtonViewHolder) || (recyclerView.getChildViewHolder(view) instanceof ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleViewHolder) || (recyclerView.getChildViewHolder(view) instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder) || (recyclerView.getChildViewHolder(view) instanceof DisplayAlertTitleDelegateAdapter.DisplayAlertViewHolder)) {
            rect.left = 0;
            rect.right = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof CalendarDelegateAdapter.CalendarViewHolder) {
            rect.top = this.calendarMarginTop;
            rect.left = 0;
            rect.right = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof CalendarDrawerDelegateAdapter.CalendarDrawerViewHolder) {
            rect.top = -10;
            rect.left = 0;
            rect.right = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof ItemPickerDelegateAdapter.ItemPickerViewHolder) {
            rect.top = 0;
            rect.left = this.itemPickerMargin;
            rect.right = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof PricePerCountDelegateAdapter.PricePerCountViewHolder) {
            rect.top = 0;
            rect.bottom = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) {
            rect.bottom = this.itemPickerMargin;
        }
    }
}
