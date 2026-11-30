package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvidesProfileNavigationListenerFactory implements e<HKDLProfileNavigationListener> {
    private final j<LightBoxNavigator> lightBoxNavigatorProvider;
    private final HKDLProfileUIModule module;

    private HKDLProfileUIModule_ProvidesProfileNavigationListenerFactory(HKDLProfileUIModule hKDLProfileUIModule, j<LightBoxNavigator> jVar) {
        this.module = hKDLProfileUIModule;
        this.lightBoxNavigatorProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvidesProfileNavigationListenerFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<LightBoxNavigator> jVar) {
        return new HKDLProfileUIModule_ProvidesProfileNavigationListenerFactory(hKDLProfileUIModule, jVar);
    }

    public static HKDLProfileNavigationListener providesProfileNavigationListener(HKDLProfileUIModule hKDLProfileUIModule, LightBoxNavigator lightBoxNavigator) {
        return (HKDLProfileNavigationListener) i.e(hKDLProfileUIModule.providesProfileNavigationListener(lightBoxNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLProfileNavigationListener m37get() {
        return providesProfileNavigationListener(this.module, (LightBoxNavigator) this.lightBoxNavigatorProvider.get());
    }
}
