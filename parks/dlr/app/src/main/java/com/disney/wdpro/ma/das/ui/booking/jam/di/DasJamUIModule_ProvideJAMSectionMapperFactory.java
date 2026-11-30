package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.booking.jam.DasJamSectionMapper;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasJamUIModule_ProvideJAMSectionMapperFactory implements e<DasJamSectionMapper> {
    private final j<o> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideJAMSectionMapperFactory(DasJamUIModule dasJamUIModule, j<o> jVar, j<DasDestination> jVar2) {
        this.module = dasJamUIModule;
        this.crashHelperProvider = jVar;
        this.dasDestinationProvider = jVar2;
    }

    public static DasJamUIModule_ProvideJAMSectionMapperFactory create(DasJamUIModule dasJamUIModule, j<o> jVar, j<DasDestination> jVar2) {
        return new DasJamUIModule_ProvideJAMSectionMapperFactory(dasJamUIModule, jVar, jVar2);
    }

    public static DasJamSectionMapper provideJAMSectionMapper(DasJamUIModule dasJamUIModule, o oVar, DasDestination dasDestination) {
        return (DasJamSectionMapper) i.e(dasJamUIModule.provideJAMSectionMapper(oVar, dasDestination));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamSectionMapper m34get() {
        return provideJAMSectionMapper(this.module, (o) this.crashHelperProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
