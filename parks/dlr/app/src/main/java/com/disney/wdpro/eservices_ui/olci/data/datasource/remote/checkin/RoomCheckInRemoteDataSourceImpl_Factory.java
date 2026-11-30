package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomCheckInRemoteDataSourceImpl_Factory implements e<RoomCheckInRemoteDataSourceImpl> {
    private final j<Executor> executorProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<RoomCheckInApiClient> roomCheckInApiClientProvider;

    private RoomCheckInRemoteDataSourceImpl_Factory(j<RoomCheckInApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        this.roomCheckInApiClientProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.executorProvider = jVar3;
    }

    public static RoomCheckInRemoteDataSourceImpl_Factory create(j<RoomCheckInApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        return new RoomCheckInRemoteDataSourceImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RoomCheckInRemoteDataSourceImpl newInstance(RoomCheckInApiClient roomCheckInApiClient, ProfileUserInfoManager profileUserInfoManager, Executor executor) {
        return new RoomCheckInRemoteDataSourceImpl(roomCheckInApiClient, profileUserInfoManager, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomCheckInRemoteDataSourceImpl m153get() {
        return newInstance((RoomCheckInApiClient) this.roomCheckInApiClientProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (Executor) this.executorProvider.get());
    }
}
