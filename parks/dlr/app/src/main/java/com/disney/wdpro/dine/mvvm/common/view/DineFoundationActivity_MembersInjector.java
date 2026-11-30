package com.disney.wdpro.dine.mvvm.common.view;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineFoundationActivity_MembersInjector implements sk0.b<DineFoundationActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private DineFoundationActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar15, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar16) {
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
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
        this.headerViewModelFactoryProvider = jVar15;
        this.commonActivityViewModelFactoryProvider = jVar16;
    }

    public static sk0.b<DineFoundationActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar15, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar16) {
        return new DineFoundationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAppVersionUtils(DineFoundationActivity dineFoundationActivity, com.disney.wdpro.commons.utils.a aVar) {
        dineFoundationActivity.appVersionUtils = aVar;
    }

    public static void injectCommonActivityViewModelFactory(DineFoundationActivity dineFoundationActivity, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        dineFoundationActivity.commonActivityViewModelFactory = kVar;
    }

    public static void injectHeaderViewModelFactory(DineFoundationActivity dineFoundationActivity, com.disney.wdpro.fnb.commons.k<HeaderViewModel> kVar) {
        dineFoundationActivity.headerViewModelFactory = kVar;
    }

    public static void injectRemoteConfiguration(DineFoundationActivity dineFoundationActivity, RemoteConfiguration remoteConfiguration) {
        dineFoundationActivity.remoteConfiguration = remoteConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(DineFoundationActivity dineFoundationActivity) {
        com.disney.wdpro.commons.e.e(dineFoundationActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(dineFoundationActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(dineFoundationActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(dineFoundationActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(dineFoundationActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(dineFoundationActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(dineFoundationActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(dineFoundationActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(dineFoundationActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(dineFoundationActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(dineFoundationActivity, (x) this.timeProvider.get());
        g.a(dineFoundationActivity, (i0) this.navigationBarStrategyProvider.get());
        injectRemoteConfiguration(dineFoundationActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(dineFoundationActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectHeaderViewModelFactory(dineFoundationActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(dineFoundationActivity, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
    }
}
