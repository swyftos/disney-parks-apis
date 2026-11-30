package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes33.dex */
public final class ReservationDetailManagerImpl_Factory implements jm0.e<ReservationDetailManagerImpl> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<DineBookingManager> dineBookingManagerProvider;
    private final jm0.j<DineFacilityManager> dineFacilityManagerProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> syncFacilityManagerProvider;

    private ReservationDetailManagerImpl_Factory(jm0.j<com.disney.wdpro.facilityui.manager.p> jVar, jm0.j<DineFacilityManager> jVar2, jm0.j<DineBookingManager> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<ProfileManager> jVar5) {
        this.syncFacilityManagerProvider = jVar;
        this.dineFacilityManagerProvider = jVar2;
        this.dineBookingManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
    }

    public static ReservationDetailManagerImpl_Factory create(jm0.j<com.disney.wdpro.facilityui.manager.p> jVar, jm0.j<DineFacilityManager> jVar2, jm0.j<DineBookingManager> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<ProfileManager> jVar5) {
        return new ReservationDetailManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ReservationDetailManagerImpl newInstance(com.disney.wdpro.facilityui.manager.p pVar, DineFacilityManager dineFacilityManager, DineBookingManager dineBookingManager, AuthenticationManager authenticationManager, ProfileManager profileManager) {
        return new ReservationDetailManagerImpl(pVar, dineFacilityManager, dineBookingManager, authenticationManager, profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailManagerImpl m548get() {
        return newInstance((com.disney.wdpro.facilityui.manager.p) this.syncFacilityManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
