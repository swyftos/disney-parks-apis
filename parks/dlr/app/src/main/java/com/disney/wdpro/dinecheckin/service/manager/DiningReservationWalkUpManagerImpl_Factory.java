package com.disney.wdpro.dinecheckin.service.manager;

import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DiningReservationWalkUpManagerImpl_Factory implements e<DiningReservationWalkUpManagerImpl> {
    private final j<CheckInApiClient> checkInApiClientProvider;
    private final j<WalkUpApiClient> walkUpApiClientProvider;

    private DiningReservationWalkUpManagerImpl_Factory(j<WalkUpApiClient> jVar, j<CheckInApiClient> jVar2) {
        this.walkUpApiClientProvider = jVar;
        this.checkInApiClientProvider = jVar2;
    }

    public static DiningReservationWalkUpManagerImpl_Factory create(j<WalkUpApiClient> jVar, j<CheckInApiClient> jVar2) {
        return new DiningReservationWalkUpManagerImpl_Factory(jVar, jVar2);
    }

    public static DiningReservationWalkUpManagerImpl newInstance(WalkUpApiClient walkUpApiClient, CheckInApiClient checkInApiClient) {
        return new DiningReservationWalkUpManagerImpl(walkUpApiClient, checkInApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningReservationWalkUpManagerImpl m166get() {
        return newInstance((WalkUpApiClient) this.walkUpApiClientProvider.get(), (CheckInApiClient) this.checkInApiClientProvider.get());
    }
}
