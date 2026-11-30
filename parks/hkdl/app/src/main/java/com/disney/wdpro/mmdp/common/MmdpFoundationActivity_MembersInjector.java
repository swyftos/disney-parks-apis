package com.disney.wdpro.mmdp.common;

import cl0.f;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier;
import com.disney.wdpro.mmdp.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.support.activities.g;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpFoundationActivity_MembersInjector implements bl0.b<MmdpFoundationActivity> {
    private final j<ko.a> adobeNotificationTrackingHelperProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<ViewModelFactory<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<n> crashHelperProvider;
    private final j<ViewModelFactory<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<MmdpBackNavigationNotifier> navigationNotifierProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<SecretConfig> secretConfigProvider;
    private final j<x> timeProvider;

    private MmdpFoundationActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<ViewModelFactory<HeaderViewModel>> jVar13, j<ViewModelFactory<CommonActivityViewModel>> jVar14, j<MmdpBackNavigationNotifier> jVar15) {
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
    }

    public static bl0.b<MmdpFoundationActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<ViewModelFactory<HeaderViewModel>> jVar13, j<ViewModelFactory<CommonActivityViewModel>> jVar14, j<MmdpBackNavigationNotifier> jVar15) {
        return new MmdpFoundationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectCommonActivityViewModelFactory(MmdpFoundationActivity mmdpFoundationActivity, ViewModelFactory<CommonActivityViewModel> viewModelFactory) {
        mmdpFoundationActivity.commonActivityViewModelFactory = viewModelFactory;
    }

    public static void injectHeaderViewModelFactory(MmdpFoundationActivity mmdpFoundationActivity, ViewModelFactory<HeaderViewModel> viewModelFactory) {
        mmdpFoundationActivity.headerViewModelFactory = viewModelFactory;
    }

    public static void injectNavigationNotifier(MmdpFoundationActivity mmdpFoundationActivity, MmdpBackNavigationNotifier mmdpBackNavigationNotifier) {
        mmdpFoundationActivity.navigationNotifier = mmdpBackNavigationNotifier;
    }

    public void injectMembers(MmdpFoundationActivity mmdpFoundationActivity) {
        e.e(mmdpFoundationActivity, (StickyEventBus) this.busProvider.get());
        e.d(mmdpFoundationActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(mmdpFoundationActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(mmdpFoundationActivity, (qm.j) this.analyticsHelperProvider.get());
        e.f(mmdpFoundationActivity, (n) this.crashHelperProvider.get());
        e.a(mmdpFoundationActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mmdpFoundationActivity, (f) this.androidInjectorProvider.get());
        e.h(mmdpFoundationActivity, (Optional) this.screenReporterProvider.get());
        e.i(mmdpFoundationActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mmdpFoundationActivity, (SecretConfig) this.secretConfigProvider.get());
        g.b(mmdpFoundationActivity, (x) this.timeProvider.get());
        g.a(mmdpFoundationActivity, (i0) this.navigationBarStrategyProvider.get());
        injectHeaderViewModelFactory(mmdpFoundationActivity, (ViewModelFactory) this.headerViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(mmdpFoundationActivity, (ViewModelFactory) this.commonActivityViewModelFactoryProvider.get());
        injectNavigationNotifier(mmdpFoundationActivity, (MmdpBackNavigationNotifier) this.navigationNotifierProvider.get());
    }
}
