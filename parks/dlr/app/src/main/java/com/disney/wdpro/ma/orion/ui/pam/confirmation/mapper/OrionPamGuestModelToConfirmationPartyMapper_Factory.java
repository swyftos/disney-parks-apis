package com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamGuestModelToConfirmationPartyMapper_Factory implements e<OrionPamGuestModelToConfirmationPartyMapper> {
    private final j<OrionDestination> orionDestinationProvider;

    private OrionPamGuestModelToConfirmationPartyMapper_Factory(j<OrionDestination> jVar) {
        this.orionDestinationProvider = jVar;
    }

    public static OrionPamGuestModelToConfirmationPartyMapper_Factory create(j<OrionDestination> jVar) {
        return new OrionPamGuestModelToConfirmationPartyMapper_Factory(jVar);
    }

    public static OrionPamGuestModelToConfirmationPartyMapper newInstance(OrionDestination orionDestination) {
        return new OrionPamGuestModelToConfirmationPartyMapper(orionDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamGuestModelToConfirmationPartyMapper m547get() {
        return newInstance((OrionDestination) this.orionDestinationProvider.get());
    }
}
