package com.disney.wdpro.ma.das.ui.booking;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.das.ui.navigation.di.DasNavigationMachineProvider;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingFlowActivity_MembersInjector implements sk0.b<DasBookingFlowActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<DasNavigationMachineProvider> navigationMachineProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<MAViewModelFactory<DasBookingFlowViewModel>> viewModelFactoryProvider;

    private DasBookingFlowActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<DasNavigationMachineProvider> jVar13, j<MANavigationIconFactory> jVar14, j<MADefaultImageLoader> jVar15, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar16, j<MAViewModelFactory<DasBookingFlowViewModel>> jVar17) {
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
        this.navigationMachineProvider = jVar13;
        this.navigationIconFactoryProvider = jVar14;
        this.imageLoaderProvider = jVar15;
        this.bannerFactoryProvider = jVar16;
        this.viewModelFactoryProvider = jVar17;
    }

    public static sk0.b<DasBookingFlowActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<DasNavigationMachineProvider> jVar13, j<MANavigationIconFactory> jVar14, j<MADefaultImageLoader> jVar15, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar16, j<MAViewModelFactory<DasBookingFlowViewModel>> jVar17) {
        return new DasBookingFlowActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectBannerFactory(DasBookingFlowActivity dasBookingFlowActivity, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasBookingFlowActivity.bannerFactory = bannerFactory;
    }

    public static void injectImageLoader(DasBookingFlowActivity dasBookingFlowActivity, MADefaultImageLoader mADefaultImageLoader) {
        dasBookingFlowActivity.imageLoader = mADefaultImageLoader;
    }

    public static void injectNavigationIconFactory(DasBookingFlowActivity dasBookingFlowActivity, MANavigationIconFactory mANavigationIconFactory) {
        dasBookingFlowActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public static void injectNavigationMachineProvider(DasBookingFlowActivity dasBookingFlowActivity, DasNavigationMachineProvider dasNavigationMachineProvider) {
        dasBookingFlowActivity.navigationMachineProvider = dasNavigationMachineProvider;
    }

    public static void injectViewModelFactory(DasBookingFlowActivity dasBookingFlowActivity, MAViewModelFactory<DasBookingFlowViewModel> mAViewModelFactory) {
        dasBookingFlowActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasBookingFlowActivity dasBookingFlowActivity) {
        com.disney.wdpro.commons.e.e(dasBookingFlowActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(dasBookingFlowActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(dasBookingFlowActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(dasBookingFlowActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(dasBookingFlowActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(dasBookingFlowActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(dasBookingFlowActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(dasBookingFlowActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(dasBookingFlowActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(dasBookingFlowActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(dasBookingFlowActivity, (x) this.timeProvider.get());
        g.a(dasBookingFlowActivity, (i0) this.navigationBarStrategyProvider.get());
        injectNavigationMachineProvider(dasBookingFlowActivity, (DasNavigationMachineProvider) this.navigationMachineProvider.get());
        injectNavigationIconFactory(dasBookingFlowActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectImageLoader(dasBookingFlowActivity, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectBannerFactory(dasBookingFlowActivity, (BannerFactory) this.bannerFactoryProvider.get());
        injectViewModelFactory(dasBookingFlowActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
