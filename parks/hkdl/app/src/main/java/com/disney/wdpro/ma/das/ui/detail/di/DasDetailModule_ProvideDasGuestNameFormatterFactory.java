package com.disney.wdpro.ma.das.ui.detail.di;

import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestNameFormatter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDetailModule_ProvideDasGuestNameFormatterFactory implements e<DasGuestNameFormatter> {
    private final j<DefaultDasGuestNameFormatter> formatterProvider;
    private final DasDetailModule module;

    private DasDetailModule_ProvideDasGuestNameFormatterFactory(DasDetailModule dasDetailModule, j<DefaultDasGuestNameFormatter> jVar) {
        this.module = dasDetailModule;
        this.formatterProvider = jVar;
    }

    public static DasDetailModule_ProvideDasGuestNameFormatterFactory create(DasDetailModule dasDetailModule, j<DefaultDasGuestNameFormatter> jVar) {
        return new DasDetailModule_ProvideDasGuestNameFormatterFactory(dasDetailModule, jVar);
    }

    public static DasGuestNameFormatter provideDasGuestNameFormatter(DasDetailModule dasDetailModule, DefaultDasGuestNameFormatter defaultDasGuestNameFormatter) {
        return (DasGuestNameFormatter) i.e(dasDetailModule.provideDasGuestNameFormatter(defaultDasGuestNameFormatter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestNameFormatter m190get() {
        return provideDasGuestNameFormatter(this.module, (DefaultDasGuestNameFormatter) this.formatterProvider.get());
    }
}
