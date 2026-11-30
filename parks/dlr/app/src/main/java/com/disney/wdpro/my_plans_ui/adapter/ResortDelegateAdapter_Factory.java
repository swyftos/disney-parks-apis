package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ResortDelegateAdapter_Factory implements tk0.e<ResortDelegateAdapter> {
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> resortDelegateAdapterConfigurationProvider;

    private ResortDelegateAdapter_Factory(tk0.j<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> jVar, tk0.j<MyPlansRepository> jVar2) {
        this.resortDelegateAdapterConfigurationProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static ResortDelegateAdapter_Factory create(tk0.j<ResortDelegateAdapter.ResortDelegateAdapterConfiguration> jVar, tk0.j<MyPlansRepository> jVar2) {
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
