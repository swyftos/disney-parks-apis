package com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2Fragment_MembersInjector implements sk0.b<OrionConfirmPartyGO2Fragment> {
    private final j<MAViewModelFactory<OrionConfirmPartyGO2ViewModel>> factoryViewModelProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;

    private OrionConfirmPartyGO2Fragment_MembersInjector(j<MAHeaderHelper> jVar, j<OrionPartyScreenConfig> jVar2, j<MAViewModelFactory<OrionConfirmPartyGO2ViewModel>> jVar3) {
        this.navHeaderHelperProvider = jVar;
        this.screenConfigProvider = jVar2;
        this.factoryViewModelProvider = jVar3;
    }

    public static sk0.b<OrionConfirmPartyGO2Fragment> create(j<MAHeaderHelper> jVar, j<OrionPartyScreenConfig> jVar2, j<MAViewModelFactory<OrionConfirmPartyGO2ViewModel>> jVar3) {
        return new OrionConfirmPartyGO2Fragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectFactoryViewModel(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment, MAViewModelFactory<OrionConfirmPartyGO2ViewModel> mAViewModelFactory) {
        orionConfirmPartyGO2Fragment.factoryViewModel = mAViewModelFactory;
    }

    public static void injectNavHeaderHelper(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment, MAHeaderHelper mAHeaderHelper) {
        orionConfirmPartyGO2Fragment.navHeaderHelper = mAHeaderHelper;
    }

    public static void injectScreenConfig(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment, OrionPartyScreenConfig orionPartyScreenConfig) {
        orionConfirmPartyGO2Fragment.screenConfig = orionPartyScreenConfig;
    }

    public void injectMembers(OrionConfirmPartyGO2Fragment orionConfirmPartyGO2Fragment) {
        injectNavHeaderHelper(orionConfirmPartyGO2Fragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        injectScreenConfig(orionConfirmPartyGO2Fragment, (OrionPartyScreenConfig) this.screenConfigProvider.get());
        injectFactoryViewModel(orionConfirmPartyGO2Fragment, (MAViewModelFactory) this.factoryViewModelProvider.get());
    }
}
