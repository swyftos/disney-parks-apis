package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ARPlusExploreLensActivity_MembersInjector implements im0.b<ARPlusExploreLensActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<PhotoPassBannerHelper> bannerHelperProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ARPlusExploreLensActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13, j<PhotoPassBannerHelper> jVar14) {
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
        this.viewModelFactoryProvider = jVar13;
        this.bannerHelperProvider = jVar14;
    }

    public static im0.b<ARPlusExploreLensActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<u1.c> jVar13, j<PhotoPassBannerHelper> jVar14) {
        return new ARPlusExploreLensActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectBannerHelper(ARPlusExploreLensActivity aRPlusExploreLensActivity, PhotoPassBannerHelper photoPassBannerHelper) {
        aRPlusExploreLensActivity.bannerHelper = photoPassBannerHelper;
    }

    public static void injectViewModelFactory(ARPlusExploreLensActivity aRPlusExploreLensActivity, u1.c cVar) {
        aRPlusExploreLensActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusExploreLensActivity aRPlusExploreLensActivity) {
        com.disney.wdpro.commons.e.e(aRPlusExploreLensActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(aRPlusExploreLensActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(aRPlusExploreLensActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(aRPlusExploreLensActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(aRPlusExploreLensActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(aRPlusExploreLensActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(aRPlusExploreLensActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(aRPlusExploreLensActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(aRPlusExploreLensActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(aRPlusExploreLensActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(aRPlusExploreLensActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(aRPlusExploreLensActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(aRPlusExploreLensActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(aRPlusExploreLensActivity, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
    }
}
