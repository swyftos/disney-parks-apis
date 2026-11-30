package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualPurchaseNavigationModule_ProvidesOrionNavigationMachineProvider$orion_ui_releaseFactory implements e<OrionIndividualPurchaseNavigationMachineProvider> {
    private final j<OrionDestination> destinationProvider;
    private final OrionIndividualPurchaseNavigationModule module;

    private OrionIndividualPurchaseNavigationModule_ProvidesOrionNavigationMachineProvider$orion_ui_releaseFactory(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<OrionDestination> jVar) {
        this.module = orionIndividualPurchaseNavigationModule;
        this.destinationProvider = jVar;
    }

    public static OrionIndividualPurchaseNavigationModule_ProvidesOrionNavigationMachineProvider$orion_ui_releaseFactory create(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<OrionDestination> jVar) {
        return new OrionIndividualPurchaseNavigationModule_ProvidesOrionNavigationMachineProvider$orion_ui_releaseFactory(orionIndividualPurchaseNavigationModule, jVar);
    }

    public static OrionIndividualPurchaseNavigationMachineProvider providesOrionNavigationMachineProvider$orion_ui_release(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, OrionDestination orionDestination) {
        return (OrionIndividualPurchaseNavigationMachineProvider) i.e(orionIndividualPurchaseNavigationModule.providesOrionNavigationMachineProvider$orion_ui_release(orionDestination));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualPurchaseNavigationMachineProvider m501get() {
        return providesOrionNavigationMachineProvider$orion_ui_release(this.module, (OrionDestination) this.destinationProvider.get());
    }
}
