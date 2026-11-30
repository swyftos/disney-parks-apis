package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorderImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideGeolocationEventRecorderFactory implements tk0.e<DineCheckInGeolocationEventRecorder> {
    private final j<DineCheckInGeolocationEventRecorderImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideGeolocationEventRecorderFactory(DineCheckInModule dineCheckInModule, j<DineCheckInGeolocationEventRecorderImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideGeolocationEventRecorderFactory create(DineCheckInModule dineCheckInModule, j<DineCheckInGeolocationEventRecorderImpl> jVar) {
        return new DineCheckInModule_ProvideGeolocationEventRecorderFactory(dineCheckInModule, jVar);
    }

    public static DineCheckInGeolocationEventRecorder provideGeolocationEventRecorder(DineCheckInModule dineCheckInModule, DineCheckInGeolocationEventRecorderImpl dineCheckInGeolocationEventRecorderImpl) {
        return (DineCheckInGeolocationEventRecorder) i.e(dineCheckInModule.provideGeolocationEventRecorder(dineCheckInGeolocationEventRecorderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInGeolocationEventRecorder m110get() {
        return provideGeolocationEventRecorder(this.module, (DineCheckInGeolocationEventRecorderImpl) this.implProvider.get());
    }
}
