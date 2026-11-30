package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItineraryPtrHeader_MembersInjector implements sk0.b<ItineraryPtrHeader> {
    private final tk0.j<x> timeProvider;

    private ItineraryPtrHeader_MembersInjector(tk0.j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static sk0.b<ItineraryPtrHeader> create(tk0.j<x> jVar) {
        return new ItineraryPtrHeader_MembersInjector(jVar);
    }

    public static void injectTime(ItineraryPtrHeader itineraryPtrHeader, x xVar) {
        itineraryPtrHeader.time = xVar;
    }

    public void injectMembers(ItineraryPtrHeader itineraryPtrHeader) {
        injectTime(itineraryPtrHeader, (x) this.timeProvider.get());
    }
}
