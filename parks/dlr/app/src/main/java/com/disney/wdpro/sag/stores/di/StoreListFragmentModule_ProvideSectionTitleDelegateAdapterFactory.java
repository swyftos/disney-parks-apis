package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.sag.common.adapter.ScanAndGoStoreSectionDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListFragmentModule_ProvideSectionTitleDelegateAdapterFactory implements e<c<?, ?>> {
    private final StoreListFragmentModule module;
    private final j<ScanAndGoStoreSectionDelegateAdapter> storeSectionDelegateAdapterProvider;

    private StoreListFragmentModule_ProvideSectionTitleDelegateAdapterFactory(StoreListFragmentModule storeListFragmentModule, j<ScanAndGoStoreSectionDelegateAdapter> jVar) {
        this.module = storeListFragmentModule;
        this.storeSectionDelegateAdapterProvider = jVar;
    }

    public static StoreListFragmentModule_ProvideSectionTitleDelegateAdapterFactory create(StoreListFragmentModule storeListFragmentModule, j<ScanAndGoStoreSectionDelegateAdapter> jVar) {
        return new StoreListFragmentModule_ProvideSectionTitleDelegateAdapterFactory(storeListFragmentModule, jVar);
    }

    public static c<?, ?> provideSectionTitleDelegateAdapter(StoreListFragmentModule storeListFragmentModule, ScanAndGoStoreSectionDelegateAdapter scanAndGoStoreSectionDelegateAdapter) {
        return (c) i.e(storeListFragmentModule.provideSectionTitleDelegateAdapter(scanAndGoStoreSectionDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m320get() {
        return provideSectionTitleDelegateAdapter(this.module, (ScanAndGoStoreSectionDelegateAdapter) this.storeSectionDelegateAdapterProvider.get());
    }
}
