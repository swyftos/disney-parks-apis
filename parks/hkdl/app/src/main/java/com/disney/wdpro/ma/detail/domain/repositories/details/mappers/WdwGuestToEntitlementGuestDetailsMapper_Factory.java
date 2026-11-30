package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class WdwGuestToEntitlementGuestDetailsMapper_Factory implements e<WdwGuestToEntitlementGuestDetailsMapper> {
    private final j<ov.a> avatarApiClientProvider;

    private WdwGuestToEntitlementGuestDetailsMapper_Factory(j<ov.a> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static WdwGuestToEntitlementGuestDetailsMapper_Factory create(j<ov.a> jVar) {
        return new WdwGuestToEntitlementGuestDetailsMapper_Factory(jVar);
    }

    public static WdwGuestToEntitlementGuestDetailsMapper newInstance(ov.a aVar) {
        return new WdwGuestToEntitlementGuestDetailsMapper(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WdwGuestToEntitlementGuestDetailsMapper m25get() {
        return newInstance((ov.a) this.avatarApiClientProvider.get());
    }
}
