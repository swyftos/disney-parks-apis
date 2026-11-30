package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsChangePartyActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionFlexModsChangePartyActivityModule module;

    private OrionFlexModsChangePartyActivityModule_ProvideMAHeaderHelperFactory(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        this.module = orionFlexModsChangePartyActivityModule;
    }

    public static OrionFlexModsChangePartyActivityModule_ProvideMAHeaderHelperFactory create(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        return new OrionFlexModsChangePartyActivityModule_ProvideMAHeaderHelperFactory(orionFlexModsChangePartyActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionFlexModsChangePartyActivityModule orionFlexModsChangePartyActivityModule) {
        return (MAHeaderHelper) i.e(orionFlexModsChangePartyActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m336get() {
        return provideMAHeaderHelper(this.module);
    }
}
