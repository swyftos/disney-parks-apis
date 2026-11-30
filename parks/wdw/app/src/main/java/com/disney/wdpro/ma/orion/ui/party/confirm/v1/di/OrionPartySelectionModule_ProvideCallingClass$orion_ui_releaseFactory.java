package com.disney.wdpro.ma.orion.ui.party.confirm.v1.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPartySelectionModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionPartySelectionModule module;

    private OrionPartySelectionModule_ProvideCallingClass$orion_ui_releaseFactory(OrionPartySelectionModule orionPartySelectionModule) {
        this.module = orionPartySelectionModule;
    }

    public static OrionPartySelectionModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionPartySelectionModule orionPartySelectionModule) {
        return new OrionPartySelectionModule_ProvideCallingClass$orion_ui_releaseFactory(orionPartySelectionModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionPartySelectionModule orionPartySelectionModule) {
        return (String) i.e(orionPartySelectionModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
