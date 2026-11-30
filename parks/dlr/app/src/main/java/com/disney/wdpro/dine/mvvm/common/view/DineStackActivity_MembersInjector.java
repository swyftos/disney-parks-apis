package com.disney.wdpro.dine.mvvm.common.view;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineStackActivity_MembersInjector implements sk0.b<DineStackActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private DineStackActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14) {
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
        this.remoteConfigurationProvider = jVar12;
        this.commonActivityViewModelFactoryProvider = jVar13;
        this.headerViewModelFactoryProvider = jVar14;
    }

    public static sk0.b<DineStackActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14) {
        return new DineStackActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectCommonActivityViewModelFactory(DineStackActivity dineStackActivity, com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        dineStackActivity.commonActivityViewModelFactory = kVar;
    }

    public static void injectHeaderViewModelFactory(DineStackActivity dineStackActivity, com.disney.wdpro.fnb.commons.k<HeaderViewModel> kVar) {
        dineStackActivity.headerViewModelFactory = kVar;
    }

    public static void injectRemoteConfiguration(DineStackActivity dineStackActivity, RemoteConfiguration remoteConfiguration) {
        dineStackActivity.remoteConfiguration = remoteConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(DineStackActivity dineStackActivity) {
        com.disney.wdpro.commons.e.e(dineStackActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(dineStackActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(dineStackActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(dineStackActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(dineStackActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(dineStackActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(dineStackActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(dineStackActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(dineStackActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(dineStackActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(dineStackActivity, (x) this.timeProvider.get());
        injectRemoteConfiguration(dineStackActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectCommonActivityViewModelFactory(dineStackActivity, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        injectHeaderViewModelFactory(dineStackActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
    }
}
