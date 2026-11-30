package com.disney.wdpro.my_plans_ui.adapter;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;

/* JADX INFO: loaded from: classes10.dex */
public final class TruncatedDlrResortDelegateAdapter_Factory implements jm0.e<TruncatedDlrResortDelegateAdapter> {
    private final jm0.j<MyPlansRepository> myPlansRepositoryProvider;
    private final jm0.j<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> truncatedDlrResortAdapterConfigurationProvider;

    private TruncatedDlrResortDelegateAdapter_Factory(jm0.j<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> jVar, jm0.j<MyPlansRepository> jVar2) {
        this.truncatedDlrResortAdapterConfigurationProvider = jVar;
        this.myPlansRepositoryProvider = jVar2;
    }

    public static TruncatedDlrResortDelegateAdapter_Factory create(jm0.j<TruncatedDlrResortDelegateAdapter.TruncatedDlrResortAdapterConfiguration> jVar, jm0.j<MyPlansRepository> jVar2) {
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
