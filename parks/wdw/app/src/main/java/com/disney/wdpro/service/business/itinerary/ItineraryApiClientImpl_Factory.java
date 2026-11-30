package com.disney.wdpro.service.business.itinerary;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.ItineraryConfiguration;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ItineraryApiClientImpl_Factory implements e<ItineraryApiClientImpl> {
    private final j<x> p0Provider;
    private final j<BookingEnvironment> p1Provider;
    private final j<com.disney.wdpro.commons.x> p2Provider;
    private final j<ItineraryConfiguration> p3Provider;
    private final j<o> p4Provider;

    private ItineraryApiClientImpl_Factory(j<x> jVar, j<BookingEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<ItineraryConfiguration> jVar4, j<o> jVar5) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
        this.p4Provider = jVar5;
    }

    public static ItineraryApiClientImpl_Factory create(j<x> jVar, j<BookingEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<ItineraryConfiguration> jVar4, j<o> jVar5) {
        return new ItineraryApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ItineraryApiClientImpl newInstance(x xVar, BookingEnvironment bookingEnvironment, com.disney.wdpro.commons.x xVar2, ItineraryConfiguration itineraryConfiguration, o oVar) {
        return new ItineraryApiClientImpl(xVar, bookingEnvironment, xVar2, itineraryConfiguration, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItineraryApiClientImpl m295get() {
        return newInstance((x) this.p0Provider.get(), (BookingEnvironment) this.p1Provider.get(), (com.disney.wdpro.commons.x) this.p2Provider.get(), (ItineraryConfiguration) this.p3Provider.get(), (o) this.p4Provider.get());
    }
}
