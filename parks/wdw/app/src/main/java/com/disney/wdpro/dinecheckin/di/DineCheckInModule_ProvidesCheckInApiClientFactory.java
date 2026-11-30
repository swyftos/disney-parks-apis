package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClientImpl;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DineCheckInModule_ProvidesCheckInApiClientFactory implements jm0.e<CheckInApiClient> {
    private final j<CheckInApiClientImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvidesCheckInApiClientFactory(DineCheckInModule dineCheckInModule, j<CheckInApiClientImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvidesCheckInApiClientFactory create(DineCheckInModule dineCheckInModule, j<CheckInApiClientImpl> jVar) {
        return new DineCheckInModule_ProvidesCheckInApiClientFactory(dineCheckInModule, jVar);
    }

    public static CheckInApiClient providesCheckInApiClient(DineCheckInModule dineCheckInModule, CheckInApiClientImpl checkInApiClientImpl) {
        return (CheckInApiClient) i.e(dineCheckInModule.providesCheckInApiClient(checkInApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInApiClient m113get() {
        return providesCheckInApiClient(this.module, (CheckInApiClientImpl) this.implProvider.get());
    }
}
