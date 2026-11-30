package com.disney.wdpro.ticketcommerce.ui.viewitems;

import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeParkItem implements g {
    private List<ParkItem> parkItemList;
    private Parcelable recyclerViewState;

    public ChangeParkItem(List<ParkItem> list) {
        this.parkItemList = list;
    }

    public List<ParkItem> getParkItemList() {
        return this.parkItemList;
    }

    public Parcelable getRecyclerViewState() {
        return this.recyclerViewState;
    }

    public int getViewType() {
        return RecyclerViewConstants.PARK_ITEM;
    }

    public void setParkItemList(List<ParkItem> list) {
        this.parkItemList = list;
    }

    public void setRecyclerViewState(Parcelable parcelable) {
        this.recyclerViewState = parcelable;
    }
}
