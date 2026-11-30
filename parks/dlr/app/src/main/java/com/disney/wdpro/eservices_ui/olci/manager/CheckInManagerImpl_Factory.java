package com.disney.wdpro.eservices_ui.olci.manager;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckInManagerImpl_Factory implements e<CheckInManagerImpl> {
    private final j<Context> contextProvider;
    private final j<PaymentSessionApiClient> paymentSessionApiClientProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<RoomCheckInApiClient> roomCheckInApiClientProvider;

    private CheckInManagerImpl_Factory(j<RoomCheckInApiClient> jVar, j<PaymentSessionApiClient> jVar2, j<ProfileUserInfoManager> jVar3, j<Context> jVar4) {
        this.roomCheckInApiClientProvider = jVar;
        this.paymentSessionApiClientProvider = jVar2;
        this.profileUserInfoManagerProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static CheckInManagerImpl_Factory create(j<RoomCheckInApiClient> jVar, j<PaymentSessionApiClient> jVar2, j<ProfileUserInfoManager> jVar3, j<Context> jVar4) {
        return new CheckInManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CheckInManagerImpl newInstance(RoomCheckInApiClient roomCheckInApiClient, PaymentSessionApiClient paymentSessionApiClient, ProfileUserInfoManager profileUserInfoManager, Context context) {
        return new CheckInManagerImpl(roomCheckInApiClient, paymentSessionApiClient, profileUserInfoManager, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInManagerImpl m247get() {
        return newInstance((RoomCheckInApiClient) this.roomCheckInApiClientProvider.get(), (PaymentSessionApiClient) this.paymentSessionApiClientProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (Context) this.contextProvider.get());
    }
}
