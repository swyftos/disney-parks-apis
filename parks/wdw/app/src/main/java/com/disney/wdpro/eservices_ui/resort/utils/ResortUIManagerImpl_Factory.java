package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.olci.utils.ResortCacheUtils;
import com.disney.wdpro.eservices_ui.resort.business.DTRApiClient;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortUIManagerImpl_Factory implements e<ResortUIManagerImpl> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<DTRApiClient> dtrApiClientProvider;
    private final j<Executor> executorProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ReservationRetriever> reservationRetrieverProvider;
    private final j<ResortCacheUtils> resortCacheUtilsProvider;
    private final j<ResortConfigurationChecker> resortConfigurationCheckerProvider;
    private final j<UpdateItineraryItemInteractor> updateItineraryItemInteractorProvider;

    private ResortUIManagerImpl_Factory(j<ReservationRetriever> jVar, j<m> jVar2, j<com.disney.wdpro.facilityui.manager.m> jVar3, j<AvatarApiClient> jVar4, j<ProfileUserInfoManager> jVar5, j<DTRApiClient> jVar6, j<AccessManager> jVar7, j<DateTimeUtils> jVar8, j<ResortConfigurationChecker> jVar9, j<UpdateItineraryItemInteractor> jVar10, j<ResortCacheUtils> jVar11, j<Executor> jVar12) {
        this.reservationRetrieverProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.facilityTypeContainerProvider = jVar3;
        this.avatarApiClientProvider = jVar4;
        this.profileUserInfoManagerProvider = jVar5;
        this.dtrApiClientProvider = jVar6;
        this.accessManagerProvider = jVar7;
        this.dateTimeUtilsProvider = jVar8;
        this.resortConfigurationCheckerProvider = jVar9;
        this.updateItineraryItemInteractorProvider = jVar10;
        this.resortCacheUtilsProvider = jVar11;
        this.executorProvider = jVar12;
    }

    public static ResortUIManagerImpl_Factory create(j<ReservationRetriever> jVar, j<m> jVar2, j<com.disney.wdpro.facilityui.manager.m> jVar3, j<AvatarApiClient> jVar4, j<ProfileUserInfoManager> jVar5, j<DTRApiClient> jVar6, j<AccessManager> jVar7, j<DateTimeUtils> jVar8, j<ResortConfigurationChecker> jVar9, j<UpdateItineraryItemInteractor> jVar10, j<ResortCacheUtils> jVar11, j<Executor> jVar12) {
        return new ResortUIManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static ResortUIManagerImpl newInstance(ReservationRetriever reservationRetriever, m mVar, com.disney.wdpro.facilityui.manager.m mVar2, AvatarApiClient avatarApiClient, ProfileUserInfoManager profileUserInfoManager, DTRApiClient dTRApiClient, AccessManager accessManager, DateTimeUtils dateTimeUtils, ResortConfigurationChecker resortConfigurationChecker, UpdateItineraryItemInteractor updateItineraryItemInteractor, ResortCacheUtils resortCacheUtils, Executor executor) {
        return new ResortUIManagerImpl(reservationRetriever, mVar, mVar2, avatarApiClient, profileUserInfoManager, dTRApiClient, accessManager, dateTimeUtils, resortConfigurationChecker, updateItineraryItemInteractor, resortCacheUtils, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortUIManagerImpl m335get() {
        return newInstance((ReservationRetriever) this.reservationRetrieverProvider.get(), (m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (DTRApiClient) this.dtrApiClientProvider.get(), (AccessManager) this.accessManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ResortConfigurationChecker) this.resortConfigurationCheckerProvider.get(), (UpdateItineraryItemInteractor) this.updateItineraryItemInteractorProvider.get(), (ResortCacheUtils) this.resortCacheUtilsProvider.get(), (Executor) this.executorProvider.get());
    }
}
