package com.disney.wdpro.ma.orion.ui.pam.confirmation.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedV2ViewTypeFactory_Factory implements e<OrionPamPaymentConfirmedV2ViewTypeFactory> {
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<OrionDestination> orionDestinationProvider;
    private final j<x> timeProvider;

    private OrionPamPaymentConfirmedV2ViewTypeFactory_Factory(j<MAFacilityRepository> jVar, j<OrionDestination> jVar2, j<x> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.orionDestinationProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionPamPaymentConfirmedV2ViewTypeFactory_Factory create(j<MAFacilityRepository> jVar, j<OrionDestination> jVar2, j<x> jVar3) {
        return new OrionPamPaymentConfirmedV2ViewTypeFactory_Factory(jVar, jVar2, jVar3);
    }

    public static OrionPamPaymentConfirmedV2ViewTypeFactory newInstance(MAFacilityRepository mAFacilityRepository, OrionDestination orionDestination, x xVar) {
        return new OrionPamPaymentConfirmedV2ViewTypeFactory(mAFacilityRepository, orionDestination, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmedV2ViewTypeFactory m546get() {
        return newInstance((MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionDestination) this.orionDestinationProvider.get(), (x) this.timeProvider.get());
    }
}
