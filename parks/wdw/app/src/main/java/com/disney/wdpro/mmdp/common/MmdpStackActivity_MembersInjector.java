package com.disney.wdpro.mmdp.common;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier;
import com.disney.wdpro.mmdp.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpStackActivity_MembersInjector implements im0.b<MmdpStackActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<ViewModelFactory<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<ViewModelFactory<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<MmdpBackNavigationNotifier> navigationNotifierProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private MmdpStackActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ViewModelFactory<HeaderViewModel>> jVar13, j<ViewModelFactory<CommonActivityViewModel>> jVar14, j<MmdpBackNavigationNotifier> jVar15) {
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

    public static im0.b<MmdpStackActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ViewModelFactory<HeaderViewModel>> jVar13, j<ViewModelFactory<CommonActivityViewModel>> jVar14, j<MmdpBackNavigationNotifier> jVar15) {
        return new MmdpStackActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectCommonActivityViewModelFactory(MmdpStackActivity mmdpStackActivity, ViewModelFactory<CommonActivityViewModel> viewModelFactory) {
        mmdpStackActivity.commonActivityViewModelFactory = viewModelFactory;
    }

    public static void injectHeaderViewModelFactory(MmdpStackActivity mmdpStackActivity, ViewModelFactory<HeaderViewModel> viewModelFactory) {
        mmdpStackActivity.headerViewModelFactory = viewModelFactory;
    }

    public static void injectNavigationNotifier(MmdpStackActivity mmdpStackActivity, MmdpBackNavigationNotifier mmdpBackNavigationNotifier) {
        mmdpStackActivity.navigationNotifier = mmdpBackNavigationNotifier;
    }

    public void injectMembers(MmdpStackActivity mmdpStackActivity) {
        e.e(mmdpStackActivity, (StickyEventBus) this.busProvider.get());
        e.d(mmdpStackActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(mmdpStackActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(mmdpStackActivity, (k) this.analyticsHelperProvider.get());
        e.f(mmdpStackActivity, (o) this.crashHelperProvider.get());
        e.a(mmdpStackActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mmdpStackActivity, (f) this.androidInjectorProvider.get());
        e.h(mmdpStackActivity, (Optional) this.screenReporterProvider.get());
        e.i(mmdpStackActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mmdpStackActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(mmdpStackActivity, (x) this.timeProvider.get());
        g.a(mmdpStackActivity, (i0) this.navigationBarStrategyProvider.get());
        injectHeaderViewModelFactory(mmdpStackActivity, (ViewModelFactory) this.headerViewModelFactoryProvider.get());
        injectCommonActivityViewModelFactory(mmdpStackActivity, (ViewModelFactory) this.commonActivityViewModelFactoryProvider.get());
        injectNavigationNotifier(mmdpStackActivity, (MmdpBackNavigationNotifier) this.navigationNotifierProvider.get());
    }
}
