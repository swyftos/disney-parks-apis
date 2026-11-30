package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListFragmentModule_ProvideScanAndGoStoreItemDelegateAdapterFactory implements e<c<?, ?>> {
    private final StoreListFragmentModule module;

    private StoreListFragmentModule_ProvideScanAndGoStoreItemDelegateAdapterFactory(StoreListFragmentModule storeListFragmentModule) {
        this.module = storeListFragmentModule;
    }

    public static StoreListFragmentModule_ProvideScanAndGoStoreItemDelegateAdapterFactory create(StoreListFragmentModule storeListFragmentModule) {
        return new StoreListFragmentModule_ProvideScanAndGoStoreItemDelegateAdapterFactory(storeListFragmentModule);
    }

    public static c<?, ?> provideScanAndGoStoreItemDelegateAdapter(StoreListFragmentModule storeListFragmentModule) {
        return (c) i.e(storeListFragmentModule.provideScanAndGoStoreItemDelegateAdapter());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m319get() {
        return provideScanAndGoStoreItemDelegateAdapter(this.module);
    }
}
