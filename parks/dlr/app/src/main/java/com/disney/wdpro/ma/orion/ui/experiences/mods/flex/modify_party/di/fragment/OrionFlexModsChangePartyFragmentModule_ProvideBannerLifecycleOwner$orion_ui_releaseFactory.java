package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionFlexModsChangePartyFragmentModule module;

    private OrionFlexModsChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        this.module = orionFlexModsChangePartyFragmentModule;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return new OrionFlexModsChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return (u) i.e(orionFlexModsChangePartyFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m339get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
