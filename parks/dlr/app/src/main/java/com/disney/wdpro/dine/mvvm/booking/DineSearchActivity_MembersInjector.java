package com.disney.wdpro.dine.mvvm.booking;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity_MembersInjector;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import javax.inject.Named;
import ro.w;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivity_MembersInjector implements sk0.b<DineSearchActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel>> dineActivityViewModelFactoryProvider;
    private final j<w> diningFacilityTypeProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private DineSearchActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14, j<com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel>> jVar15, j<w> jVar16) {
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
        this.dineActivityViewModelFactoryProvider = jVar15;
        this.diningFacilityTypeProvider = jVar16;
    }

    public static sk0.b<DineSearchActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14, j<com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel>> jVar15, j<w> jVar16) {
        return new DineSearchActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectDineActivityViewModelFactory(DineSearchActivity dineSearchActivity, com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel> kVar) {
        dineSearchActivity.dineActivityViewModelFactory = kVar;
    }

    @Named(DineConstants.DINING_FACILITY_TYPE_INJECT_PARAM)
    public static void injectDiningFacilityType(DineSearchActivity dineSearchActivity, w wVar) {
        dineSearchActivity.diningFacilityType = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(DineSearchActivity dineSearchActivity) {
        com.disney.wdpro.commons.e.e(dineSearchActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(dineSearchActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(dineSearchActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(dineSearchActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(dineSearchActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(dineSearchActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(dineSearchActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(dineSearchActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(dineSearchActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(dineSearchActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(dineSearchActivity, (x) this.timeProvider.get());
        DineStackActivity_MembersInjector.injectRemoteConfiguration(dineSearchActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        DineStackActivity_MembersInjector.injectCommonActivityViewModelFactory(dineSearchActivity, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        DineStackActivity_MembersInjector.injectHeaderViewModelFactory(dineSearchActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
        injectDineActivityViewModelFactory(dineSearchActivity, (com.disney.wdpro.fnb.commons.k) this.dineActivityViewModelFactoryProvider.get());
        injectDiningFacilityType(dineSearchActivity, (w) this.diningFacilityTypeProvider.get());
    }
}
