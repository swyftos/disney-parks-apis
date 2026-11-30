package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class EntitlementGuestAvatarMapper_Factory implements e<EntitlementGuestAvatarMapper> {

    private static final class InstanceHolder {
        static final EntitlementGuestAvatarMapper_Factory INSTANCE = new EntitlementGuestAvatarMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static EntitlementGuestAvatarMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EntitlementGuestAvatarMapper newInstance() {
        return new EntitlementGuestAvatarMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementGuestAvatarMapper m23get() {
        return newInstance();
    }
}
