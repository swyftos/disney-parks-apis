package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import dl0.e;
import dl0.j;
import ov.a;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class WdwGuestToEntitlementGuestDetailsMapper_Factory implements e<WdwGuestToEntitlementGuestDetailsMapper> {
    private final j<a> avatarApiClientProvider;

    private WdwGuestToEntitlementGuestDetailsMapper_Factory(j<a> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static WdwGuestToEntitlementGuestDetailsMapper_Factory create(j<a> jVar) {
        return new WdwGuestToEntitlementGuestDetailsMapper_Factory(jVar);
    }

    public static WdwGuestToEntitlementGuestDetailsMapper newInstance(a aVar) {
        return new WdwGuestToEntitlementGuestDetailsMapper(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WdwGuestToEntitlementGuestDetailsMapper m2get() {
        return newInstance((a) this.avatarApiClientProvider.get());
    }
}
