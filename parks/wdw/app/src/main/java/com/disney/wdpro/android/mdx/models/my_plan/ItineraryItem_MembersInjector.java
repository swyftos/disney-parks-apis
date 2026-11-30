package com.disney.wdpro.android.mdx.models.my_plan;

import com.disney.wdpro.commons.x;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ItineraryItem_MembersInjector implements im0.b<ItineraryItem> {
    private final j<x> timeProvider;

    private ItineraryItem_MembersInjector(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static im0.b<ItineraryItem> create(j<x> jVar) {
        return new ItineraryItem_MembersInjector(jVar);
    }

    public static void injectTime(ItineraryItem itineraryItem, x xVar) {
        itineraryItem.time = xVar;
    }

    public void injectMembers(ItineraryItem itineraryItem) {
        injectTime(itineraryItem, (x) this.timeProvider.get());
    }
}
