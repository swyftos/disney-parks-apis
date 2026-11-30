package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: classes10.dex */
public final class ResortDelegateAdapter_Factory implements jm0.e<ResortDelegateAdapter> {
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> resortDelegateAdapterConfigurationProvider;

    private ResortDelegateAdapter_Factory(jm0.j<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> jVar, jm0.j<MyPlansRepository> jVar2) {
        this.resortDelegateAdapterConfigurationProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static ResortDelegateAdapter_Factory create(jm0.j<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> jVar, jm0.j<MyPlansRepository> jVar2) {
        return new ResortDelegateAdapter_Factory(jVar, jVar2);
    }

    public static ResortDelegateAdapter newInstance(ResortDelegateAdapter.ResortDelegateAdapterConfiguration resortDelegateAdapterConfiguration, MyPlansRepository myPlansRepository) {
        return new ResortDelegateAdapter(resortDelegateAdapterConfiguration, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortDelegateAdapter m205get() {
        return newInstance((ResortDelegateAdapter.ResortDelegateAdapterConfiguration) this.resortDelegateAdapterConfigurationProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
