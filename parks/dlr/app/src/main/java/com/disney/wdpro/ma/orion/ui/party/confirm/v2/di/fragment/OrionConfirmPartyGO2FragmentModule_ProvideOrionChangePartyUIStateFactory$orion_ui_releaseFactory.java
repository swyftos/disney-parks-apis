package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.OrionConfirmPartyUIStateFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2FragmentModule_ProvideOrionChangePartyUIStateFactory$orion_ui_releaseFactory implements e<OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen>> {
    private final j<OrionConfirmPartyUIStateFactory> implProvider;
    private final OrionConfirmPartyGO2FragmentModule module;

    private OrionConfirmPartyGO2FragmentModule_ProvideOrionChangePartyUIStateFactory$orion_ui_releaseFactory(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionConfirmPartyUIStateFactory> jVar) {
        this.module = orionConfirmPartyGO2FragmentModule;
        this.implProvider = jVar;
    }

    public static OrionConfirmPartyGO2FragmentModule_ProvideOrionChangePartyUIStateFactory$orion_ui_releaseFactory create(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<OrionConfirmPartyUIStateFactory> jVar) {
        return new OrionConfirmPartyGO2FragmentModule_ProvideOrionChangePartyUIStateFactory$orion_ui_releaseFactory(orionConfirmPartyGO2FragmentModule, jVar);
    }

    public static OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> provideOrionChangePartyUIStateFactory$orion_ui_release(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, OrionConfirmPartyUIStateFactory orionConfirmPartyUIStateFactory) {
        return (OrionUIStateFactory) i.e(orionConfirmPartyGO2FragmentModule.provideOrionChangePartyUIStateFactory$orion_ui_release(orionConfirmPartyUIStateFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> m695get() {
        return provideOrionChangePartyUIStateFactory$orion_ui_release(this.module, (OrionConfirmPartyUIStateFactory) this.implProvider.get());
    }
}
