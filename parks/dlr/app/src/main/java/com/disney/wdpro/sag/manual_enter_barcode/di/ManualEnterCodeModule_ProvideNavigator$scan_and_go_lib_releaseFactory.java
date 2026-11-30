package com.disney.wdpro.sag.manual_enter_barcode.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeModule_ProvideNavigator$scan_and_go_lib_releaseFactory implements e<NavigationProvider> {
    private final ManualEnterCodeModule module;

    private ManualEnterCodeModule_ProvideNavigator$scan_and_go_lib_releaseFactory(ManualEnterCodeModule manualEnterCodeModule) {
        this.module = manualEnterCodeModule;
    }

    public static ManualEnterCodeModule_ProvideNavigator$scan_and_go_lib_releaseFactory create(ManualEnterCodeModule manualEnterCodeModule) {
        return new ManualEnterCodeModule_ProvideNavigator$scan_and_go_lib_releaseFactory(manualEnterCodeModule);
    }

    public static NavigationProvider provideNavigator$scan_and_go_lib_release(ManualEnterCodeModule manualEnterCodeModule) {
        return (NavigationProvider) i.e(manualEnterCodeModule.provideNavigator$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m247get() {
        return provideNavigator$scan_and_go_lib_release(this.module);
    }
}
