package com.disney.wdpro.dlr.di;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.service.ItineraryConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k8 implements tk0.e<ItineraryConfiguration> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final h8 module;
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<com.disney.wdpro.park.settings.a0> tripExploreNavBarOmnibusConfigProvider;

    private k8(h8 h8Var, tk0.j<MyPlansRepository> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.park.settings.a0> jVar3) {
        this.module = h8Var;
        this.myPlansRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.tripExploreNavBarOmnibusConfigProvider = jVar3;
    }

    public static k8 a(h8 h8Var, tk0.j<MyPlansRepository> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.park.settings.a0> jVar3) {
        return new k8(h8Var, jVar, jVar2, jVar3);
    }

    public static ItineraryConfiguration c(h8 h8Var, MyPlansRepository myPlansRepository, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.a0 a0Var) {
        return (ItineraryConfiguration) tk0.i.e(h8Var.c(myPlansRepository, aVar, a0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ItineraryConfiguration get() {
        return c(this.module, (MyPlansRepository) this.myPlansRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.settings.a0) this.tripExploreNavBarOmnibusConfigProvider.get());
    }
}
