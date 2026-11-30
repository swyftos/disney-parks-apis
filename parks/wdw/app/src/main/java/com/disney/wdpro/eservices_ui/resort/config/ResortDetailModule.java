package com.disney.wdpro.eservices_ui.resort.config;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.r1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.k0;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository;
import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepositoryImpl;
import com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepository;
import com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepositoryImpl;
import com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClient;
import com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
import com.disney.wdpro.eservices_ui.commons.utils.CheckoutAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Executors;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningPlanNewRelicUtils;
import com.disney.wdpro.eservices_ui.folio.utils.FolioNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManagerImpl;
import com.disney.wdpro.eservices_ui.resort.business.DTRApiClient;
import com.disney.wdpro.eservices_ui.resort.business.DTRApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.configuration.CountdownConfiguration;
import com.disney.wdpro.eservices_ui.resort.couchbase.repository.ConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.data.CountdownRepository;
import com.disney.wdpro.eservices_ui.resort.data.impl.CountdownRepositoryImpl;
import com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase;
import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel;
import com.disney.wdpro.eservices_ui.resort.domain.GetCountdownModel;
import com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs;
import com.disney.wdpro.eservices_ui.resort.domain.PdfController;
import com.disney.wdpro.eservices_ui.resort.domain.PdfControllerImpl;
import com.disney.wdpro.eservices_ui.resort.facility.FacilitiesListViewModel;
import com.disney.wdpro.eservices_ui.resort.pdf.PdfMapViewModel;
import com.disney.wdpro.eservices_ui.resort.pdf.PdfRenderActivity;
import com.disney.wdpro.eservices_ui.resort.player.DTRFullScreenPlayerActivity;
import com.disney.wdpro.eservices_ui.resort.player.DTRFullScreenPlayerViewModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.local.SelfEncodeConfiguration;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.MagicBandApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodeApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingApiClientImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingConfigurationRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.ui.activities.LearnMoreActivity;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.CheckInCheckOutAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ReservationInfoAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortAddressAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortCTADelegateAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortOlciAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.RoomInfoAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.TravelPartyAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ViewMyPlansAdapter;
import com.disney.wdpro.eservices_ui.resort.utils.CountdownAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.DelayedCommand;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManager;
import com.disney.wdpro.eservices_ui.resort.utils.ResortFacilitiesUIManagerImpl;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManagerImpl;
import com.disney.wdpro.eservices_ui.resort.utils.SystemClock;
import com.disney.wdpro.eservices_ui.resort.utils.SystemClockImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class ResortDetailModule {
    com.disney.wdpro.commons.adapter.c provideCheckInCheckOutTimesAdapters(CheckInCheckOutAdapter checkInCheckOutAdapter) {
        return checkInCheckOutAdapter;
    }

    com.disney.wdpro.commons.adapter.c provideCheckOutAdapter(CheckoutDelegateAdapter checkoutDelegateAdapter) {
        return checkoutDelegateAdapter;
    }

    CheckoutApiClient provideCheckoutApiClient(ProxyFactory proxyFactory, CheckoutApiClientImpl checkoutApiClientImpl) {
        return (CheckoutApiClient) proxyFactory.createProxy(checkoutApiClientImpl);
    }

    @Singleton
    CheckoutRepository provideCheckoutRepository(ProxyFactory proxyFactory, CheckoutRepositoryImpl checkoutRepositoryImpl) {
        return (CheckoutRepository) proxyFactory.createProxy(checkoutRepositoryImpl);
    }

    @Named("view_models")
    r1 provideCheckoutViewModel(CheckoutRepository checkoutRepository, AccessManager accessManager, CheckoutAnalyticsUtils checkoutAnalyticsUtils, CommonNewRelicUtils commonNewRelicUtils) {
        return new CheckoutViewModel(checkoutRepository, accessManager, checkoutAnalyticsUtils, commonNewRelicUtils);
    }

    CountdownRepository provideCountdownRepository(Executor executor, CountdownConfiguration countdownConfiguration, ConfigurationRepository configurationRepository, CommonNewRelicUtils commonNewRelicUtils) {
        return new CountdownRepositoryImpl(executor, countdownConfiguration, configurationRepository, commonNewRelicUtils);
    }

    com.disney.wdpro.commons.adapter.c provideCtaAdapters(ResortCTADelegateAdapter resortCTADelegateAdapter) {
        return resortCTADelegateAdapter;
    }

    DTRApiClient provideDTRApiClient(ProxyFactory proxyFactory, DTRApiClientImpl dTRApiClientImpl) {
        return (DTRApiClient) proxyFactory.createProxy(dTRApiClientImpl);
    }

    @Named("view_models")
    r1 provideDTRFullScreenPlayerViewModel() {
        return new DTRFullScreenPlayerViewModel();
    }

    @Singleton
    DelayedCommand.Factory provideDelayedCommandFactory() {
        return new DelayedCommand.Factory();
    }

    com.disney.wdpro.commons.adapter.c provideDirecToRoomAdapter(DirectToRoomAdapter directToRoomAdapter) {
        return directToRoomAdapter;
    }

    Executor provideExecutor() {
        return new Executors();
    }

    @Named("view_models")
    r1 provideFacilitiesListViewModel(ResortFacilitiesUIManager resortFacilitiesUIManager, ResortAnalyticsUtils resortAnalyticsUtils) {
        return new FacilitiesListViewModel(resortFacilitiesUIManager, resortAnalyticsUtils);
    }

    @Singleton
    FriendsRepository provideFriendsRepository(ProxyFactory proxyFactory, FriendsRepositoryImpl friendsRepositoryImpl) {
        return (FriendsRepository) proxyFactory.createProxy(friendsRepositoryImpl);
    }

    @Singleton
    MagicBandApiClient provideMagicBandApiClient(ProxyFactory proxyFactory, MagicBandApiClientImpl magicBandApiClientImpl) {
        return (MagicBandApiClient) proxyFactory.createProxy(magicBandApiClientImpl);
    }

    MagicBandInfoUseCase provideMagicBandInfoUseCase(Executor executor, MagicBandApiClient magicBandApiClient) {
        return new MagicBandInfoUseCase(executor, magicBandApiClient);
    }

    @Singleton
    OlciStaticContentManager provideOlciStaticManagerManager(ProxyFactory proxyFactory, OlciStaticContentManagerImpl olciStaticContentManagerImpl) {
        return (OlciStaticContentManager) proxyFactory.createProxy(olciStaticContentManagerImpl);
    }

    @Named("view_models")
    r1 providePdfMapViewModel(PdfController pdfController, CommonsManager commonsManager) {
        return new PdfMapViewModel(pdfController, commonsManager);
    }

    PdfController providePdfViewer(Context context, Executor executor) {
        return new PdfControllerImpl(context, executor);
    }

    com.disney.wdpro.commons.adapter.c provideReservationInfoAdapters(ReservationInfoAdapter reservationInfoAdapter) {
        return reservationInfoAdapter;
    }

    com.disney.wdpro.commons.adapter.c provideReservationOlciAdapters(ResortOlciAdapter resortOlciAdapter) {
        return resortOlciAdapter;
    }

    com.disney.wdpro.commons.adapter.c provideReservationRoomNumberAdapters(ResortRoomNumberAdapter resortRoomNumberAdapter) {
        return resortRoomNumberAdapter;
    }

    com.disney.wdpro.commons.adapter.c provideResortAddressAdapters(ResortAddressAdapter resortAddressAdapter) {
        return resortAddressAdapter;
    }

    ResortCardsApiClient provideResortCardsApiClient(ProxyFactory proxyFactory, ResortCardsApiClientImpl resortCardsApiClientImpl) {
        return (ResortCardsApiClient) proxyFactory.createProxy(resortCardsApiClientImpl);
    }

    @Named("view_models")
    r1 provideResortDetailViewModel(ResortUIManager resortUIManager, ResortManager resortManager, ResortAnalyticsUtils resortAnalyticsUtils, v vVar, ResortKeyManager resortKeyManager, PreferencesUtils preferencesUtils, GetCountdownModel getCountdownModel, CommonNewRelicUtils commonNewRelicUtils, FolioNewRelicUtils folioNewRelicUtils, CountdownAnalyticsUtils countdownAnalyticsUtils, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, DiningPlanNewRelicUtils diningPlanNewRelicUtils, CommonsManager commonsManager, SelfEncodingRepository selfEncodingRepository, DateTimeUtils dateTimeUtils, AccessManager accessManager, GetResortAvailableTabs getResortAvailableTabs) {
        return new ResortDetailViewModel(resortUIManager, resortManager, resortAnalyticsUtils, vVar, resortKeyManager, preferencesUtils, getCountdownModel, commonNewRelicUtils, folioNewRelicUtils, countdownAnalyticsUtils, selfEncodeAnalyticsUtils, diningPlanNewRelicUtils, commonsManager, selfEncodingRepository, dateTimeUtils, accessManager, getResortAvailableTabs);
    }

    @Singleton
    ResortFacilitiesUIManager provideResortFacilitiesUIManager(ProxyFactory proxyFactory, ResortFacilitiesUIManagerImpl resortFacilitiesUIManagerImpl) {
        return (ResortFacilitiesUIManager) proxyFactory.createProxy(resortFacilitiesUIManagerImpl);
    }

    @Singleton
    ResortStaticContentRepository provideResortStaticContentRepository(ProxyFactory proxyFactory, ResortStaticContentRepositoryImpl resortStaticContentRepositoryImpl) {
        return (ResortStaticContentRepository) proxyFactory.createProxy(resortStaticContentRepositoryImpl);
    }

    @Singleton
    c0 provideResortUILinks(final Context context) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(k0.OPEN_PDF.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.config.a
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(PdfRenderActivity.createIntentToOpenPDF(context, (Uri) obj)).m();
            }
        });
        bVar.register(k0.LEARN_MORE.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.config.b
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(LearnMoreActivity.createIntentToOpenLearnMoreLink(context, (Uri) obj)).m();
            }
        });
        bVar.register(k0.OPEN_VIDEO.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.config.c
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(DTRFullScreenPlayerActivity.createIntentForVideoURL(context, (Uri) obj)).m();
            }
        });
        bVar.register(k0.FOLIO.getLink(), new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.config.d
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(ResortReservationDetailsActivity.createIntentForFolio(context, (Uri) obj)).m();
            }
        });
        return bVar;
    }

    @Singleton
    ResortUIManager provideResortUIManager(ProxyFactory proxyFactory, ResortUIManagerImpl resortUIManagerImpl) {
        return (ResortUIManager) proxyFactory.createProxy(resortUIManagerImpl);
    }

    RoomDetailsApiClient provideRoomDetailsApiClient(ProxyFactory proxyFactory, RoomDetailsApiClientImpl roomDetailsApiClientImpl) {
        return (RoomDetailsApiClient) proxyFactory.createProxy(roomDetailsApiClientImpl);
    }

    com.disney.wdpro.commons.adapter.c provideRoomInfoAdapters(RoomInfoAdapter roomInfoAdapter) {
        return roomInfoAdapter;
    }

    @Singleton
    SelfEncodeApiClient provideSelfEncodeApiClient(ProxyFactory proxyFactory, SelfEncodeApiClientImpl selfEncodeApiClientImpl) {
        return (SelfEncodeApiClient) proxyFactory.createProxy(selfEncodeApiClientImpl);
    }

    com.disney.wdpro.commons.adapter.c provideSelfEncodeBannerAdapter(ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter) {
        return resortSelfEncodeBannerAdapter;
    }

    @Named("view_models")
    r1 provideSelfEncodeViewModel(w70.a aVar, SelfEncodingRepository selfEncodingRepository, MagicBandInfoUseCase magicBandInfoUseCase, v vVar, ResortUIManager resortUIManager, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, CommonPreferencesUtils commonPreferencesUtils, AccessManager accessManager, SelfEncodeNewRelicUtils selfEncodeNewRelicUtils) {
        return new SelfEncodeViewModel(aVar, selfEncodingRepository, magicBandInfoUseCase, vVar, resortUIManager, selfEncodeAnalyticsUtils, commonPreferencesUtils, accessManager, selfEncodeNewRelicUtils);
    }

    @Singleton
    SelfEncodingApiClient provideSelfEncodingApiClient(ProxyFactory proxyFactory, SelfEncodingApiClientImpl selfEncodingApiClientImpl) {
        return (SelfEncodingApiClient) proxyFactory.createProxy(selfEncodingApiClientImpl);
    }

    @Singleton
    SelfEncodingRepository provideSelfEncodingRepository(ProxyFactory proxyFactory, SelfEncodingRepositoryImpl selfEncodingRepositoryImpl) {
        return (SelfEncodingRepository) proxyFactory.createProxy(selfEncodingRepositoryImpl);
    }

    SelfEncodingRepositoryImpl provideSelfEncodingRepositoryImp(AuthenticationManager authenticationManager, Executor executor, SelfEncodeConfiguration selfEncodeConfiguration, SelfEncodingConfigurationRepository selfEncodingConfigurationRepository, SelfEncodeApiClient selfEncodeApiClient, DateTimeUtils dateTimeUtils, CommonPreferencesUtils commonPreferencesUtils, SelfEncodingApiClient selfEncodingApiClient) {
        return new SelfEncodingRepositoryImpl(authenticationManager, executor, selfEncodeConfiguration, selfEncodingConfigurationRepository, selfEncodeApiClient, dateTimeUtils, commonPreferencesUtils, selfEncodingApiClient);
    }

    @Singleton
    SystemClock provideSystemClock() {
        return new SystemClockImpl();
    }

    com.disney.wdpro.commons.adapter.c provideTravelPartyAdapters(TravelPartyAdapter travelPartyAdapter) {
        return travelPartyAdapter;
    }

    com.disney.wdpro.commons.adapter.c provideViewAllAdapter(ViewMyPlansAdapter viewMyPlansAdapter) {
        return viewMyPlansAdapter;
    }

    GetCountdownModel providesCountdownModel(CountdownRepository countdownRepository) {
        return new GetCountdownModel(countdownRepository);
    }

    GetResortAvailableTabs providesGetResortAvailableTabs(ResortFacilitiesUIManager resortFacilitiesUIManager) {
        return new GetResortAvailableTabs(resortFacilitiesUIManager);
    }
}
