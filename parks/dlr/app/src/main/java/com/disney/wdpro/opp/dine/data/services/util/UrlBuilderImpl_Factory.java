package com.disney.wdpro.opp.dine.data.services.util;

import com.disney.wdpro.opp.dine.data.services.order.arrival.ArrivalWindowEnvironment;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class UrlBuilderImpl_Factory implements e<UrlBuilderImpl> {
    private final j<ArrivalWindowEnvironment> arrivalWindowEnvironmentProvider;
    private final j<BookingEnvironment> bookingEnvironmentProvider;
    private final j<MobileOrderOrchestrationEnvironment> environmentProvider;

    private UrlBuilderImpl_Factory(j<MobileOrderOrchestrationEnvironment> jVar, j<ArrivalWindowEnvironment> jVar2, j<BookingEnvironment> jVar3) {
        this.environmentProvider = jVar;
        this.arrivalWindowEnvironmentProvider = jVar2;
        this.bookingEnvironmentProvider = jVar3;
    }

    public static UrlBuilderImpl_Factory create(j<MobileOrderOrchestrationEnvironment> jVar, j<ArrivalWindowEnvironment> jVar2, j<BookingEnvironment> jVar3) {
        return new UrlBuilderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static UrlBuilderImpl newInstance(MobileOrderOrchestrationEnvironment mobileOrderOrchestrationEnvironment, ArrivalWindowEnvironment arrivalWindowEnvironment, BookingEnvironment bookingEnvironment) {
        return new UrlBuilderImpl(mobileOrderOrchestrationEnvironment, arrivalWindowEnvironment, bookingEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilderImpl m1014get() {
        return newInstance((MobileOrderOrchestrationEnvironment) this.environmentProvider.get(), (ArrivalWindowEnvironment) this.arrivalWindowEnvironmentProvider.get(), (BookingEnvironment) this.bookingEnvironmentProvider.get());
    }
}
