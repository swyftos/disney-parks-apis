package com.disney.wdpro.service.business.dining;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class DiningApiClientImpl_Factory implements e<DiningApiClientImpl> {
    private final j<x> p0Provider;
    private final j<BookingEnvironment> p1Provider;
    private final j<ItineraryApiClient> p2Provider;
    private final j<com.disney.wdpro.commons.x> p3Provider;
    private final j<FeatureToggleWrapper> p4Provider;

    private DiningApiClientImpl_Factory(j<x> jVar, j<BookingEnvironment> jVar2, j<ItineraryApiClient> jVar3, j<com.disney.wdpro.commons.x> jVar4, j<FeatureToggleWrapper> jVar5) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
        this.p4Provider = jVar5;
    }

    public static DiningApiClientImpl_Factory create(j<x> jVar, j<BookingEnvironment> jVar2, j<ItineraryApiClient> jVar3, j<com.disney.wdpro.commons.x> jVar4, j<FeatureToggleWrapper> jVar5) {
        return new DiningApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DiningApiClientImpl newInstance(x xVar, BookingEnvironment bookingEnvironment, ItineraryApiClient itineraryApiClient, com.disney.wdpro.commons.x xVar2, FeatureToggleWrapper featureToggleWrapper) {
        return new DiningApiClientImpl(xVar, bookingEnvironment, itineraryApiClient, xVar2, featureToggleWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningApiClientImpl m292get() {
        return newInstance((x) this.p0Provider.get(), (BookingEnvironment) this.p1Provider.get(), (ItineraryApiClient) this.p2Provider.get(), (com.disney.wdpro.commons.x) this.p3Provider.get(), (FeatureToggleWrapper) this.p4Provider.get());
    }
}
