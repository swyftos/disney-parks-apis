package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
public final class StoreListUpliftModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final StoreListUpliftModule module;

    private StoreListUpliftModule_ProvideNavigator$scan_and_go_lib_releaseFactory(StoreListUpliftModule storeListUpliftModule) {
        this.module = storeListUpliftModule;
    }

    public static StoreListUpliftModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(StoreListUpliftModule storeListUpliftModule) {
        return new StoreListUpliftModule_ProvideNavigator$scan_and_go_lib_releaseFactory(storeListUpliftModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(StoreListUpliftModule storeListUpliftModule) {
        return (NavigationProvider) i.e(storeListUpliftModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m196get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
