package com.disney.wdpro.ma.orion.domain.repositories.guest.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MAEntitlementGuestDetailsToDomainGuestModelMapper_Factory implements e<MAEntitlementGuestDetailsToDomainGuestModelMapper> {
    private final j<o> crashHelperProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private MAEntitlementGuestDetailsToDomainGuestModelMapper_Factory(j<OrionDestination> jVar, j<o> jVar2) {
        this.orionDestinationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MAEntitlementGuestDetailsToDomainGuestModelMapper_Factory create(j<OrionDestination> jVar, j<o> jVar2) {
        return new MAEntitlementGuestDetailsToDomainGuestModelMapper_Factory(jVar, jVar2);
    }

    public static MAEntitlementGuestDetailsToDomainGuestModelMapper newInstance(OrionDestination orionDestination, o oVar) {
        return new MAEntitlementGuestDetailsToDomainGuestModelMapper(orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementGuestDetailsToDomainGuestModelMapper m48get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
