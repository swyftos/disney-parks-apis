package com.disney.wdpro.dine.service.manager.order.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingReservationManagerImpl_Factory implements e<BookingReservationManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<DineBookingManager> dineBookingManagerProvider;
    private final j<DineFacilityManager> dineFacilityManagerProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<x> timeProvider;

    private BookingReservationManagerImpl_Factory(j<ProfileManager> jVar, j<DineBookingManager> jVar2, j<DineFacilityManager> jVar3, j<AuthenticationManager> jVar4, j<x> jVar5) {
        this.profileManagerProvider = jVar;
        this.dineBookingManagerProvider = jVar2;
        this.dineFacilityManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static BookingReservationManagerImpl_Factory create(j<ProfileManager> jVar, j<DineBookingManager> jVar2, j<DineFacilityManager> jVar3, j<AuthenticationManager> jVar4, j<x> jVar5) {
        return new BookingReservationManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static BookingReservationManagerImpl newInstance(ProfileManager profileManager, DineBookingManager dineBookingManager, DineFacilityManager dineFacilityManager, AuthenticationManager authenticationManager, x xVar) {
        return new BookingReservationManagerImpl(profileManager, dineBookingManager, dineFacilityManager, authenticationManager, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingReservationManagerImpl m553get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get(), (DineBookingManager) this.dineBookingManagerProvider.get(), (DineFacilityManager) this.dineFacilityManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
