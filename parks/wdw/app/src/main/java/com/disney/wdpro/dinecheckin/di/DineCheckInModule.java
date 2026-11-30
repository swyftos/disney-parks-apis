package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor;
import com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl;
import com.disney.wdpro.dinecheckin.common.DefaultDispatcherProvider;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.config.DineCheckInLiveConfigurations;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProviderImpl;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapperImpl;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorderImpl;
import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorderImpl;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProviderImpl;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManagerImpl;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManagerImpl;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManagerImpl;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManagerImpl;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClientImpl;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilder;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInUrlBuilderImpl;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClientImpl;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilder;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilderImpl;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.LoadItineraryItemsInteractor;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#JG\u00103\u001a\u0002022\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b3\u00104J\u001f\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u0005\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010BJ'\u0010J\u001a\u00020I2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u0005\u001a\u00020LH\u0007¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u0005\u001a\u00020PH\u0007¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020U2\u0006\u0010\u0005\u001a\u00020TH\u0007¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lcom/disney/wdpro/dinecheckin/di/DineCheckInModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManagerImpl;", "impl", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "providesCheckInApiManager", "(Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManagerImpl;)Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClientImpl;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "providesCheckInApiClient", "(Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClientImpl;)Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "providesDiningReservationWalkUpManager", "(Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManagerImpl;)Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "providesDineWalkUpListDataStorageManager", "(Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManagerImpl;)Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "providesDispatcherProvider", "()Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilderImpl;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;", "provideCheckInUrlBuilder", "(Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilderImpl;)Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClientImpl;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClient;", "provideWalkUpApiClient", "(Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClientImpl;)Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClient;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilderImpl;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;", "provideWalkUpUrlBuilder", "(Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilderImpl;)Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityUIManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/itinerary/ItineraryApiClient;", "itineraryApiClient", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/LoadItineraryItemsInteractor;", "loadItineraryItemsInteractor", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "provideDineReservationDataProvider", "(Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/service/business/itinerary/ItineraryApiClient;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/domain/interactor/LoadItineraryItemsInteractor;)Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManagerImpl;", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "provideDiningReservationManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManagerImpl;)Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;", "provideDiningReservationEventRecorder", "(Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorderImpl;)Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractorImpl;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;", "provideDineReservationCheckInInteractor", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractorImpl;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "dineCheckInRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInLiveConfigurations;", "provideDineCheckLiveConfigurationsProvider", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;)Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInLiveConfigurations;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapperImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "provideEventRecordersResourceWrapper", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapperImpl;)Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProviderImpl;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "provideDineCheckInCopyProvider", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProviderImpl;)Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "provideGeolocationEventRecorder", "(Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorderImpl;)Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "provideCheckInSession", "()Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final CheckInSession provideCheckInSession() {
        return new CheckInSession(null, null, null, null, null, null, null, null, null, 0L, null, 0L, null, 8191, null);
    }

    @Singleton
    @NotNull
    public final CheckInUrlBuilder provideCheckInUrlBuilder(@NotNull CheckInUrlBuilderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DineCheckInCopyProvider provideDineCheckInCopyProvider(@NotNull DineCheckInCopyProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DineCheckInLiveConfigurations provideDineCheckLiveConfigurationsProvider(@NotNull DineCheckInCopyRepository dineCheckInRepository, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull DineCheckInConfiguration dineCheckInConfiguration) {
        Intrinsics.checkNotNullParameter(dineCheckInRepository, "dineCheckInRepository");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        return new DineCheckInLiveConfigurations(dineCheckInRepository, appVersionUtils, dineCheckInConfiguration);
    }

    @Singleton
    @NotNull
    public final DineReservationCheckInInteractor provideDineReservationCheckInInteractor(@NotNull DineReservationCheckInInteractorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DineReservationDataProvider provideDineReservationDataProvider(@NotNull p facilityUIManager, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull DestinationCode destinationCode, @NotNull ItineraryApiClient itineraryApiClient, @NotNull x time, @NotNull LoadItineraryItemsInteractor loadItineraryItemsInteractor) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(itineraryApiClient, "itineraryApiClient");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(loadItineraryItemsInteractor, "loadItineraryItemsInteractor");
        return new DineReservationDataProviderImpl(facilityUIManager, profileManager, authenticationManager, destinationCode, itineraryApiClient, time, loadItineraryItemsInteractor);
    }

    @Singleton
    @NotNull
    public final DineCheckInReservationDetailsEventRecorder provideDiningReservationEventRecorder(@NotNull DineCheckInReservationDetailsEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DiningReservationManager provideDiningReservationManager(@NotNull ProxyFactory proxyFactory, @NotNull DiningReservationManagerImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DineCheckInEventRecorderResourceWrapper provideEventRecordersResourceWrapper(@NotNull DineCheckInEventRecorderResourceWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DineCheckInGeolocationEventRecorder provideGeolocationEventRecorder(@NotNull DineCheckInGeolocationEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final WalkUpApiClient provideWalkUpApiClient(@NotNull WalkUpApiClientImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final WalkUpUrlBuilder provideWalkUpUrlBuilder(@NotNull WalkUpUrlBuilderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final CheckInApiClient providesCheckInApiClient(@NotNull CheckInApiClientImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final CheckInApiManager providesCheckInApiManager(@NotNull CheckInApiManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DineWalkUpListDataStorageManager providesDineWalkUpListDataStorageManager(@NotNull DineWalkUpListDataStorageManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DiningReservationWalkUpManager providesDiningReservationWalkUpManager(@NotNull DiningReservationWalkUpManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final DispatcherProvider providesDispatcherProvider() {
        return new DefaultDispatcherProvider();
    }
}
