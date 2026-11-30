package com.disney.wdpro.dinecheckin.service.manager.reservation;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DiningReservationManagerImpl_Factory implements e<DiningReservationManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CheckInApiManager> checkInApiManagerProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DineReservationDataProvider> dineReservationDataProvider;
    private final j<DiningReservationWalkUpManager> diningReservationWalkUpManagerProvider;
    private final j<p> facilityManagerProvider;
    private final j<x> timeProvider;
    private final j<DineWalkUpListDataStorageManager> walkUpListDataStorageManagerProvider;

    private DiningReservationManagerImpl_Factory(j<DineReservationDataProvider> jVar, j<CheckInApiManager> jVar2, j<DiningReservationWalkUpManager> jVar3, j<p> jVar4, j<AuthenticationManager> jVar5, j<x> jVar6, j<DineWalkUpListDataStorageManager> jVar7, j<DineCheckInCopyProvider> jVar8) {
        this.dineReservationDataProvider = jVar;
        this.checkInApiManagerProvider = jVar2;
        this.diningReservationWalkUpManagerProvider = jVar3;
        this.facilityManagerProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.timeProvider = jVar6;
        this.walkUpListDataStorageManagerProvider = jVar7;
        this.copyProvider = jVar8;
    }

    public static DiningReservationManagerImpl_Factory create(j<DineReservationDataProvider> jVar, j<CheckInApiManager> jVar2, j<DiningReservationWalkUpManager> jVar3, j<p> jVar4, j<AuthenticationManager> jVar5, j<x> jVar6, j<DineWalkUpListDataStorageManager> jVar7, j<DineCheckInCopyProvider> jVar8) {
        return new DiningReservationManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static DiningReservationManagerImpl newInstance(DineReservationDataProvider dineReservationDataProvider, CheckInApiManager checkInApiManager, DiningReservationWalkUpManager diningReservationWalkUpManager, p pVar, AuthenticationManager authenticationManager, x xVar, DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, DineCheckInCopyProvider dineCheckInCopyProvider) {
        return new DiningReservationManagerImpl(dineReservationDataProvider, checkInApiManager, diningReservationWalkUpManager, pVar, authenticationManager, xVar, dineWalkUpListDataStorageManager, dineCheckInCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiningReservationManagerImpl m167get() {
        return newInstance((DineReservationDataProvider) this.dineReservationDataProvider.get(), (CheckInApiManager) this.checkInApiManagerProvider.get(), (DiningReservationWalkUpManager) this.diningReservationWalkUpManagerProvider.get(), (p) this.facilityManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (DineWalkUpListDataStorageManager) this.walkUpListDataStorageManagerProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
