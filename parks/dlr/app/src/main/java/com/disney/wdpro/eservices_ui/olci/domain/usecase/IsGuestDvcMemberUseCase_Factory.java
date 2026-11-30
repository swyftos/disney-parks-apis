package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class IsGuestDvcMemberUseCase_Factory implements e<IsGuestDvcMemberUseCase> {
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;

    private IsGuestDvcMemberUseCase_Factory(j<ProfileUserInfoManager> jVar, j<ReservationRetriever> jVar2) {
        this.profileUserInfoManagerProvider = jVar;
        this.reservationRetrieverProvider = jVar2;
    }

    public static IsGuestDvcMemberUseCase_Factory create(j<ProfileUserInfoManager> jVar, j<ReservationRetriever> jVar2) {
        return new IsGuestDvcMemberUseCase_Factory(jVar, jVar2);
    }

    public static IsGuestDvcMemberUseCase newInstance(ProfileUserInfoManager profileUserInfoManager, ReservationRetriever reservationRetriever) {
        return new IsGuestDvcMemberUseCase(profileUserInfoManager, reservationRetriever);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IsGuestDvcMemberUseCase m244get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (ReservationRetriever) this.reservationRetrieverProvider.get());
    }
}
