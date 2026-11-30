package com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2FragmentModule_ProvidePartyManager$orion_ui_releaseFactory implements e<OrionPartyManagerForCompose> {
    private final j<o> crashHelperProvider;
    private final OrionConfirmPartyGO2FragmentModule module;
    private final j<MAGuestPriorityMapSortingProvider> sortingProvider;

    private OrionConfirmPartyGO2FragmentModule_ProvidePartyManager$orion_ui_releaseFactory(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<MAGuestPriorityMapSortingProvider> jVar, j<o> jVar2) {
        this.module = orionConfirmPartyGO2FragmentModule;
        this.sortingProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionConfirmPartyGO2FragmentModule_ProvidePartyManager$orion_ui_releaseFactory create(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, j<MAGuestPriorityMapSortingProvider> jVar, j<o> jVar2) {
        return new OrionConfirmPartyGO2FragmentModule_ProvidePartyManager$orion_ui_releaseFactory(orionConfirmPartyGO2FragmentModule, jVar, jVar2);
    }

    public static OrionPartyManagerForCompose providePartyManager$orion_ui_release(OrionConfirmPartyGO2FragmentModule orionConfirmPartyGO2FragmentModule, MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider, o oVar) {
        return (OrionPartyManagerForCompose) i.e(orionConfirmPartyGO2FragmentModule.providePartyManager$orion_ui_release(mAGuestPriorityMapSortingProvider, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerForCompose m696get() {
        return providePartyManager$orion_ui_release(this.module, (MAGuestPriorityMapSortingProvider) this.sortingProvider.get(), (o) this.crashHelperProvider.get());
    }
}
