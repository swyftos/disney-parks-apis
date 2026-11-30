package com.disney.wdpro.ma.detail.ui.cancel;

import cl0.f;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary.ItineraryCacheHelper;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.support.activities.g;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import mw.t;
import qm.n;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelActivity_MembersInjector implements bl0.b<MACancelActivity> {
    private final j<ko.a> adobeNotificationTrackingHelperProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<t> itineraryCacheApiClientProvider;
    private final j<ItineraryCacheHelper> itineraryCacheHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<SecretConfig> secretConfigProvider;
    private final j<x> timeProvider;

    private MACancelActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13, j<ItineraryCacheHelper> jVar14, j<t> jVar15) {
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
        this.navigationIconFactoryProvider = jVar13;
        this.itineraryCacheHelperProvider = jVar14;
        this.itineraryCacheApiClientProvider = jVar15;
    }

    public static bl0.b<MACancelActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13, j<ItineraryCacheHelper> jVar14, j<t> jVar15) {
        return new MACancelActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectItineraryCacheApiClient(MACancelActivity mACancelActivity, t tVar) {
        mACancelActivity.itineraryCacheApiClient = tVar;
    }

    public static void injectItineraryCacheHelper(MACancelActivity mACancelActivity, ItineraryCacheHelper itineraryCacheHelper) {
        mACancelActivity.itineraryCacheHelper = itineraryCacheHelper;
    }

    public static void injectNavigationIconFactory(MACancelActivity mACancelActivity, MANavigationIconFactory mANavigationIconFactory) {
        mACancelActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public void injectMembers(MACancelActivity mACancelActivity) {
        com.disney.wdpro.commons.e.e(mACancelActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(mACancelActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(mACancelActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(mACancelActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(mACancelActivity, (n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(mACancelActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(mACancelActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(mACancelActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(mACancelActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(mACancelActivity, (SecretConfig) this.secretConfigProvider.get());
        g.b(mACancelActivity, (x) this.timeProvider.get());
        g.a(mACancelActivity, (i0) this.navigationBarStrategyProvider.get());
        injectNavigationIconFactory(mACancelActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectItineraryCacheHelper(mACancelActivity, (ItineraryCacheHelper) this.itineraryCacheHelperProvider.get());
        injectItineraryCacheApiClient(mACancelActivity, (t) this.itineraryCacheApiClientProvider.get());
    }
}
