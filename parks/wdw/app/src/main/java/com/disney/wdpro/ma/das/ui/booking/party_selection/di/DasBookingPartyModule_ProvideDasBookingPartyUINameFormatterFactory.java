package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.domain.common.DasBookingPartyUINameFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasBookingPartyModule_ProvideDasBookingPartyUINameFormatterFactory implements e<DasGuestDisplayedTextFormatter> {
    private final DasBookingPartyModule module;
    private final j<DasBookingPartyUINameFormatter> uiFormatterProvider;

    private DasBookingPartyModule_ProvideDasBookingPartyUINameFormatterFactory(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyUINameFormatter> jVar) {
        this.module = dasBookingPartyModule;
        this.uiFormatterProvider = jVar;
    }

    public static DasBookingPartyModule_ProvideDasBookingPartyUINameFormatterFactory create(DasBookingPartyModule dasBookingPartyModule, j<DasBookingPartyUINameFormatter> jVar) {
        return new DasBookingPartyModule_ProvideDasBookingPartyUINameFormatterFactory(dasBookingPartyModule, jVar);
    }

    public static DasGuestDisplayedTextFormatter provideDasBookingPartyUINameFormatter(DasBookingPartyModule dasBookingPartyModule, DasBookingPartyUINameFormatter dasBookingPartyUINameFormatter) {
        return (DasGuestDisplayedTextFormatter) i.e(dasBookingPartyModule.provideDasBookingPartyUINameFormatter(dasBookingPartyUINameFormatter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestDisplayedTextFormatter m56get() {
        return provideDasBookingPartyUINameFormatter(this.module, (DasBookingPartyUINameFormatter) this.uiFormatterProvider.get());
    }
}
