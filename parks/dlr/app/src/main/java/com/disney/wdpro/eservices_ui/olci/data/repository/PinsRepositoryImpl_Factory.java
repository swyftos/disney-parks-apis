package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PinsRepositoryImpl_Factory implements e<PinsRepositoryImpl> {
    private final j<AvatarRemoteDataSource> avatarRemoteDataSourceProvider;
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private PinsRepositoryImpl_Factory(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2, j<AvatarRemoteDataSource> jVar3, j<ProfileUserInfoManager> jVar4) {
        this.checkInLocalDataSourceProvider = jVar;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar2;
        this.avatarRemoteDataSourceProvider = jVar3;
        this.profileUserInfoManagerProvider = jVar4;
    }

    public static PinsRepositoryImpl_Factory create(j<CheckInLocalDataSource> jVar, j<CheckInStaticCopiesLocalDataSource> jVar2, j<AvatarRemoteDataSource> jVar3, j<ProfileUserInfoManager> jVar4) {
        return new PinsRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static PinsRepositoryImpl newInstance(CheckInLocalDataSource checkInLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, AvatarRemoteDataSource avatarRemoteDataSource, ProfileUserInfoManager profileUserInfoManager) {
        return new PinsRepositoryImpl(checkInLocalDataSource, checkInStaticCopiesLocalDataSource, avatarRemoteDataSource, profileUserInfoManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinsRepositoryImpl m181get() {
        return newInstance((CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (AvatarRemoteDataSource) this.avatarRemoteDataSourceProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get());
    }
}
