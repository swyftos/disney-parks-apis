package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class GuestToOrionParkEligibilityGuestMapper_Factory implements e<GuestToOrionParkEligibilityGuestMapper> {

    private static final class InstanceHolder {
        static final GuestToOrionParkEligibilityGuestMapper_Factory INSTANCE = new GuestToOrionParkEligibilityGuestMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static GuestToOrionParkEligibilityGuestMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GuestToOrionParkEligibilityGuestMapper newInstance() {
        return new GuestToOrionParkEligibilityGuestMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestToOrionParkEligibilityGuestMapper m104get() {
        return newInstance();
    }
}
