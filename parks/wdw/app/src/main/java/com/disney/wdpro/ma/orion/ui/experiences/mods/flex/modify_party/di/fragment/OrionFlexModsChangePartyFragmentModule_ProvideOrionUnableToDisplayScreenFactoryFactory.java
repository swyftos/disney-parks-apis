package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory implements e<OrionUnableToDisplayScreenFactory> {
    private final OrionFlexModsChangePartyFragmentModule module;

    private OrionFlexModsChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        this.module = orionFlexModsChangePartyFragmentModule;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return new OrionFlexModsChangePartyFragmentModule_ProvideOrionUnableToDisplayScreenFactoryFactory(orionFlexModsChangePartyFragmentModule);
    }

    public static OrionUnableToDisplayScreenFactory provideOrionUnableToDisplayScreenFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule) {
        return (OrionUnableToDisplayScreenFactory) i.e(orionFlexModsChangePartyFragmentModule.provideOrionUnableToDisplayScreenFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUnableToDisplayScreenFactory m343get() {
        return provideOrionUnableToDisplayScreenFactory(this.module);
    }
}
