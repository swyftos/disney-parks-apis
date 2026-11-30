package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideRoomCheckInRemoteDataSourceFactory implements e<RoomCheckInRemoteDataSource> {
    private final j<Executor> executorsProvider;
    private final ResortCheckInModule module;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<RoomCheckInApiClient> roomCheckInApiClientProvider;

    private ResortCheckInModule_ProvideRoomCheckInRemoteDataSourceFactory(ResortCheckInModule resortCheckInModule, j<RoomCheckInApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        this.module = resortCheckInModule;
        this.roomCheckInApiClientProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.executorsProvider = jVar3;
    }

    public static ResortCheckInModule_ProvideRoomCheckInRemoteDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<RoomCheckInApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        return new ResortCheckInModule_ProvideRoomCheckInRemoteDataSourceFactory(resortCheckInModule, jVar, jVar2, jVar3);
    }

    public static RoomCheckInRemoteDataSource provideRoomCheckInRemoteDataSource(ResortCheckInModule resortCheckInModule, RoomCheckInApiClient roomCheckInApiClient, ProfileUserInfoManager profileUserInfoManager, Executor executor) {
        return (RoomCheckInRemoteDataSource) i.e(resortCheckInModule.provideRoomCheckInRemoteDataSource(roomCheckInApiClient, profileUserInfoManager, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomCheckInRemoteDataSource m129get() {
        return provideRoomCheckInRemoteDataSource(this.module, (RoomCheckInApiClient) this.roomCheckInApiClientProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (Executor) this.executorsProvider.get());
    }
}
