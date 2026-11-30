package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class TruncatedResortDelegateAdapter_Factory implements tk0.e<TruncatedResortDelegateAdapter> {
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration> truncatedResortDelegateAdapterConfigurationProvider;

    private TruncatedResortDelegateAdapter_Factory(tk0.j<TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration> jVar, tk0.j<MyPlansRepository> jVar2) {
        this.truncatedResortDelegateAdapterConfigurationProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static TruncatedResortDelegateAdapter_Factory create(tk0.j<TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration> jVar, tk0.j<MyPlansRepository> jVar2) {
        return new TruncatedResortDelegateAdapter_Factory(jVar, jVar2);
    }

    public static TruncatedResortDelegateAdapter newInstance(TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration truncatedResortDelegateAdapterConfiguration, MyPlansRepository myPlansRepository) {
        return new TruncatedResortDelegateAdapter(truncatedResortDelegateAdapterConfiguration, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TruncatedResortDelegateAdapter m213get() {
        return newInstance((TruncatedResortDelegateAdapter.TruncatedResortDelegateAdapterConfiguration) this.truncatedResortDelegateAdapterConfigurationProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
