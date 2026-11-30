package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionChangePartyActivityModule module;

    private OrionChangePartyActivityModule_ProvideMAHeaderHelperFactory(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        this.module = orionChangePartyActivityModule;
    }

    public static OrionChangePartyActivityModule_ProvideMAHeaderHelperFactory create(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return new OrionChangePartyActivityModule_ProvideMAHeaderHelperFactory(orionChangePartyActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return (MAHeaderHelper) i.e(orionChangePartyActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m621get() {
        return provideMAHeaderHelper(this.module);
    }
}
