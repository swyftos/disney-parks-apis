package com.disney.wdpro.ma.orion.ui.party.confirm.v1.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionModule_ProvideOrionUnableToDisplayScreenFactoryFactory implements e<OrionUnableToDisplayScreenFactory> {
    private final OrionPartySelectionModule module;

    private OrionPartySelectionModule_ProvideOrionUnableToDisplayScreenFactoryFactory(OrionPartySelectionModule orionPartySelectionModule) {
        this.module = orionPartySelectionModule;
    }

    public static OrionPartySelectionModule_ProvideOrionUnableToDisplayScreenFactoryFactory create(OrionPartySelectionModule orionPartySelectionModule) {
        return new OrionPartySelectionModule_ProvideOrionUnableToDisplayScreenFactoryFactory(orionPartySelectionModule);
    }

    public static OrionUnableToDisplayScreenFactory provideOrionUnableToDisplayScreenFactory(OrionPartySelectionModule orionPartySelectionModule) {
        return (OrionUnableToDisplayScreenFactory) i.e(orionPartySelectionModule.provideOrionUnableToDisplayScreenFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUnableToDisplayScreenFactory m683get() {
        return provideOrionUnableToDisplayScreenFactory(this.module);
    }
}
