package com.disney.wdpro.ma.orion.ui.party.cancel.di.fragment;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionCancelPartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionCancelPartyFragmentModule module;

    private OrionCancelPartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule) {
        this.module = orionCancelPartyFragmentModule;
    }

    public static OrionCancelPartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule) {
        return new OrionCancelPartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory(orionCancelPartyFragmentModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionCancelPartyFragmentModule orionCancelPartyFragmentModule) {
        return (String) i.e(orionCancelPartyFragmentModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
