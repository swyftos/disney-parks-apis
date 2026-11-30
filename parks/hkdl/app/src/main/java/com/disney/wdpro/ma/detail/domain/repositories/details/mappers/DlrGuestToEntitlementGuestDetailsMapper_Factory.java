package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentAccessor;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class DlrGuestToEntitlementGuestDetailsMapper_Factory implements e<DlrGuestToEntitlementGuestDetailsMapper> {
    private final j<PassDetailsContentAccessor> contentAccessorProvider;

    private DlrGuestToEntitlementGuestDetailsMapper_Factory(j<PassDetailsContentAccessor> jVar) {
        this.contentAccessorProvider = jVar;
    }

    public static DlrGuestToEntitlementGuestDetailsMapper_Factory create(j<PassDetailsContentAccessor> jVar) {
        return new DlrGuestToEntitlementGuestDetailsMapper_Factory(jVar);
    }

    public static DlrGuestToEntitlementGuestDetailsMapper newInstance(PassDetailsContentAccessor passDetailsContentAccessor) {
        return new DlrGuestToEntitlementGuestDetailsMapper(passDetailsContentAccessor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DlrGuestToEntitlementGuestDetailsMapper m21get() {
        return newInstance((PassDetailsContentAccessor) this.contentAccessorProvider.get());
    }
}
