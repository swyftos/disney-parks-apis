package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class TruncatedDlrResortDelegateAdapter_Factory implements tk0.e<TruncatedDlrResortDelegateAdapter> {
    private final tk0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final tk0.j<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> truncatedDlrResortAdapterConfigurationProvider;

    private TruncatedDlrResortDelegateAdapter_Factory(tk0.j<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> jVar, tk0.j<MyPlansRepository> jVar2) {
        this.truncatedDlrResortAdapterConfigurationProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static TruncatedDlrResortDelegateAdapter_Factory create(tk0.j<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> jVar, tk0.j<MyPlansRepository> jVar2) {
        return new TruncatedDlrResortDelegateAdapter_Factory(jVar, jVar2);
    }

    public static TruncatedDlrResortDelegateAdapter newInstance(TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration truncatedDlrResortAdapterConfiguration, MyPlansRepository myPlansRepository) {
        return new TruncatedDlrResortDelegateAdapter(truncatedDlrResortAdapterConfiguration, myPlansRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TruncatedDlrResortDelegateAdapter m211get() {
        return newInstance((TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration) this.truncatedDlrResortAdapterConfigurationProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get());
    }
}
