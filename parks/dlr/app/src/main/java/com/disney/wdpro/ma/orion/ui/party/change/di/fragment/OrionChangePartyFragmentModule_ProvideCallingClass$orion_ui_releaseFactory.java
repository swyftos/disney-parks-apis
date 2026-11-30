package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionChangePartyFragmentModule module;

    private OrionChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        this.module = orionChangePartyFragmentModule;
    }

    public static OrionChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return new OrionChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory(orionChangePartyFragmentModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return (String) i.e(orionChangePartyFragmentModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
