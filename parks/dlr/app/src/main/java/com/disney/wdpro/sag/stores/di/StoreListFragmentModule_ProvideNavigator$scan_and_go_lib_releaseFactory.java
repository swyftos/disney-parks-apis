package com.disney.wdpro.sag.stores.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListFragmentModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final StoreListFragmentModule module;

    private StoreListFragmentModule_ProvideNavigator$scan_and_go_lib_releaseFactory(StoreListFragmentModule storeListFragmentModule) {
        this.module = storeListFragmentModule;
    }

    public static StoreListFragmentModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(StoreListFragmentModule storeListFragmentModule) {
        return new StoreListFragmentModule_ProvideNavigator$scan_and_go_lib_releaseFactory(storeListFragmentModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(StoreListFragmentModule storeListFragmentModule) {
        return (NavigationProvider) i.e(storeListFragmentModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m317get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
