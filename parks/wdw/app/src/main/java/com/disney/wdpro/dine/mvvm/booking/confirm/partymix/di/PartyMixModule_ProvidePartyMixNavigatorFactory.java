package com.disney.wdpro.dine.mvvm.booking.confirm.partymix.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixNavigatorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class PartyMixModule_ProvidePartyMixNavigatorFactory implements e<PartyMixNavigator> {
    private final j<PartyMixNavigatorImpl> implProvider;
    private final PartyMixModule module;

    private PartyMixModule_ProvidePartyMixNavigatorFactory(PartyMixModule partyMixModule, j<PartyMixNavigatorImpl> jVar) {
        this.module = partyMixModule;
        this.implProvider = jVar;
    }

    public static PartyMixModule_ProvidePartyMixNavigatorFactory create(PartyMixModule partyMixModule, j<PartyMixNavigatorImpl> jVar) {
        return new PartyMixModule_ProvidePartyMixNavigatorFactory(partyMixModule, jVar);
    }

    public static PartyMixNavigator providePartyMixNavigator(PartyMixModule partyMixModule, PartyMixNavigatorImpl partyMixNavigatorImpl) {
        return (PartyMixNavigator) i.e(partyMixModule.providePartyMixNavigator(partyMixNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixNavigator m184get() {
        return providePartyMixNavigator(this.module, (PartyMixNavigatorImpl) this.implProvider.get());
    }
}
