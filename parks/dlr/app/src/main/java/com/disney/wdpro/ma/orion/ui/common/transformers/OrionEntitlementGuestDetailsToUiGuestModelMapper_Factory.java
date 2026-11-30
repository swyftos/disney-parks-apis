package com.disney.wdpro.ma.orion.ui.common.transformers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionEntitlementGuestDetailsToUiGuestModelMapper_Factory implements e<OrionEntitlementGuestDetailsToUiGuestModelMapper> {
    private final j<o> crashHelperProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private OrionEntitlementGuestDetailsToUiGuestModelMapper_Factory(j<OrionDestination> jVar, j<o> jVar2) {
        this.orionDestinationProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionEntitlementGuestDetailsToUiGuestModelMapper_Factory create(j<OrionDestination> jVar, j<o> jVar2) {
        return new OrionEntitlementGuestDetailsToUiGuestModelMapper_Factory(jVar, jVar2);
    }

    public static OrionEntitlementGuestDetailsToUiGuestModelMapper newInstance(OrionDestination orionDestination, o oVar) {
        return new OrionEntitlementGuestDetailsToUiGuestModelMapper(orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEntitlementGuestDetailsToUiGuestModelMapper m56get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
