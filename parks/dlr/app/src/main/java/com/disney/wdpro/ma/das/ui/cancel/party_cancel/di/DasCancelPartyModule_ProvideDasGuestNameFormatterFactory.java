package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestNameFormatter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyModule_ProvideDasGuestNameFormatterFactory implements e<DasGuestNameFormatter> {
    private final j<DefaultDasGuestNameFormatter> formatterProvider;
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvideDasGuestNameFormatterFactory(DasCancelPartyModule dasCancelPartyModule, j<DefaultDasGuestNameFormatter> jVar) {
        this.module = dasCancelPartyModule;
        this.formatterProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideDasGuestNameFormatterFactory create(DasCancelPartyModule dasCancelPartyModule, j<DefaultDasGuestNameFormatter> jVar) {
        return new DasCancelPartyModule_ProvideDasGuestNameFormatterFactory(dasCancelPartyModule, jVar);
    }

    public static DasGuestNameFormatter provideDasGuestNameFormatter(DasCancelPartyModule dasCancelPartyModule, DefaultDasGuestNameFormatter defaultDasGuestNameFormatter) {
        return (DasGuestNameFormatter) i.e(dasCancelPartyModule.provideDasGuestNameFormatter(defaultDasGuestNameFormatter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestNameFormatter m107get() {
        return provideDasGuestNameFormatter(this.module, (DefaultDasGuestNameFormatter) this.formatterProvider.get());
    }
}
