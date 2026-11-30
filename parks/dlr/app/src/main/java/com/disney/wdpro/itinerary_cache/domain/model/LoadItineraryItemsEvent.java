package com.disney.wdpro.itinerary_cache.domain.model;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.collect.e0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class LoadItineraryItemsEvent extends t<e0<ItineraryItem>> {
    private final boolean needRefresh;
    private Long startTime;

    public LoadItineraryItemsEvent() {
        this.needRefresh = true;
    }

    public long getStartTime() {
        return this.startTime.longValue();
    }

    public boolean isNeedRefresh() {
        return this.needRefresh;
    }

    public void setStartTime(Long l) {
        this.startTime = l;
    }

    public LoadItineraryItemsEvent(boolean z) {
        this.needRefresh = z;
    }
}
