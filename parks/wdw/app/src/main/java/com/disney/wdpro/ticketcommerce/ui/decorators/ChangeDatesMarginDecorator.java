package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.adapters.CalendarDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.PricePerCountDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ChangeDatesCalendarDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesMarginDecorator extends MarginDecorator {
    private int calendarDrawerMarginLeft;
    private int calendarDrawerMarginRight;
    private int calendarDrawerMarginTop;
    private int calendarMarginTop;
    private int descriptionMarginBottom;

    public ChangeDatesMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        super(context, i, i2, i3, i4, i5);
        this.calendarDrawerMarginTop = context.getResources().getDimensionPixelOffset(i6);
        this.calendarDrawerMarginLeft = context.getResources().getDimensionPixelOffset(i7);
        this.calendarDrawerMarginRight = context.getResources().getDimensionPixelOffset(i8);
        this.calendarMarginTop = context.getResources().getDimensionPixelOffset(i9);
        this.descriptionMarginBottom = context.getResources().getDimensionPixelOffset(i10);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        if ((recyclerView.getChildViewHolder(view) instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder) || (recyclerView.getChildViewHolder(view) instanceof CalendarDelegateAdapter.CalendarViewHolder) || (recyclerView.getChildViewHolder(view) instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) || (recyclerView.getChildViewHolder(view) instanceof ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleViewHolder)) {
            rect.left = 0;
            rect.right = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof ChangeDatesCalendarDrawerDelegateAdapter.ChangeDatesCalendarDrawerViewHolder) {
            rect.top = this.calendarDrawerMarginTop;
            rect.left = this.calendarDrawerMarginLeft;
            rect.right = this.calendarDrawerMarginRight;
        }
        if (recyclerView.getChildViewHolder(view) instanceof PricePerCountDelegateAdapter.PricePerCountViewHolder) {
            rect.top = 0;
            rect.bottom = 0;
        }
        if (recyclerView.getChildViewHolder(view) instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) {
            rect.bottom = this.descriptionMarginBottom;
        }
        if (recyclerView.getChildViewHolder(view) instanceof CalendarDelegateAdapter.CalendarViewHolder) {
            rect.top = this.calendarMarginTop;
        }
    }
}
