package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.aligator.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideNavigator$orion_ui_releaseFactory implements e<c> {
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideNavigator$orion_ui_releaseFactory(OrionSelectionActivityModule orionSelectionActivityModule) {
        this.module = orionSelectionActivityModule;
    }

    public static OrionSelectionActivityModule_ProvideNavigator$orion_ui_releaseFactory create(OrionSelectionActivityModule orionSelectionActivityModule) {
        return new OrionSelectionActivityModule_ProvideNavigator$orion_ui_releaseFactory(orionSelectionActivityModule);
    }

    public static c provideNavigator$orion_ui_release(OrionSelectionActivityModule orionSelectionActivityModule) {
        return (c) i.e(orionSelectionActivityModule.getNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c m776get() {
        return provideNavigator$orion_ui_release(this.module);
    }
}
