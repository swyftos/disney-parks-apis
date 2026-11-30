package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionCancelPartyActivityModule module;

    private OrionCancelPartyActivityModule_ProvideMANavigationIconFactoryFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        this.module = orionCancelPartyActivityModule;
    }

    public static OrionCancelPartyActivityModule_ProvideMANavigationIconFactoryFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return new OrionCancelPartyActivityModule_ProvideMANavigationIconFactoryFactory(orionCancelPartyActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return (MANavigationIconFactory) i.e(orionCancelPartyActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m607get() {
        return provideMANavigationIconFactory(this.module);
    }
}
