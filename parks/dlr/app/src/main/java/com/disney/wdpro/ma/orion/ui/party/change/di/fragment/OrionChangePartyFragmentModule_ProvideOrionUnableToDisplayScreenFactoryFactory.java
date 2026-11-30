package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory implements e<OrionUnableToDisplayScreenFactory> {
    private final OrionChangePartyFragmentModule module;

    private OrionChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        this.module = orionChangePartyFragmentModule;
    }

    public static OrionChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return new OrionChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory(orionChangePartyFragmentModule);
    }

    public static OrionUnableToDisplayScreenFactory provideOrionUnableToDisplayScreenFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return (OrionUnableToDisplayScreenFactory) i.e(orionChangePartyFragmentModule.provideOrionUnableToDisplayScreenFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUnableToDisplayScreenFactory m631get() {
        return provideOrionUnableToDisplayScreenFactory(this.module);
    }
}
