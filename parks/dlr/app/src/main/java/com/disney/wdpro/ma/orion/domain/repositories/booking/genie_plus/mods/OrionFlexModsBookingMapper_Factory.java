package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModsBookingMapper_Factory implements e<OrionFlexModsBookingMapper> {

    private static final class InstanceHolder {
        static final OrionFlexModsBookingMapper_Factory INSTANCE = new OrionFlexModsBookingMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionFlexModsBookingMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionFlexModsBookingMapper newInstance() {
        return new OrionFlexModsBookingMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsBookingMapper m7get() {
        return newInstance();
    }
}
