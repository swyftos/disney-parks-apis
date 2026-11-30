package com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary;

import dl0.e;
import dl0.j;
import mw.e2;
import mw.r;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class ItineraryCacheHelper_Factory implements e<ItineraryCacheHelper> {
    private final j<r> insertItineraryItemsInteractorProvider;
    private final j<e2> softDeleteItineraryItemInteractorProvider;

    private ItineraryCacheHelper_Factory(j<e2> jVar, j<r> jVar2) {
        this.softDeleteItineraryItemInteractorProvider = jVar;
        this.insertItineraryItemsInteractorProvider = jVar2;
    }

    public static ItineraryCacheHelper_Factory create(j<e2> jVar, j<r> jVar2) {
        return new ItineraryCacheHelper_Factory(jVar, jVar2);
    }

    public static ItineraryCacheHelper newInstance(e2 e2Var, r rVar) {
        return new ItineraryCacheHelper(e2Var, rVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryCacheHelper m47get() {
        return newInstance((e2) this.softDeleteItineraryItemInteractorProvider.get(), (r) this.insertItineraryItemsInteractorProvider.get());
    }
}
