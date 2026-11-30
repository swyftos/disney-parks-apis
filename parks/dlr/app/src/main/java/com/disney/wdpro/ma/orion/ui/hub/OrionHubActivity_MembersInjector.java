package com.disney.wdpro.ma.orion.ui.hub;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.hub.OrionHubFactory;
import com.disney.wdpro.ma.orion.hub.OrionHubViewModel;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.hub.analytics.OrionHubAnalyticsHelper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubActivity_MembersInjector implements sk0.b<OrionHubActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionFacilityConsumableDataSource> facilityConsumableDataSourceProvider;
    private final j<OrionGenieOnboarding> genieOnboardingProvider;
    private final j<OrionGlobalCtaAnalyticsHelper> globalCtaAnalyticsHelperProvider;
    private final j<OrionHubAnalyticsHelper> hubAnalyticsHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<OrionHubFactory> orionHubFactoryProvider;
    private final j<MAViewModelFactory<OrionHubViewModel>> orionHubViewModelFactoryProvider;
    private final j<OrionParkPreselectionChannel> parkPreselectionChannelProvider;
    private final j<MAViewModelFactory<OrionScreenContentViewModel>> screenContentViewModelFactoryProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private OrionHubActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<OrionHubFactory> jVar13, j<MAViewModelFactory<OrionScreenContentViewModel>> jVar14, j<MAViewModelFactory<OrionHubViewModel>> jVar15, j<OrionGenieOnboarding> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17, j<OrionHubAnalyticsHelper> jVar18, j<OrionParkPreselectionChannel> jVar19, j<OrionFacilityConsumableDataSource> jVar20) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.orionHubFactoryProvider = jVar13;
        this.screenContentViewModelFactoryProvider = jVar14;
        this.orionHubViewModelFactoryProvider = jVar15;
        this.genieOnboardingProvider = jVar16;
        this.globalCtaAnalyticsHelperProvider = jVar17;
        this.hubAnalyticsHelperProvider = jVar18;
        this.parkPreselectionChannelProvider = jVar19;
        this.facilityConsumableDataSourceProvider = jVar20;
    }

    public static sk0.b<OrionHubActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<OrionHubFactory> jVar13, j<MAViewModelFactory<OrionScreenContentViewModel>> jVar14, j<MAViewModelFactory<OrionHubViewModel>> jVar15, j<OrionGenieOnboarding> jVar16, j<OrionGlobalCtaAnalyticsHelper> jVar17, j<OrionHubAnalyticsHelper> jVar18, j<OrionParkPreselectionChannel> jVar19, j<OrionFacilityConsumableDataSource> jVar20) {
        return new OrionHubActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectFacilityConsumableDataSource(OrionHubActivity orionHubActivity, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        orionHubActivity.facilityConsumableDataSource = orionFacilityConsumableDataSource;
    }

    public static void injectGenieOnboarding(OrionHubActivity orionHubActivity, OrionGenieOnboarding orionGenieOnboarding) {
        orionHubActivity.genieOnboarding = orionGenieOnboarding;
    }

    public static void injectGlobalCtaAnalyticsHelper(OrionHubActivity orionHubActivity, OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        orionHubActivity.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    public static void injectHubAnalyticsHelper(OrionHubActivity orionHubActivity, OrionHubAnalyticsHelper orionHubAnalyticsHelper) {
        orionHubActivity.hubAnalyticsHelper = orionHubAnalyticsHelper;
    }

    public static void injectOrionHubFactory(OrionHubActivity orionHubActivity, OrionHubFactory orionHubFactory) {
        orionHubActivity.orionHubFactory = orionHubFactory;
    }

    public static void injectOrionHubViewModelFactory(OrionHubActivity orionHubActivity, MAViewModelFactory<OrionHubViewModel> mAViewModelFactory) {
        orionHubActivity.orionHubViewModelFactory = mAViewModelFactory;
    }

    public static void injectParkPreselectionChannel(OrionHubActivity orionHubActivity, OrionParkPreselectionChannel orionParkPreselectionChannel) {
        orionHubActivity.parkPreselectionChannel = orionParkPreselectionChannel;
    }

    public static void injectScreenContentViewModelFactory(OrionHubActivity orionHubActivity, MAViewModelFactory<OrionScreenContentViewModel> mAViewModelFactory) {
        orionHubActivity.screenContentViewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionHubActivity orionHubActivity) {
        com.disney.wdpro.commons.e.e(orionHubActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(orionHubActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(orionHubActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(orionHubActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(orionHubActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(orionHubActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(orionHubActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(orionHubActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(orionHubActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(orionHubActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionHubActivity, (x) this.timeProvider.get());
        g.a(orionHubActivity, (i0) this.navigationBarStrategyProvider.get());
        injectOrionHubFactory(orionHubActivity, (OrionHubFactory) this.orionHubFactoryProvider.get());
        injectScreenContentViewModelFactory(orionHubActivity, (MAViewModelFactory) this.screenContentViewModelFactoryProvider.get());
        injectOrionHubViewModelFactory(orionHubActivity, (MAViewModelFactory) this.orionHubViewModelFactoryProvider.get());
        injectGenieOnboarding(orionHubActivity, (OrionGenieOnboarding) this.genieOnboardingProvider.get());
        injectGlobalCtaAnalyticsHelper(orionHubActivity, (OrionGlobalCtaAnalyticsHelper) this.globalCtaAnalyticsHelperProvider.get());
        injectHubAnalyticsHelper(orionHubActivity, (OrionHubAnalyticsHelper) this.hubAnalyticsHelperProvider.get());
        injectParkPreselectionChannel(orionHubActivity, (OrionParkPreselectionChannel) this.parkPreselectionChannelProvider.get());
        injectFacilityConsumableDataSource(orionHubActivity, (OrionFacilityConsumableDataSource) this.facilityConsumableDataSourceProvider.get());
    }
}
