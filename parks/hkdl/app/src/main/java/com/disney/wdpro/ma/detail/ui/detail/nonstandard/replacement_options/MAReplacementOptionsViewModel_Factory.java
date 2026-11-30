package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import dl0.j;
import js.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAReplacementOptionsViewModel_Factory implements dl0.e<MAReplacementOptionsViewModel> {
    private final j<m> facilityRepositoryProvider;
    private final j<qt.j> facilityTypeContainerProvider;
    private final j<MADetailNavigationOutputs> navigationOutputsProvider;
    private final j<ParkDestinationSpecificHandler> parkDestinationSpecificHandlerProvider;
    private final j<MAReplacementOptionsViewTypeFactory> viewTypeFactoryProvider;

    private MAReplacementOptionsViewModel_Factory(j<m> jVar, j<qt.j> jVar2, j<MAReplacementOptionsViewTypeFactory> jVar3, j<MADetailNavigationOutputs> jVar4, j<ParkDestinationSpecificHandler> jVar5) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.viewTypeFactoryProvider = jVar3;
        this.navigationOutputsProvider = jVar4;
        this.parkDestinationSpecificHandlerProvider = jVar5;
    }

    public static MAReplacementOptionsViewModel_Factory create(j<m> jVar, j<qt.j> jVar2, j<MAReplacementOptionsViewTypeFactory> jVar3, j<MADetailNavigationOutputs> jVar4, j<ParkDestinationSpecificHandler> jVar5) {
        return new MAReplacementOptionsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MAReplacementOptionsViewModel newInstance(m mVar, qt.j jVar, MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory, MADetailNavigationOutputs mADetailNavigationOutputs, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        return new MAReplacementOptionsViewModel(mVar, jVar, mAReplacementOptionsViewTypeFactory, mADetailNavigationOutputs, parkDestinationSpecificHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReplacementOptionsViewModel m122get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (qt.j) this.facilityTypeContainerProvider.get(), (MAReplacementOptionsViewTypeFactory) this.viewTypeFactoryProvider.get(), (MADetailNavigationOutputs) this.navigationOutputsProvider.get(), (ParkDestinationSpecificHandler) this.parkDestinationSpecificHandlerProvider.get());
    }
}
