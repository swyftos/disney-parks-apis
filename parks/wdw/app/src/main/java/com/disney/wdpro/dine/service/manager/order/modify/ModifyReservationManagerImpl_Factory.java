package com.disney.wdpro.dine.service.manager.order.modify;

import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyReservationManagerImpl_Factory implements e<ModifyReservationManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineBookingManager> dineBookingManagerProvider;
    private final j<DineCrashHelper> dineCrashHelperProvider;
    private final j<DineFacilityManager> dineFacilityManagerProvider;

    private ModifyReservationManagerImpl_Factory(j<DineBookingManager> jVar, j<DineFacilityManager> jVar2, j<DineCrashHelper> jVar3, j<AuthenticationManager> jVar4) {
        this.dineBookingManagerProvider = jVar;
        this.dineFacilityManagerProvider = jVar2;
        this.dineCrashHelperProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static ModifyReservationManagerImpl_Factory create(j<DineBookingManager> jVar, j<DineFacilityManager> jVar2, j<DineCrashHelper> jVar3, j<AuthenticationManager> jVar4) {
        return new ModifyReservationManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ModifyReservationManagerImpl newInstance(DineBookingManager dineBookingManager, DineFacilityManager dineFacilityManager, DineCrashHelper dineCrashHelper, AuthenticationManager authenticationManager) {
        return new ModifyReservationManagerImpl(dineBookingManager, dineFacilityManager, dineCrashHelper, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationManagerImpl m554get() {
        return newInstance((DineBookingManager) this.dineBookingManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (DineCrashHelper) this.dineCrashHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
