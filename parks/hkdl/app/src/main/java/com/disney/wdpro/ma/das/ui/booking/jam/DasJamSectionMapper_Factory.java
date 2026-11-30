package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasJamSectionMapper_Factory implements dl0.e<DasJamSectionMapper> {
    private final j<n> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;

    private DasJamSectionMapper_Factory(j<n> jVar, j<DasDestination> jVar2) {
        this.crashHelperProvider = jVar;
        this.dasDestinationProvider = jVar2;
    }

    public static DasJamSectionMapper_Factory create(j<n> jVar, j<DasDestination> jVar2) {
        return new DasJamSectionMapper_Factory(jVar, jVar2);
    }

    public static DasJamSectionMapper newInstance(n nVar, DasDestination dasDestination) {
        return new DasJamSectionMapper(nVar, dasDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamSectionMapper m65get() {
        return newInstance((n) this.crashHelperProvider.get(), (DasDestination) this.dasDestinationProvider.get());
    }
}
