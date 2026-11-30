package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.ui.booking.jam.DasJamSectionMapper;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import dl0.e;
import dl0.i;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasJamUIModule_ProvideJAMSectionMapperFactory implements e<DasJamSectionMapper> {
    private final j<n> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideJAMSectionMapperFactory(DasJamUIModule dasJamUIModule, j<n> jVar, j<DasDestination> jVar2) {
        this.module = dasJamUIModule;
        this.crashHelperProvider = jVar;
        this.dasDestinationProvider = jVar2;
    }

    public static DasJamUIModule_ProvideJAMSectionMapperFactory create(DasJamUIModule dasJamUIModule, j<n> jVar, j<DasDestination> jVar2) {
        return new DasJamUIModule_ProvideJAMSectionMapperFactory(dasJamUIModule, jVar, jVar2);
    }

    public static DasJamSectionMapper provideJAMSectionMapper(DasJamUIModule dasJamUIModule, n nVar, DasDestination dasDestination) {
        return (DasJamSectionMapper) i.e(dasJamUIModule.provideJAMSectionMapper(nVar, dasDestination));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamSectionMapper m72get() {
        return provideJAMSectionMapper(this.module, (n) this.crashHelperProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
