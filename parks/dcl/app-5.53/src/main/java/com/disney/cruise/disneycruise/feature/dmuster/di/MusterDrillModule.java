package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingViewModelFactory;
import com.disney.cruise.disneycruise.feature.dmuster.checkin.MusterCheckInAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.checkin.MusterCheckInViewModelFactory;
import com.disney.cruise.disneycruise.feature.dmuster.learnmore.MusterLearnMoreViewModelFactory;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapViewModelFactory;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.scansign.ScanSignViewModelFactory;
import com.disney.cruise.disneycruise.feature.dmuster.walkingdirections.WalkingDirectionsNewRelicHandler;
import com.disney.cruise.disneycruise.feature.dmuster.walkingdirections.WalkingDirectionsViewModelFactory;
import com.disney.cruise.disneycruise.manager.MusterDrillFlowDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillLandingDeleteData;
import com.disney.cruise.disneycruise.manager.MusterDrillLandingPageDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillLearnMoreDataProvider;
import com.disney.cruise.disneycruise.manager.MusterDrillScanSignDataProvider;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fH\u0007J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J(\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#2\u0006\u0010\b\u001a\u00020\tH\u0007J(\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010*\u001a\u00020\u0003H\u0007J\b\u0010+\u001a\u00020\u0005H\u0007J\b\u0010,\u001a\u00020\u0007H\u0007J\b\u0010-\u001a\u00020\tH\u0007J\u0010\u0010.\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/di/MusterDrillModule;", "", "musterDrillManager", "Lcom/go/disney/disneycruise/onboard/data/muster/MusterDrillManager;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "appFlowControlPreferences", "Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/muster/MusterDrillManager;Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;)V", "provideMusterLandingViewModelFactory", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModelFactory;", "landingAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "musterLandingNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "musterDrillRepository", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "provideMusterMapViewModelFactory", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewModelFactory;", "musterMapNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "provideMusterLearnMoreViewModelFactory", "Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreViewModelFactory;", "learnMoreAnalytics", "provideWalkingDirectionsViewModelFactory", "Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsViewModelFactory;", "walkingDirectionsNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "provideScanSignViewModelFactory", "Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignViewModelFactory;", "scanSignAnalytics", "scanSignNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/scansign/ScanSignNewRelicHandler;", "provideMusterCheckInViewModelFactory", "Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInViewModelFactory;", "musterCheckInAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInAnalytics;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "provideMusterDrillManager", "provideOnBoardDclRouter", "provideResourceProvider", "provideAppFlowControlPreferences", "provideMusterDrillRepository", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class MusterDrillModule {
    private final AppFlowControlPreferences appFlowControlPreferences;
    private final MusterDrillManager musterDrillManager;
    private final OnBoardDclRouter onBoardDclRouter;
    private final ResourceProvider resourceProvider;

    public MusterDrillModule(MusterDrillManager musterDrillManager, OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, AppFlowControlPreferences appFlowControlPreferences) {
        Intrinsics.checkNotNullParameter(musterDrillManager, "musterDrillManager");
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "onBoardDclRouter");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(appFlowControlPreferences, "appFlowControlPreferences");
        this.musterDrillManager = musterDrillManager;
        this.onBoardDclRouter = onBoardDclRouter;
        this.resourceProvider = resourceProvider;
        this.appFlowControlPreferences = appFlowControlPreferences;
    }

    @Provides
    public final MusterLandingViewModelFactory provideMusterLandingViewModelFactory(MusterDrillAnalytics landingAnalytics, MusterLandingNewRelicHandler musterLandingNewRelicHandler, ResourceProvider resourceProvider, MusterDrillRepository musterDrillRepository) {
        Intrinsics.checkNotNullParameter(landingAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(musterLandingNewRelicHandler, "musterLandingNewRelicHandler");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        return new MusterLandingViewModelFactory(landingAnalytics, musterLandingNewRelicHandler, resourceProvider, musterDrillRepository);
    }

    @Provides
    public final MusterMapViewModelFactory provideMusterMapViewModelFactory(MusterDrillAnalytics landingAnalytics, MusterMapNewRelicHandler musterMapNewRelicHandler, MusterDrillRepository musterDrillRepository) {
        Intrinsics.checkNotNullParameter(landingAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(musterMapNewRelicHandler, "musterMapNewRelicHandler");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        return new MusterMapViewModelFactory(landingAnalytics, musterMapNewRelicHandler, musterDrillRepository);
    }

    @Provides
    public final MusterLearnMoreViewModelFactory provideMusterLearnMoreViewModelFactory(MusterDrillAnalytics learnMoreAnalytics) {
        Intrinsics.checkNotNullParameter(learnMoreAnalytics, "learnMoreAnalytics");
        return new MusterLearnMoreViewModelFactory(learnMoreAnalytics);
    }

    @Provides
    public final WalkingDirectionsViewModelFactory provideWalkingDirectionsViewModelFactory(MusterDrillAnalytics landingAnalytics, WalkingDirectionsNewRelicHandler walkingDirectionsNewRelicHandler) {
        Intrinsics.checkNotNullParameter(landingAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(walkingDirectionsNewRelicHandler, "walkingDirectionsNewRelicHandler");
        return new WalkingDirectionsViewModelFactory(landingAnalytics, walkingDirectionsNewRelicHandler);
    }

    @Provides
    public final ScanSignViewModelFactory provideScanSignViewModelFactory(MusterDrillAnalytics scanSignAnalytics, MusterDrillRepository musterDrillRepository, ScanSignNewRelicHandler scanSignNewRelicHandler, AppFlowControlPreferences appFlowControlPreferences) {
        Intrinsics.checkNotNullParameter(scanSignAnalytics, "scanSignAnalytics");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        Intrinsics.checkNotNullParameter(scanSignNewRelicHandler, "scanSignNewRelicHandler");
        Intrinsics.checkNotNullParameter(appFlowControlPreferences, "appFlowControlPreferences");
        return new ScanSignViewModelFactory(scanSignAnalytics, musterDrillRepository, scanSignNewRelicHandler, appFlowControlPreferences);
    }

    @Provides
    public final MusterCheckInViewModelFactory provideMusterCheckInViewModelFactory(MusterCheckInAnalytics musterCheckInAnalytics, AppMetricsHelper appMetricsHelper, MusterDrillRepository musterDrillRepository, AppFlowControlPreferences appFlowControlPreferences) {
        Intrinsics.checkNotNullParameter(musterCheckInAnalytics, "musterCheckInAnalytics");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        Intrinsics.checkNotNullParameter(appFlowControlPreferences, "appFlowControlPreferences");
        return new MusterCheckInViewModelFactory(musterCheckInAnalytics, appMetricsHelper, musterDrillRepository, appFlowControlPreferences);
    }

    @Provides
    /* JADX INFO: renamed from: provideMusterDrillManager, reason: from getter */
    public final MusterDrillManager getMusterDrillManager() {
        return this.musterDrillManager;
    }

    @Provides
    /* JADX INFO: renamed from: provideOnBoardDclRouter, reason: from getter */
    public final OnBoardDclRouter getOnBoardDclRouter() {
        return this.onBoardDclRouter;
    }

    @Provides
    /* JADX INFO: renamed from: provideResourceProvider, reason: from getter */
    public final ResourceProvider getResourceProvider() {
        return this.resourceProvider;
    }

    @Provides
    /* JADX INFO: renamed from: provideAppFlowControlPreferences, reason: from getter */
    public final AppFlowControlPreferences getAppFlowControlPreferences() {
        return this.appFlowControlPreferences;
    }

    @Provides
    public final MusterDrillRepository provideMusterDrillRepository(MusterDrillManager musterDrillManager) {
        Intrinsics.checkNotNullParameter(musterDrillManager, "musterDrillManager");
        return new MusterDrillRepository(musterDrillManager, new MusterDrillLandingPageDataProvider(), new MusterDrillLearnMoreDataProvider(), new MusterDrillFlowDataProvider(), new MusterDrillLandingDeleteData(), new MusterDrillScanSignDataProvider());
    }
}
