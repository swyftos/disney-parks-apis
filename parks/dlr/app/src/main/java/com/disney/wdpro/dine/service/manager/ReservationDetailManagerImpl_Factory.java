package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailManagerImpl_Factory implements tk0.e<ReservationDetailManagerImpl> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<DineBookingManager> dineBookingManagerProvider;
    private final tk0.j<DineFacilityManager> dineFacilityManagerProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> syncFacilityManagerProvider;

    private ReservationDetailManagerImpl_Factory(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<DineFacilityManager> jVar2, tk0.j<DineBookingManager> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<ProfileManager> jVar5) {
        this.syncFacilityManagerProvider = jVar;
        this.dineFacilityManagerProvider = jVar2;
        this.dineBookingManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
    }

    public static ReservationDetailManagerImpl_Factory create(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<DineFacilityManager> jVar2, tk0.j<DineBookingManager> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<ProfileManager> jVar5) {
        return new ReservationDetailManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ReservationDetailManagerImpl newInstance(com.disney.wdpro.facilityui.manager.n nVar, DineFacilityManager dineFacilityManager, DineBookingManager dineBookingManager, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager) {
        return new ReservationDetailManagerImpl(nVar, dineFacilityManager, dineBookingManager, fVar, profileManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationDetailManagerImpl m468get() {
        return newInstance((com.disney.wdpro.facilityui.manager.n) this.syncFacilityManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}
