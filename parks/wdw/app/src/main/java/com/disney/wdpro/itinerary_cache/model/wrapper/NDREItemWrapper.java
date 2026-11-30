package com.disney.wdpro.itinerary_cache.model.wrapper;

import com.disney.wdpro.itinerary_cache.model.entity.NDREItemEntity;

/* JADX INFO: loaded from: classes5.dex */
public class NDREItemWrapper extends ItineraryFacilityItemWrapper {
    private NDREItemEntity ndreItem;

    public NDREItemEntity getNdreItem() {
        return this.ndreItem;
    }

    public void setNdreItem(NDREItemEntity nDREItemEntity) {
        this.ndreItem = nDREItemEntity;
    }
}
