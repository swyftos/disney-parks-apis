package com.disney.wdpro.ma.detail.ui.detail.mappers;

import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class EntitlementGuestDetailsToMAEntitlementPartyGuest_Factory implements e<EntitlementGuestDetailsToMAEntitlementPartyGuest> {
    private final j<GuestNameFormatter> guestNameFormatterProvider;

    private EntitlementGuestDetailsToMAEntitlementPartyGuest_Factory(j<GuestNameFormatter> jVar) {
        this.guestNameFormatterProvider = jVar;
    }

    public static EntitlementGuestDetailsToMAEntitlementPartyGuest_Factory create(j<GuestNameFormatter> jVar) {
        return new EntitlementGuestDetailsToMAEntitlementPartyGuest_Factory(jVar);
    }

    public static EntitlementGuestDetailsToMAEntitlementPartyGuest newInstance(GuestNameFormatter guestNameFormatter) {
        return new EntitlementGuestDetailsToMAEntitlementPartyGuest(guestNameFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementGuestDetailsToMAEntitlementPartyGuest m105get() {
        return newInstance((GuestNameFormatter) this.guestNameFormatterProvider.get());
    }
}
