package com.disney.wdpro.facilityui.adapters.nextbus;

import com.disney.wdpro.facility.model.NextBusDestination;

/* JADX INFO: loaded from: classes3.dex */
public class i implements com.disney.wdpro.commons.adapter.g {
    private final NextBusDestination nextBusDestination;
    private final int rowIndex;
    private final int totalItems;

    public i(NextBusDestination nextBusDestination, int i, int i2) {
        this.nextBusDestination = nextBusDestination;
        this.rowIndex = i;
        this.totalItems = i2;
    }

    public NextBusDestination a() {
        return this.nextBusDestination;
    }

    public int b() {
        return this.rowIndex;
    }

    public int c() {
        return this.totalItems;
    }

    public int getViewType() {
        return g.DESTINATION_VIEW_TYPE;
    }
}
