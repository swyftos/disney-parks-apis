package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2FragmentModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionConfirmPartyGO2FragmentModule module;

    private OrionConfirmPartyGO2FragmentModule_ProvideCallingClass$orion_ui_releaseFactory(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule) {
        this.module = orionConfirmPartyGO2FragmentModule;
    }

    public static OrionConfirmPartyGO2FragmentModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule) {
        return new OrionConfirmPartyGO2FragmentModule_ProvideCallingClass$orion_ui_releaseFactory(orionConfirmPartyGO2FragmentModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule) {
        return (String) i.e(orionConfirmPartyGO2FragmentModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
