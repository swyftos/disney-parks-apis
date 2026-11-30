package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory implements e<String> {
    private final OrionFlexModsChangePartyFragmentModule module;

    private OrionFlexModsChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        this.module = orionFlexModsChangePartyFragmentModule;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return new OrionFlexModsChangePartyFragmentModule_ProvideCallingClass$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule);
    }

    public static String provideCallingClass$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return (String) i.e(orionFlexModsChangePartyFragmentModule.provideCallingClass$orion_ui_release());
    }

    public String get() {
        return provideCallingClass$orion_ui_release(this.module);
    }
}
