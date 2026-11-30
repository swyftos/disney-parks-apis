package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionCancelPartyActivityModule module;

    private OrionCancelPartyActivityModule_ProvideMAHeaderHelperFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        this.module = orionCancelPartyActivityModule;
    }

    public static OrionCancelPartyActivityModule_ProvideMAHeaderHelperFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return new OrionCancelPartyActivityModule_ProvideMAHeaderHelperFactory(orionCancelPartyActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return (MAHeaderHelper) i.e(orionCancelPartyActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m606get() {
        return provideMAHeaderHelper(this.module);
    }
}
