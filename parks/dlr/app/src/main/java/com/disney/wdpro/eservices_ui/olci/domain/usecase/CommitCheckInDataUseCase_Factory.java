package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CommitCheckInDataUseCase_Factory implements e<CommitCheckInDataUseCase> {
    private final j<GuestCheckInDetails.Builder> builderProvider;
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInRepository> checkInRepositoryProvider;
    private final j<ProfileEnvironment> environmentProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private CommitCheckInDataUseCase_Factory(j<CheckInRepository> jVar, j<ProfileUserInfoManager> jVar2, j<CheckInLocalDataSource> jVar3, j<ProfileEnvironment> jVar4, j<GuestCheckInDetails.Builder> jVar5) {
        this.checkInRepositoryProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.checkInLocalDataSourceProvider = jVar3;
        this.environmentProvider = jVar4;
        this.builderProvider = jVar5;
    }

    public static CommitCheckInDataUseCase_Factory create(j<CheckInRepository> jVar, j<ProfileUserInfoManager> jVar2, j<CheckInLocalDataSource> jVar3, j<ProfileEnvironment> jVar4, j<GuestCheckInDetails.Builder> jVar5) {
        return new CommitCheckInDataUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CommitCheckInDataUseCase newInstance(CheckInRepository checkInRepository, ProfileUserInfoManager profileUserInfoManager, CheckInLocalDataSource checkInLocalDataSource, ProfileEnvironment profileEnvironment, GuestCheckInDetails.Builder builder) {
        return new CommitCheckInDataUseCase(checkInRepository, profileUserInfoManager, checkInLocalDataSource, profileEnvironment, builder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommitCheckInDataUseCase m240get() {
        return newInstance((CheckInRepository) this.checkInRepositoryProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (ProfileEnvironment) this.environmentProvider.get(), (GuestCheckInDetails.Builder) this.builderProvider.get());
    }
}
