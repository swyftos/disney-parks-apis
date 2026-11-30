package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesPinsRepositoryFactory implements e<PinsRepository> {
    private final j<AvatarRemoteDataSource> avatarRemoteDataSourceProvider;
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final ResortCheckInModule module;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private ResortCheckInModule_ProvidesPinsRepositoryFactory(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2, j<AvatarRemoteDataSource> jVar3, j<ProfileUserInfoManager> jVar4) {
        this.module = resortCheckInModule;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar;
        this.checkInLocalDataSourceProvider = jVar2;
        this.avatarRemoteDataSourceProvider = jVar3;
        this.profileUserInfoManagerProvider = jVar4;
    }

    public static ResortCheckInModule_ProvidesPinsRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<CheckInStaticCopiesLocalDataSource> jVar, j<CheckInLocalDataSource> jVar2, j<AvatarRemoteDataSource> jVar3, j<ProfileUserInfoManager> jVar4) {
        return new ResortCheckInModule_ProvidesPinsRepositoryFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4);
    }

    public static PinsRepository providesPinsRepository(ResortCheckInModule resortCheckInModule, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, CheckInLocalDataSource checkInLocalDataSource, AvatarRemoteDataSource avatarRemoteDataSource, ProfileUserInfoManager profileUserInfoManager) {
        return (PinsRepository) i.e(resortCheckInModule.providesPinsRepository(checkInStaticCopiesLocalDataSource, checkInLocalDataSource, avatarRemoteDataSource, profileUserInfoManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinsRepository m142get() {
        return providesPinsRepository(this.module, (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (AvatarRemoteDataSource) this.avatarRemoteDataSourceProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get());
    }
}
