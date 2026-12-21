package com.go.disney.disneycruise.onboard.content.di;

import android.content.Intent;
import com.go.disney.disneycruise.onboard.content.data.ContentRepository;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseLandingMapper;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseBookingRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseDashboardRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseRepository;
import com.go.disney.disneycruise.onboard.content.data.repository.HowDoesItWorkRepository;
import com.go.disney.disneycruise.onboard.content.domain.DashboardUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.di.DclOnBoardConnectAtSeaComponent;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorComponent;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoComponent;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansComponent;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.di.DclOnBoardDestinationInfoComponent;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di.DclOnBoardDisneyPortMapComponent;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di.DclOnBoardGoingAshoreInfoComponent;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.di.DclOnBoardHelpCenterComponent;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.di.DclOnBoardPrivacyLegalComponent;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.di.DclOnBoardShipTipsComponent;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.di.DclOnBoardSpotlightComponent;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardContentModule.class})
@DclOnBoardContentScope
public interface DclOnBoardContentComponent {
    DclOnBoardConnectAtSeaComponent newDclOnBoardConnectAtSeaComponent();

    DclOnBoardDaySelectorComponent newDclOnBoardDaySelectorComponent();

    DclOnBoardDebarkationInfoComponent newDclOnBoardDebarkationInfoComponent();

    DclOnBoardDeckPlansComponent newDclOnBoardDeckPlansComponent();

    DclOnBoardDestinationInfoComponent newDclOnBoardDestinationInfoComponent();

    DclOnBoardDisneyPortMapComponent newDclOnBoardDisneyPortMapComponent();

    DclOnBoardGoingAshoreInfoComponent newDclOnBoardGoingAshoreInfoComponent();

    DclOnBoardHelpCenterComponent newDclOnBoardHelpCenterComponent();

    DclOnBoardPrivacyLegalComponent newDclOnBoardPrivacyLegalComponent();

    DclOnBoardShipTipsComponent newDclOnBoardShipTipsComponent();

    DclOnBoardSpotlightComponent newDclOnBoardSpotlightComponent();

    @Named(DclOnBoardContentModule.ABOUT_THIS_APP_NAMED)
    Intent provideAboutThisAppIntent();

    FutureCruiseBookingRepository provideBookingRepository();

    FutureCruiseBookingUseCasesImpl provideBookingUseCases();

    ContentDatabase provideContentDatabase();

    ContentMetricsAnalyticsHelper provideContentMetricsAnalyticsHelper();

    ContentRepository provideContentRepository();

    DashboardMapper provideDashBoardMapper();

    FutureCruiseDashboardRepository provideDashboardRepository();

    DashboardUseCasesImpl provideDashboardUseCases();

    FutureCruiseBookingMapper provideFutureCruiseBookingMapper();

    FutureCruiseContentDatabase provideFutureCruiseContentDatabase();

    FutureCruiseLandingMapper provideFutureCruiseLandingMapper();

    FutureCruiseLandingUseCasesImpl provideFutureCruiseLandingUseCases();

    FutureCruiseLocalDataSource provideFutureCruiseLocalDataSource();

    FutureCruiseRepository provideFutureCruiseRepository();

    HowDoesItWorkRepository provideHowDoesIrWorkRepository();

    HowDoesItWorkMapper provideHowDoesItWorkMapper();

    HowDoesItWorkUseCasesImpl provideHowDoesItWorkUseCases();

    PortImageDownloader providePortImageDownloader();

    SelectedVoyageDayDataSource provideSelectedVoyageDayDataSource();
}
