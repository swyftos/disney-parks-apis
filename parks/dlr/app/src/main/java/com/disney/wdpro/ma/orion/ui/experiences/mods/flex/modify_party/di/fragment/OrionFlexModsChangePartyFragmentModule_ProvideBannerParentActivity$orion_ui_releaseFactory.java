package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionFlexModsChangePartyFragmentModule module;

    private OrionFlexModsChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        this.module = orionFlexModsChangePartyFragmentModule;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return new OrionFlexModsChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return (r) i.e(orionFlexModsChangePartyFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m340get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
