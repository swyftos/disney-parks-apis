package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final MyBagModule module;

    private MyBagModule_ProvideNavigator$scan_and_go_lib_releaseFactory(MyBagModule myBagModule) {
        this.module = myBagModule;
    }

    public static MyBagModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule) {
        return new MyBagModule_ProvideNavigator$scan_and_go_lib_releaseFactory(myBagModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(MyBagModule myBagModule) {
        return (NavigationProvider) i.e(myBagModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m132get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
