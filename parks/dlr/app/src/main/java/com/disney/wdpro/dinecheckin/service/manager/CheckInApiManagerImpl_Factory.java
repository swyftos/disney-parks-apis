package com.disney.wdpro.dinecheckin.service.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInApiManagerImpl_Factory implements e<CheckInApiManagerImpl> {
    private final j<CheckInApiClient> checkInApiClientProvider;
    private final j<x> timeProvider;

    private CheckInApiManagerImpl_Factory(j<CheckInApiClient> jVar, j<x> jVar2) {
        this.checkInApiClientProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static CheckInApiManagerImpl_Factory create(j<CheckInApiClient> jVar, j<x> jVar2) {
        return new CheckInApiManagerImpl_Factory(jVar, jVar2);
    }

    public static CheckInApiManagerImpl newInstance(CheckInApiClient checkInApiClient, x xVar) {
        return new CheckInApiManagerImpl(checkInApiClient, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInApiManagerImpl m164get() {
        return newInstance((CheckInApiClient) this.checkInApiClientProvider.get(), (x) this.timeProvider.get());
    }
}
