package com.disney.wdpro.ma.detail.ui.detail.mappers;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper_Factory implements e<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final j<GuestNameFormatter> guestNameFormatterProvider;

    private EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper_Factory(j<GuestNameFormatter> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        this.guestNameFormatterProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper_Factory create(j<GuestNameFormatter> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        return new EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper_Factory(jVar, jVar2);
    }

    public static EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper newInstance(GuestNameFormatter guestNameFormatter, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper(guestNameFormatter, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper m106get() {
        return newInstance((GuestNameFormatter) this.guestNameFormatterProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
