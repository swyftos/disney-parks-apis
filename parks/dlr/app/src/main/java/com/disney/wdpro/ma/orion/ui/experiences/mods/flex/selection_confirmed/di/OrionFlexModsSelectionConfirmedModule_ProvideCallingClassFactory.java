package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsSelectionConfirmedModule_ProvideCallingClassFactory implements e<String> {
    private final OrionFlexModsSelectionConfirmedModule module;

    private OrionFlexModsSelectionConfirmedModule_ProvideCallingClassFactory(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule) {
        this.module = orionFlexModsSelectionConfirmedModule;
    }

    public static OrionFlexModsSelectionConfirmedModule_ProvideCallingClassFactory create(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule) {
        return new OrionFlexModsSelectionConfirmedModule_ProvideCallingClassFactory(orionFlexModsSelectionConfirmedModule);
    }

    public static String provideCallingClass(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule) {
        return (String) i.e(orionFlexModsSelectionConfirmedModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
