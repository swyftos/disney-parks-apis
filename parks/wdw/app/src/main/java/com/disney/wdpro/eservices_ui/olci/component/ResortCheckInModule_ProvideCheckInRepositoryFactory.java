package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.checkin.RoomCheckInRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.content.StaticContentRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.profile.ProfileRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.ValidateLobbyCheckInUseCase;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvideCheckInRepositoryFactory implements e<CheckInRepository> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CheckInLocalDataSource> checkInLocalDataSourceProvider;
    private final j<CheckInStaticCopiesLocalDataSource> checkInStaticCopiesLocalDataSourceProvider;
    private final j<Executor> executorsProvider;
    private final ResortCheckInModule module;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;
    private final j<ProfileRemoteDataSource> profileRemoteDataSourceProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<ResortManager> resortManagerProvider;
    private final j<RoomCheckInRemoteDataSource> roomCheckInRemoteDataSourceProvider;
    private final j<StaticContentLocalDataSource> staticContentLocalDataSourceProvider;
    private final j<StaticContentRemoteDataSource> staticContentRemoteDataSourceProvider;
    private final j<ValidateLobbyCheckInUseCase> validateLobbyCheckInUseCaseProvider;

    private ResortCheckInModule_ProvideCheckInRepositoryFactory(ResortCheckInModule resortCheckInModule, j<AccessManager> jVar, j<ResortManager> jVar2, j<RoomCheckInRemoteDataSource> jVar3, j<StaticContentRemoteDataSource> jVar4, j<ProfileRemoteDataSource> jVar5, j<CheckInLocalDataSource> jVar6, j<StaticContentLocalDataSource> jVar7, j<ProfileLocalDataSource> jVar8, j<CheckInStaticCopiesLocalDataSource> jVar9, j<ValidateLobbyCheckInUseCase> jVar10, j<v> jVar11, j<AuthenticationManager> jVar12, j<Executor> jVar13) {
        this.module = resortCheckInModule;
        this.accessManagerProvider = jVar;
        this.resortManagerProvider = jVar2;
        this.roomCheckInRemoteDataSourceProvider = jVar3;
        this.staticContentRemoteDataSourceProvider = jVar4;
        this.profileRemoteDataSourceProvider = jVar5;
        this.checkInLocalDataSourceProvider = jVar6;
        this.staticContentLocalDataSourceProvider = jVar7;
        this.profileLocalDataSourceProvider = jVar8;
        this.checkInStaticCopiesLocalDataSourceProvider = jVar9;
        this.validateLobbyCheckInUseCaseProvider = jVar10;
        this.reachabilityMonitorProvider = jVar11;
        this.authenticationManagerProvider = jVar12;
        this.executorsProvider = jVar13;
    }

    public static ResortCheckInModule_ProvideCheckInRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<AccessManager> jVar, j<ResortManager> jVar2, j<RoomCheckInRemoteDataSource> jVar3, j<StaticContentRemoteDataSource> jVar4, j<ProfileRemoteDataSource> jVar5, j<CheckInLocalDataSource> jVar6, j<StaticContentLocalDataSource> jVar7, j<ProfileLocalDataSource> jVar8, j<CheckInStaticCopiesLocalDataSource> jVar9, j<ValidateLobbyCheckInUseCase> jVar10, j<v> jVar11, j<AuthenticationManager> jVar12, j<Executor> jVar13) {
        return new ResortCheckInModule_ProvideCheckInRepositoryFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static CheckInRepository provideCheckInRepository(ResortCheckInModule resortCheckInModule, AccessManager accessManager, ResortManager resortManager, RoomCheckInRemoteDataSource roomCheckInRemoteDataSource, StaticContentRemoteDataSource staticContentRemoteDataSource, ProfileRemoteDataSource profileRemoteDataSource, CheckInLocalDataSource checkInLocalDataSource, StaticContentLocalDataSource staticContentLocalDataSource, ProfileLocalDataSource profileLocalDataSource, CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, ValidateLobbyCheckInUseCase validateLobbyCheckInUseCase, v vVar, AuthenticationManager authenticationManager, Executor executor) {
        return (CheckInRepository) i.e(resortCheckInModule.provideCheckInRepository(accessManager, resortManager, roomCheckInRemoteDataSource, staticContentRemoteDataSource, profileRemoteDataSource, checkInLocalDataSource, staticContentLocalDataSource, profileLocalDataSource, checkInStaticCopiesLocalDataSource, validateLobbyCheckInUseCase, vVar, authenticationManager, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInRepository m7get() {
        return provideCheckInRepository(this.module, (AccessManager) this.accessManagerProvider.get(), (ResortManager) this.resortManagerProvider.get(), (RoomCheckInRemoteDataSource) this.roomCheckInRemoteDataSourceProvider.get(), (StaticContentRemoteDataSource) this.staticContentRemoteDataSourceProvider.get(), (ProfileRemoteDataSource) this.profileRemoteDataSourceProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataSourceProvider.get(), (StaticContentLocalDataSource) this.staticContentLocalDataSourceProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (CheckInStaticCopiesLocalDataSource) this.checkInStaticCopiesLocalDataSourceProvider.get(), (ValidateLobbyCheckInUseCase) this.validateLobbyCheckInUseCaseProvider.get(), (v) this.reachabilityMonitorProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (Executor) this.executorsProvider.get());
    }
}
