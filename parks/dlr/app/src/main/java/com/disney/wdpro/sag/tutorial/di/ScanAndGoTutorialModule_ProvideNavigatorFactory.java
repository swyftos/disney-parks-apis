package com.disney.wdpro.sag.tutorial.di;

import com.disney.wdpro.sag.common.NavigationProvider;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTutorialModule_ProvideNavigatorFactory implements e<NavigationProvider> {
    private final ScanAndGoTutorialModule module;

    private ScanAndGoTutorialModule_ProvideNavigatorFactory(ScanAndGoTutorialModule scanAndGoTutorialModule) {
        this.module = scanAndGoTutorialModule;
    }

    public static ScanAndGoTutorialModule_ProvideNavigatorFactory create(ScanAndGoTutorialModule scanAndGoTutorialModule) {
        return new ScanAndGoTutorialModule_ProvideNavigatorFactory(scanAndGoTutorialModule);
    }

    public static NavigationProvider provideNavigator(ScanAndGoTutorialModule scanAndGoTutorialModule) {
        return (NavigationProvider) i.e(scanAndGoTutorialModule.provideNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationProvider m327get() {
        return provideNavigator(this.module);
    }
}
