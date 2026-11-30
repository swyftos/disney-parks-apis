package com.disney.wdpro.ticketcommerce.ui.viewitems;

import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class NumberOfDaysItem implements g {
    private List<DayItem> dayItemList;
    private Parcelable recyclerViewState;

    public NumberOfDaysItem(List<DayItem> list) {
        this.dayItemList = list;
    }

    public List<DayItem> getDayItemList() {
        return this.dayItemList;
    }

    public Parcelable getRecyclerViewState() {
        return this.recyclerViewState;
    }

    public int getViewType() {
        return RecyclerViewConstants.NUMBER_OF_DAYS_ITEM;
    }

    public void setDayItemList(List<DayItem> list) {
        this.dayItemList = list;
    }

    public void setRecyclerViewState(Parcelable parcelable) {
        this.recyclerViewState = parcelable;
    }
}
