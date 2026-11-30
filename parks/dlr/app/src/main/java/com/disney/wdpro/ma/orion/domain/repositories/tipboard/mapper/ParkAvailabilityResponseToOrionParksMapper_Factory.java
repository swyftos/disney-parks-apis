package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ParkAvailabilityResponseToOrionParksMapper_Factory implements e<ParkAvailabilityResponseToOrionParksMapper> {
    private final j<GuestToOrionParkEligibilityGuestMapper> guestMapperProvider;
    private final j<x> timeProvider;

    private ParkAvailabilityResponseToOrionParksMapper_Factory(j<GuestToOrionParkEligibilityGuestMapper> jVar, j<x> jVar2) {
        this.guestMapperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static ParkAvailabilityResponseToOrionParksMapper_Factory create(j<GuestToOrionParkEligibilityGuestMapper> jVar, j<x> jVar2) {
        return new ParkAvailabilityResponseToOrionParksMapper_Factory(jVar, jVar2);
    }

    public static ParkAvailabilityResponseToOrionParksMapper newInstance(GuestToOrionParkEligibilityGuestMapper guestToOrionParkEligibilityGuestMapper, x xVar) {
        return new ParkAvailabilityResponseToOrionParksMapper(guestToOrionParkEligibilityGuestMapper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkAvailabilityResponseToOrionParksMapper m107get() {
        return newInstance((GuestToOrionParkEligibilityGuestMapper) this.guestMapperProvider.get(), (x) this.timeProvider.get());
    }
}
