package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasJamSectionMapper_Factory implements tk0.e<DasJamSectionMapper> {
    private final j<o> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;

    private DasJamSectionMapper_Factory(j<o> jVar, j<DasDestination> jVar2) {
        this.crashHelperProvider = jVar;
        this.dasDestinationProvider = jVar2;
    }

    public static DasJamSectionMapper_Factory create(j<o> jVar, j<DasDestination> jVar2) {
        return new DasJamSectionMapper_Factory(jVar, jVar2);
    }

    public static DasJamSectionMapper newInstance(o oVar, DasDestination dasDestination) {
        return new DasJamSectionMapper(oVar, dasDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamSectionMapper m27get() {
        return newInstance((o) this.crashHelperProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
