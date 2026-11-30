package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.listeners.HKDLProfileNavigationListener;
import com.disney.wdpro.aligator.c;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvidesNavigationListenerFactory implements e<c.b> {
    private final HKDLProfileUIModule module;
    private final j<HKDLProfileNavigationListener> navigationListenerProvider;

    private HKDLProfileUIModule_ProvidesNavigationListenerFactory(HKDLProfileUIModule hKDLProfileUIModule, j<HKDLProfileNavigationListener> jVar) {
        this.module = hKDLProfileUIModule;
        this.navigationListenerProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvidesNavigationListenerFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<HKDLProfileNavigationListener> jVar) {
        return new HKDLProfileUIModule_ProvidesNavigationListenerFactory(hKDLProfileUIModule, jVar);
    }

    public static c.b providesNavigationListener(HKDLProfileUIModule hKDLProfileUIModule, HKDLProfileNavigationListener hKDLProfileNavigationListener) {
        return (c.b) i.e(hKDLProfileUIModule.providesNavigationListener(hKDLProfileNavigationListener));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c.b m36get() {
        return providesNavigationListener(this.module, (HKDLProfileNavigationListener) this.navigationListenerProvider.get());
    }
}
