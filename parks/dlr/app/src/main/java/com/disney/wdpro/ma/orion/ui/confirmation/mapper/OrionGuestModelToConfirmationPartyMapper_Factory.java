package com.disney.wdpro.ma.orion.ui.confirmation.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGuestModelToConfirmationPartyMapper_Factory implements e<OrionGuestModelToConfirmationPartyMapper> {

    private static final class InstanceHolder {
        static final OrionGuestModelToConfirmationPartyMapper_Factory INSTANCE = new OrionGuestModelToConfirmationPartyMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGuestModelToConfirmationPartyMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGuestModelToConfirmationPartyMapper newInstance() {
        return new OrionGuestModelToConfirmationPartyMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestModelToConfirmationPartyMapper m84get() {
        return newInstance();
    }
}
