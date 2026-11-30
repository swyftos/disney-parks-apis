package com.disney.wdpro.mmdp.foundation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.common.MmdpFoundationActivity_MembersInjector;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier;
import com.disney.wdpro.mmdp.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpFoundationFlowActivity_MembersInjector implements sk0.b<MmdpFoundationFlowActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> bannerFactoryProvider;
    private final j<StickyEventBus> busProvider;
    private final j<ViewModelFactory<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<ViewModelFactory<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<MmdpBackNavigationNotifier> navigationNotifierProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<ViewModelFactory<MmdpFoundationFlowViewModel>> viewModelFactoryProvider;

    private MmdpFoundationFlowActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ViewModelFactory<HeaderViewModel>> jVar13, j<ViewModelFactory<CommonActivityViewModel>> jVar14, j<MmdpBackNavigationNotifier> jVar15, j<ViewModelFactory<MmdpFoundationFlowViewModel>> jVar16, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar17) {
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
        this.headerViewModelFactoryProvider = jVar13;
        this.commonActivityViewModelFactoryProvider = jVar14;
        this.navigationNotifierProvider = jVar15;
        this.viewModelFactoryProvider = jVar16;
        this.bannerFactoryProvider = jVar17;
    }

    public static sk0.b<MmdpFoundationFlowActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ViewModelFactory<HeaderViewModel>> jVar13, j<ViewModelFactory<CommonActivityViewModel>> jVar14, j<MmdpBackNavigationNotifier> jVar15, j<ViewModelFactory<MmdpFoundationFlowViewModel>> jVar16, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar17) {
        return new MmdpFoundationFlowActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectBannerFactory(MmdpFoundationFlowActivity mmdpFoundationFlowActivity, BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        mmdpFoundationFlowActivity.bannerFactory = bannerFactory;
    }

    public static void injectViewModelFactory(MmdpFoundationFlowActivity mmdpFoundationFlowActivity, ViewModelFactory<MmdpFoundationFlowViewModel> viewModelFactory) {
        mmdpFoundationFlowActivity.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(MmdpFoundationFlowActivity mmdpFoundationFlowActivity) {
        e.e(mmdpFoundationFlowActivity, (StickyEventBus) this.busProvider.get());
        e.d(mmdpFoundationFlowActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(mmdpFoundationFlowActivity, (c.b) this.navigationListenerProvider.get());
        e.b(mmdpFoundationFlowActivity, (k) this.analyticsHelperProvider.get());
        e.f(mmdpFoundationFlowActivity, (o) this.crashHelperProvider.get());
        e.a(mmdpFoundationFlowActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mmdpFoundationFlowActivity, (f) this.androidInjectorProvider.get());
        e.h(mmdpFoundationFlowActivity, (Optional) this.screenReporterProvider.get());
        e.i(mmdpFoundationFlowActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mmdpFoundationFlowActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(mmdpFoundationFlowActivity, (x) this.timeProvider.get());
        g.a(mmdpFoundationFlowActivity, (i0) this.navigationBarStrategyProvider.get());
        MmdpFoundationActivity_MembersInjector.injectHeaderViewModelFactory(mmdpFoundationFlowActivity, (ViewModelFactory) this.headerViewModelFactoryProvider.get());
        MmdpFoundationActivity_MembersInjector.injectCommonActivityViewModelFactory(mmdpFoundationFlowActivity, (ViewModelFactory) this.commonActivityViewModelFactoryProvider.get());
        MmdpFoundationActivity_MembersInjector.injectNavigationNotifier(mmdpFoundationFlowActivity, (MmdpBackNavigationNotifier) this.navigationNotifierProvider.get());
        injectViewModelFactory(mmdpFoundationFlowActivity, (ViewModelFactory) this.viewModelFactoryProvider.get());
        injectBannerFactory(mmdpFoundationFlowActivity, (BannerFactory) this.bannerFactoryProvider.get());
    }
}
