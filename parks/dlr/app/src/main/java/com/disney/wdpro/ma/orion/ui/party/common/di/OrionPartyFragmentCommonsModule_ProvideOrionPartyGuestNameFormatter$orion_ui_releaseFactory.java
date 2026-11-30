package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.DefaultOrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionPartyGuestNameFormatter$orion_ui_releaseFactory implements e<OrionPartyGuestNameFormatter> {
    private final j<DefaultOrionPartyGuestNameFormatter> formatterProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionPartyGuestNameFormatter$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<DefaultOrionPartyGuestNameFormatter> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.formatterProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionPartyGuestNameFormatter$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<DefaultOrionPartyGuestNameFormatter> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionPartyGuestNameFormatter$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyGuestNameFormatter provideOrionPartyGuestNameFormatter$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, DefaultOrionPartyGuestNameFormatter defaultOrionPartyGuestNameFormatter) {
        return (OrionPartyGuestNameFormatter) i.e(orionPartyFragmentCommonsModule.provideOrionPartyGuestNameFormatter$orion_ui_release(defaultOrionPartyGuestNameFormatter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyGuestNameFormatter m665get() {
        return provideOrionPartyGuestNameFormatter$orion_ui_release(this.module, (DefaultOrionPartyGuestNameFormatter) this.formatterProvider.get());
    }
}
