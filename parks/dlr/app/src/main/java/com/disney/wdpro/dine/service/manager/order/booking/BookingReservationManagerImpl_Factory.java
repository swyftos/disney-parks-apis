package com.disney.wdpro.dine.service.manager.order.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingReservationManagerImpl_Factory implements e<BookingReservationManagerImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<DineBookingManager> dineBookingManagerProvider;
    private final j<DineFacilityManager> dineFacilityManagerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;

    private BookingReservationManagerImpl_Factory(j<ProfileManager> jVar, j<DineBookingManager> jVar2, j<DineFacilityManager> jVar3, j<f> jVar4, j<x> jVar5) {
        this.profileManagerProvider = jVar;
        this.dineBookingManagerProvider = jVar2;
        this.dineFacilityManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static BookingReservationManagerImpl_Factory create(j<ProfileManager> jVar, j<DineBookingManager> jVar2, j<DineFacilityManager> jVar3, j<f> jVar4, j<x> jVar5) {
        return new BookingReservationManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static BookingReservationManagerImpl newInstance(ProfileManager profileManager, DineBookingManager dineBookingManager, DineFacilityManager dineFacilityManager, f fVar, x xVar) {
        return new BookingReservationManagerImpl(profileManager, dineBookingManager, dineFacilityManager, fVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingReservationManagerImpl m473get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
