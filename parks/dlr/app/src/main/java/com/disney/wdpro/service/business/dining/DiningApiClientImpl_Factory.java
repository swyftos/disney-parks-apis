package com.disney.wdpro.service.business.dining;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class DiningApiClientImpl_Factory implements e<DiningApiClientImpl> {
    private final j<y> p0Provider;
    private final j<BookingEnvironment> p1Provider;
    private final j<ItineraryApiClient> p2Provider;
    private final j<x> p3Provider;
    private final j<FeatureToggleWrapper> p4Provider;

    private DiningApiClientImpl_Factory(j<y> jVar, j<BookingEnvironment> jVar2, j<ItineraryApiClient> jVar3, j<x> jVar4, j<FeatureToggleWrapper> jVar5) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
        this.p4Provider = jVar5;
    }

    public static DiningApiClientImpl_Factory create(j<y> jVar, j<BookingEnvironment> jVar2, j<ItineraryApiClient> jVar3, j<x> jVar4, j<FeatureToggleWrapper> jVar5) {
        return new DiningApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DiningApiClientImpl newInstance(y yVar, BookingEnvironment bookingEnvironment, ItineraryApiClient itineraryApiClient, x xVar, FeatureToggleWrapper featureToggleWrapper) {
        return new DiningApiClientImpl(yVar, bookingEnvironment, itineraryApiClient, xVar, featureToggleWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningApiClientImpl m58get() {
        return newInstance((y) this.p0Provider.get(), (BookingEnvironment) this.p1Provider.get(), (ItineraryApiClient) this.p2Provider.get(), (x) this.p3Provider.get(), (FeatureToggleWrapper) this.p4Provider.get());
    }
}
