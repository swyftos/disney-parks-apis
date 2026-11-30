package com.disney.wdpro.dine.mvvm.modify;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity_MembersInjector;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationFlowActivity_MembersInjector implements sk0.b<ModifyReservationFlowActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel>> dineActivityViewModelFactoryProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ModifyReservationFlowActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14, j<com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel>> jVar15) {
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
    }

    public static sk0.b<ModifyReservationFlowActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14, j<com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel>> jVar15) {
        return new ModifyReservationFlowActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectDineActivityViewModelFactory(ModifyReservationFlowActivity modifyReservationFlowActivity, com.disney.wdpro.fnb.commons.k<ModifyReservationActivityViewModel> kVar) {
        modifyReservationFlowActivity.dineActivityViewModelFactory = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(ModifyReservationFlowActivity modifyReservationFlowActivity) {
        e.e(modifyReservationFlowActivity, (StickyEventBus) this.busProvider.get());
        e.d(modifyReservationFlowActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(modifyReservationFlowActivity, (c.b) this.navigationListenerProvider.get());
        e.b(modifyReservationFlowActivity, (k) this.analyticsHelperProvider.get());
        e.f(modifyReservationFlowActivity, (o) this.crashHelperProvider.get());
        e.a(modifyReservationFlowActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(modifyReservationFlowActivity, (f) this.androidInjectorProvider.get());
        e.h(modifyReservationFlowActivity, (Optional) this.screenReporterProvider.get());
        e.i(modifyReservationFlowActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(modifyReservationFlowActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(modifyReservationFlowActivity, (x) this.timeProvider.get());
        DineStackActivity_MembersInjector.injectRemoteConfiguration(modifyReservationFlowActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        DineStackActivity_MembersInjector.injectCommonActivityViewModelFactory(modifyReservationFlowActivity, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        DineStackActivity_MembersInjector.injectHeaderViewModelFactory(modifyReservationFlowActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
        injectDineActivityViewModelFactory(modifyReservationFlowActivity, (com.disney.wdpro.fnb.commons.k) this.dineActivityViewModelFactoryProvider.get());
    }
}
