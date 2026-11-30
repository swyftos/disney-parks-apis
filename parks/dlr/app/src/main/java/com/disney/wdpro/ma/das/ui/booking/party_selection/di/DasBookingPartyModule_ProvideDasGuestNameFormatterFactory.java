package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestNameFormatter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingPartyModule_ProvideDasGuestNameFormatterFactory implements e<DasGuestNameFormatter> {
    private final j<DefaultDasGuestNameFormatter> formatterProvider;
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvideDasGuestNameFormatterFactory(DasBookingPartyModule dasBookingPartyModule, j<DefaultDasGuestNameFormatter> jVar) {
        this.module = dasBookingPartyModule;
        this.formatterProvider = jVar;
    }

    public static DasBookingPartyModule_ProvideDasGuestNameFormatterFactory create(DasBookingPartyModule dasBookingPartyModule, j<DefaultDasGuestNameFormatter> jVar) {
        return new DasBookingPartyModule_ProvideDasGuestNameFormatterFactory(dasBookingPartyModule, jVar);
    }

    public static DasGuestNameFormatter provideDasGuestNameFormatter(DasBookingPartyModule dasBookingPartyModule, DefaultDasGuestNameFormatter defaultDasGuestNameFormatter) {
        return (DasGuestNameFormatter) i.e(dasBookingPartyModule.provideDasGuestNameFormatter(defaultDasGuestNameFormatter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestNameFormatter m58get() {
        return provideDasGuestNameFormatter(this.module, (DefaultDasGuestNameFormatter) this.formatterProvider.get());
    }
}
