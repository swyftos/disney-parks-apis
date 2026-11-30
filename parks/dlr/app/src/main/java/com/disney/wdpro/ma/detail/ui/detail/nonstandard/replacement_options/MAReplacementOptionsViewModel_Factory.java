package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAReplacementOptionsViewModel_Factory implements tk0.e<MAReplacementOptionsViewModel> {
    private final j<l> facilityRepositoryProvider;
    private final j<k> facilityTypeContainerProvider;
    private final j<MADetailNavigationOutputs> navigationOutputsProvider;
    private final j<ParkDestinationSpecificHandler> parkDestinationSpecificHandlerProvider;
    private final j<MAReplacementOptionsViewTypeFactory> viewTypeFactoryProvider;

    private MAReplacementOptionsViewModel_Factory(j<l> jVar, j<k> jVar2, j<MAReplacementOptionsViewTypeFactory> jVar3, j<MADetailNavigationOutputs> jVar4, j<ParkDestinationSpecificHandler> jVar5) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.viewTypeFactoryProvider = jVar3;
        this.navigationOutputsProvider = jVar4;
        this.parkDestinationSpecificHandlerProvider = jVar5;
    }

    public static MAReplacementOptionsViewModel_Factory create(j<l> jVar, j<k> jVar2, j<MAReplacementOptionsViewTypeFactory> jVar3, j<MADetailNavigationOutputs> jVar4, j<ParkDestinationSpecificHandler> jVar5) {
        return new MAReplacementOptionsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MAReplacementOptionsViewModel newInstance(l lVar, k kVar, MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory, MADetailNavigationOutputs mADetailNavigationOutputs, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        return new MAReplacementOptionsViewModel(lVar, kVar, mAReplacementOptionsViewTypeFactory, mADetailNavigationOutputs, parkDestinationSpecificHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReplacementOptionsViewModel m122get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (k) this.facilityTypeContainerProvider.get(), (MAReplacementOptionsViewTypeFactory) this.viewTypeFactoryProvider.get(), (MADetailNavigationOutputs) this.navigationOutputsProvider.get(), (ParkDestinationSpecificHandler) this.parkDestinationSpecificHandlerProvider.get());
    }
}
