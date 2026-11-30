package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionFinishChangePartyActivityHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory implements e<OrionFinishChangePartyActivityHelper> {
    private final OrionChangePartyActivityModule module;

    private OrionChangePartyActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        this.module = orionChangePartyActivityModule;
    }

    public static OrionChangePartyActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory create(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return new OrionChangePartyActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory(orionChangePartyActivityModule);
    }

    public static OrionFinishChangePartyActivityHelper provideOrionFinishChangePartyActivityHelper$orion_ui_release(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return (OrionFinishChangePartyActivityHelper) i.e(orionChangePartyActivityModule.provideOrionFinishChangePartyActivityHelper$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFinishChangePartyActivityHelper m622get() {
        return provideOrionFinishChangePartyActivityHelper$orion_ui_release(this.module);
    }
}
