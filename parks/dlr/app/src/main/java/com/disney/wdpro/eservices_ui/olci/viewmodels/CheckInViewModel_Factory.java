package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CheckInRepository;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.CommitCheckInDataUseCase;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.GetOlciCopiesUseCase;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckInViewModel_Factory implements e<CheckInViewModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<CheckInRepository> checkInRepositoryProvider;
    private final j<CommitCheckInDataUseCase> commitCheckInDataUseCaseProvider;
    private final j<GetOlciCopiesUseCase> getOlciCopiesUseCaseProvider;
    private final j<OlciNewRelicUtils> olciNewRelicUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private CheckInViewModel_Factory(j<CheckInRepository> jVar, j<OlciNewRelicUtils> jVar2, j<ProfileUserInfoManager> jVar3, j<CommitCheckInDataUseCase> jVar4, j<GetOlciCopiesUseCase> jVar5, j<OlciAnalyticsUtils> jVar6) {
        this.checkInRepositoryProvider = jVar;
        this.olciNewRelicUtilsProvider = jVar2;
        this.profileUserInfoManagerProvider = jVar3;
        this.commitCheckInDataUseCaseProvider = jVar4;
        this.getOlciCopiesUseCaseProvider = jVar5;
        this.analyticsUtilsProvider = jVar6;
    }

    public static CheckInViewModel_Factory create(j<CheckInRepository> jVar, j<OlciNewRelicUtils> jVar2, j<ProfileUserInfoManager> jVar3, j<CommitCheckInDataUseCase> jVar4, j<GetOlciCopiesUseCase> jVar5, j<OlciAnalyticsUtils> jVar6) {
        return new CheckInViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static CheckInViewModel newInstance(CheckInRepository checkInRepository, OlciNewRelicUtils olciNewRelicUtils, ProfileUserInfoManager profileUserInfoManager, CommitCheckInDataUseCase commitCheckInDataUseCase, GetOlciCopiesUseCase getOlciCopiesUseCase, OlciAnalyticsUtils olciAnalyticsUtils) {
        return new CheckInViewModel(checkInRepository, olciNewRelicUtils, profileUserInfoManager, commitCheckInDataUseCase, getOlciCopiesUseCase, olciAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInViewModel m368get() {
        return newInstance((CheckInRepository) this.checkInRepositoryProvider.get(), (OlciNewRelicUtils) this.olciNewRelicUtilsProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (CommitCheckInDataUseCase) this.commitCheckInDataUseCaseProvider.get(), (GetOlciCopiesUseCase) this.getOlciCopiesUseCaseProvider.get(), (OlciAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
