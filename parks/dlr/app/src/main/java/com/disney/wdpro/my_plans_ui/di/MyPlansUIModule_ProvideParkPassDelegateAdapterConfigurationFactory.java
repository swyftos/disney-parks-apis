package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.adapter.ParkPassDelegateAdapter;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansUIModule_ProvideParkPassDelegateAdapterConfigurationFactory implements tk0.e<ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration> {
    private final j<k> analyticsHelperProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final MyPlansUIModule module;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<x> timeProvider;

    private MyPlansUIModule_ProvideParkPassDelegateAdapterConfigurationFactory(MyPlansUIModule myPlansUIModule, j<MyPlansRepository> jVar, j<x> jVar2, j<k> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.module = myPlansUIModule;
        this.myPlansRepositoryProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static MyPlansUIModule_ProvideParkPassDelegateAdapterConfigurationFactory create(MyPlansUIModule myPlansUIModule, j<MyPlansRepository> jVar, j<x> jVar2, j<k> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new MyPlansUIModule_ProvideParkPassDelegateAdapterConfigurationFactory(myPlansUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration provideParkPassDelegateAdapterConfiguration(MyPlansUIModule myPlansUIModule, MyPlansRepository myPlansRepository, x xVar, k kVar, com.disney.wdpro.commons.utils.a aVar) {
        return (ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration) i.e(myPlansUIModule.provideParkPassDelegateAdapterConfiguration(myPlansRepository, xVar, kVar, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkPassDelegateAdapter.ParkPassDelegateAdapterConfiguration m264get() {
        return provideParkPassDelegateAdapterConfiguration(this.module, (MyPlansRepository) this.myPlansRepositoryProvider.get(), (x) this.timeProvider.get(), (k) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
